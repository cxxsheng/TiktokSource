package com.bytedance.android.live.broadcast.panel;

import X.AbstractC1430105c0;
import X.C04YG;
import X.C0BAW;
import X.C0BAX;
import X.C0BVD;
import X.C0BVG;
import X.C0BVH;
import X.C0BVI;
import X.C0BVJ;
import X.C0BVO;
import X.C0BVP;
import X.C0BVQ;
import X.C1638506My;
import X.C2359291HGy;
import X.C291130BMm;
import X.C297850BfA;
import X.C916080Zpz;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1429805bx;
import X.InterfaceC1702406ep;
import Y.ACListenerS41S0100000_3;
import Y.AObserverS239S0100000_6;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.model.multicamera.RTCInfo;
import com.bytedance.android.live.broadcast.com.bytedance.android.live.broadcast.presenter.ConnectSubDevicePresenter;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.ui.LiveDoubleColorBallAnimationView;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.padutils.PadOrientationHelperKt;
import com.bytedance.android.livesdk.widget.CommonBottomDialog;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.depend.message.CameraDirectorNotifyMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS229S0300000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes52.dex */
public final class ConnectSubDeviceDialog extends CommonBottomDialog implements OnMessageListener, InterfaceC1429805bx {
    public static final C0BVH Companion = new Object() { // from class: X.0BVH
    };
    public final DataCenter dataCenter;
    public Lifecycle dialogLifecycle;
    public final Map<String, String> extra;
    public boolean firstShow;
    public final C0BVQ initData;
    public LifecycleRegistry lifecycleRegistry;
    public ConnectSubDevicePresenter presenter;
    public C0BAX recyclerViewAdapter;
    public C0BVO rtcManager;
    public C0BVG viewModel;

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d384f;
    }

    public final DataCenter getDataCenter() {
        return this.dataCenter;
    }

    public final Map<String, String> getExtra() {
        return this.extra;
    }

    public final C0BVQ getInitData() {
        return this.initData;
    }

    @Override // X.InterfaceC1429805bx
    public Lifecycle getLifecycleCompat() {
        return this.dialogLifecycle;
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public Lifecycle getLifecycle() {
        return getLifecycleCompat();
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        this.lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
    }

    public final void startResearch() {
        View viewFindViewById = findViewById(R.id.loading_view);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(0);
        }
        LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView = (LiveDoubleColorBallAnimationView) findViewById(R.id.l5n);
        if (liveDoubleColorBallAnimationView != null) {
            liveDoubleColorBallAnimationView.setVisibility(0);
            liveDoubleColorBallAnimationView.startAnimate();
        }
        View viewFindViewById2 = findViewById(R.id.v4r);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setVisibility(4);
        }
    }

    public final void stopResearch() {
        View viewFindViewById = findViewById(R.id.loading_view);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(8);
        }
        LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView = (LiveDoubleColorBallAnimationView) findViewById(R.id.l5n);
        if (liveDoubleColorBallAnimationView != null) {
            liveDoubleColorBallAnimationView.setVisibility(8);
            liveDoubleColorBallAnimationView.stopAnimate();
        }
        View viewFindViewById2 = findViewById(R.id.v4r);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setVisibility(0);
        }
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0BVF] */
    private final void initView() {
        C0BAX c0bax = new C0BAX();
        this.recyclerViewAdapter = c0bax;
        c0bax.a = new C0BAW() { // from class: com.bytedance.android.live.broadcast.panel.ConnectSubDeviceDialog.initView.1
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v32 */
            /* JADX WARN: Type inference failed for: r0v8 */
            /* JADX WARN: Type inference failed for: r0v9, types: [T, java.lang.String] */
            @Override // X.C0BAW
            public final void LIZ(final C0BVP data) {
                ?? userId;
                String str;
                InterfaceC1162204Zt<Room> room;
                Room value;
                Intrinsics.checkNotNullParameter(data, "data");
                if (data.LIZ() == null) {
                    return;
                }
                Integer numLIZLLL = data.LIZLLL();
                if (numLIZLLL != null && numLIZLLL.intValue() == 0) {
                    ConnectSubDeviceDialog.this.mobConnectCardClick(data);
                    RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, ConnectSubDeviceDialog.this.getDataCenter(), 0L, 2);
                    if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null) {
                        long roomId = value.getRoomId();
                        ConnectSubDevicePresenter connectSubDevicePresenter = ConnectSubDeviceDialog.this.presenter;
                        if (connectSubDevicePresenter != null) {
                            Long lLIZ = data.LIZ();
                            Intrinsics.checkNotNull(lLIZ);
                            connectSubDevicePresenter.LIZIZ(lLIZ.longValue(), roomId);
                            return;
                        }
                        return;
                    }
                    return;
                }
                Integer numLIZLLL2 = data.LIZLLL();
                if (numLIZLLL2 == null || numLIZLLL2.intValue() != 2) {
                    return;
                }
                ConnectSubDeviceDialog.this.mobConnectCardClick(data);
                Long lLJ = data.LJ();
                if (lLJ == null) {
                    return;
                }
                final ConnectSubDeviceDialog connectSubDeviceDialog = ConnectSubDeviceDialog.this;
                lLJ.longValue();
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                RTCInfo rTCInfoLIZJ = data.LIZJ();
                T tLIZLLL = 0;
                if (rTCInfoLIZJ != null) {
                    userId = rTCInfoLIZJ.getUserId();
                } else {
                    userId = 0;
                }
                objectRef2.element = userId;
                C0BVO c0bvo = connectSubDeviceDialog.rtcManager;
                if (c0bvo != 0 && !c0bvo.LJ(userId)) {
                    if (Intrinsics.areEqual(c0bvo.LJIIJJI(), objectRef2.element)) {
                        str = "是否要断开该设备连接，断开后将恢复显示本机画面";
                    } else {
                        str = "是否要断开该设备连接";
                    }
                    if (Intrinsics.areEqual(c0bvo.LJIIJJI(), objectRef2.element)) {
                        tLIZLLL = c0bvo.LIZLLL();
                    }
                    objectRef.element = tLIZLLL;
                } else {
                    str = "是否要断开全部设备连接";
                }
                C0BVD c0bvdLIZ = C0BVD.LIZ();
                Context context = connectSubDeviceDialog.getContext();
                c0bvdLIZ.getClass();
                LiveDialog.Builder builder = new LiveDialog.Builder(context, 10);
                C297850BfA c297850BfA = builder.LIZ;
                c297850BfA.LJIIJJI = false;
                c297850BfA.LIZJ = "断开连接";
                c297850BfA.LIZLLL = str;
                builder.LIZJ(0, "确认断开", new DialogInterface.OnClickListener() { // from class: com.bytedance.android.live.broadcast.panel.ConnectSubDeviceDialog$initView$1$onClick$2$2
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        ConnectSubDevicePresenter connectSubDevicePresenter2 = connectSubDeviceDialog.presenter;
                        if (connectSubDevicePresenter2 != null) {
                            connectSubDevicePresenter2.LIZ(C916080Zpz.LIZIZ(CollectionsKt__CollectionsJVMKt.listOf(data.LJ())), objectRef.element, new ALambdaS229S0300000_6(data, (C0BVP) objectRef2, (Ref.ObjectRef<String>) connectSubDeviceDialog, (ConnectSubDeviceDialog) 0));
                        }
                        dialogInterface.dismiss();
                    }
                });
                builder.LIZLLL(0, true);
                builder.LIZJ(1, "取消", new DialogInterface.OnClickListener() { // from class: X.0BVK
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        dialogInterface.dismiss();
                    }
                });
                builder.LJII();
            }
        };
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.f0__res_0x7f0a2afb);
        if (recyclerView != null) {
            recyclerView.setAdapter(this.recyclerViewAdapter);
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
            new C0BVJ(recyclerView, new C0BVI() { // from class: X.0BVF
                @Override // X.C0BVI
                public final void LIZ(int i) {
                    MutableLiveData<List<C0BVP>> mutableLiveData;
                    List<C0BVP> value;
                    C0BVP c0bvp;
                    C0BVG c0bvg = this.LIZ.viewModel;
                    if (c0bvg != null && (mutableLiveData = c0bvg.LIZ) != null && (value = mutableLiveData.getValue()) != null && (c0bvp = (C0BVP) CollectionsKt___CollectionsKt.getOrNull(value, i)) != null) {
                        this.LIZ.mobConnectCardShow(c0bvp);
                    }
                }
            });
        }
        View viewFindViewById = findViewById(R.id.v4r);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS41S0100000_3(this, 24));
        }
        View viewFindViewById2 = findViewById(R.id.kxu);
        if (viewFindViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS41S0100000_3(this, 25));
        }
    }

    public final void mobConnectPageShow() {
        Long lValueOf;
        InterfaceC1162204Zt<Room> room;
        Room value;
        if (!this.firstShow) {
            return;
        }
        this.firstShow = false;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.dataCenter, 0L, 2);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null) {
            lValueOf = Long.valueOf(value.getRoomId());
        } else {
            lValueOf = null;
        }
        linkedHashMap.put("room_id", String.valueOf(lValueOf));
        linkedHashMap.put("status", gePageStatus());
        linkedHashMap.putAll(this.extra);
        C2359291HGy.LIZLLL().sendLog("device_connect_page_show", linkedHashMap, new Object[0]);
    }

    public final void mobConnectRetryClick() {
        Long lValueOf;
        InterfaceC1162204Zt<Room> room;
        Room value;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.dataCenter, 0L, 2);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null) {
            lValueOf = Long.valueOf(value.getRoomId());
        } else {
            lValueOf = null;
        }
        linkedHashMap.put("room_id", String.valueOf(lValueOf));
        linkedHashMap.put("status", gePageStatus());
        linkedHashMap.putAll(this.extra);
        C2359291HGy.LIZLLL().sendLog("device_connect_retry_click", linkedHashMap, new Object[0]);
    }

    private final String gePageStatus() {
        Object next;
        Object next2;
        MutableLiveData<List<C0BVP>> mutableLiveData;
        List<C0BVP> value;
        MutableLiveData<List<C0BVP>> mutableLiveData2;
        List<C0BVP> value2;
        MutableLiveData<List<C0BVP>> mutableLiveData3;
        List<C0BVP> value3;
        C0BVG c0bvg = this.viewModel;
        if (c0bvg != null && (mutableLiveData3 = c0bvg.LIZ) != null && (value3 = mutableLiveData3.getValue()) != null) {
            Iterator<T> it = value3.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    Integer numLIZLLL = ((C0BVP) next).LIZLLL();
                    if (numLIZLLL != null && numLIZLLL.intValue() == 1) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
        } else {
            next = null;
        }
        C0BVG c0bvg2 = this.viewModel;
        if (c0bvg2 != null && (mutableLiveData2 = c0bvg2.LIZ) != null && (value2 = mutableLiveData2.getValue()) != null) {
            Iterator<T> it2 = value2.iterator();
            while (true) {
                if (it2.hasNext()) {
                    next2 = it2.next();
                    Integer numLIZLLL2 = ((C0BVP) next2).LIZLLL();
                    if (numLIZLLL2 != null && numLIZLLL2.intValue() == 2) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
        } else {
            next2 = null;
        }
        if (next != null) {
            if (next2 != null) {
                return ProfileManager.VERSION;
            }
            return "2";
        }
        if (next2 != null) {
            return "3";
        }
        C0BVG c0bvg3 = this.viewModel;
        if (c0bvg3 != null && (mutableLiveData = c0bvg3.LIZ) != null && (value = mutableLiveData.getValue()) != null && !value.isEmpty()) {
            return "4";
        }
        return "5";
    }

    private final void initData() {
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        IMessageManager value;
        List<C0BVP> list;
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<List<C0BVP>> mutableLiveData2;
        C0BVG c0bvg = new C0BVG();
        this.viewModel = c0bvg;
        Intrinsics.checkNotNull(c0bvg);
        this.presenter = new ConnectSubDevicePresenter(this, c0bvg, this.dataCenter);
        C0BVG c0bvg2 = this.viewModel;
        if (c0bvg2 != null && (mutableLiveData2 = c0bvg2.LIZ) != null) {
            mutableLiveData2.observe(this, new C1638506My(new ALambdaS890S0100000_6(this, 23)));
        }
        C0BVG c0bvg3 = this.viewModel;
        if (c0bvg3 != null && (mutableLiveData = c0bvg3.LIZIZ) != null) {
            mutableLiveData.observe(this, new C1638506My(new ALambdaS890S0100000_6(this, 24)));
        }
        ConnectSubDevicePresenter connectSubDevicePresenter = this.presenter;
        if (connectSubDevicePresenter != null) {
            C0BVQ c0bvq = this.initData;
            if (c0bvq != null) {
                list = c0bvq.LIZJ;
            } else {
                list = null;
            }
            connectSubDevicePresenter.LIZJ(list);
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.observe("cmd_anchor_broadcast_end", new AObserverS239S0100000_6(this, 0));
        }
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1702406epLJIIL = roomContextLIZLLL.LJIIL()) != null && (value = interfaceC1702406epLJIIL.getValue()) != null) {
            value.addMessageListener(MessageType.LIVE_MULTI_CAMERA_DIRECTOR.getIntType(), this);
        }
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C291130BMm.LIZ(this, context, this.lifecycleRegistry, getLifecycle());
        setCanceledOnTouchOutside(true);
        initView();
        initData();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void mobConnectCardClick(X.C0BVP r8) {
        /*
            r7 = this;
            java.lang.Integer r1 = r8.LIZLLL()
            r6 = 2
            if (r1 == 0) goto L6e
            int r0 = r1.intValue()
            if (r0 != 0) goto L65
            java.lang.String r2 = "连接"
        Lf:
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r3.<init>()
            X.04YG r5 = com.bytedance.android.livesdk.chatroom.RoomContext.R9
            com.bytedance.ies.sdk.widgets.DataCenter r4 = r7.dataCenter
            r0 = 0
            com.bytedance.android.livesdk.chatroom.RoomContext r0 = X.C04YG.LIZLLL(r5, r4, r0, r6)
            if (r0 == 0) goto L63
            X.04Zt r0 = r0.getRoom()
            if (r0 == 0) goto L63
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = (com.bytedance.android.livesdkapi.depend.model.live.Room) r0
            if (r0 == 0) goto L63
            long r0 = r0.getRoomId()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
        L36:
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "room_id"
            r3.put(r0, r1)
            java.lang.Long r0 = r8.LIZ()
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "card_device_id"
            r3.put(r0, r1)
            java.lang.String r0 = "click_name"
            r3.put(r0, r2)
            java.util.Map<java.lang.String, java.lang.String> r0 = r7.extra
            r3.putAll(r0)
            com.bytedance.android.livesdk.log.ILiveLogger r2 = X.C2359291HGy.LIZLLL()
            r0 = 0
            java.lang.Object[] r1 = new java.lang.Object[r0]
            java.lang.String r0 = "device_connect_card_click"
            r2.sendLog(r0, r3, r1)
            return
        L63:
            r0 = 0
            goto L36
        L65:
            int r0 = r1.intValue()
            if (r0 != r6) goto L6e
            java.lang.String r2 = "断开连接"
            goto Lf
        L6e:
            java.lang.String r2 = ""
            goto Lf
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.panel.ConnectSubDeviceDialog.mobConnectCardClick(X.0BVP):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void mobConnectCardShow(X.C0BVP r8) {
        /*
            r7 = this;
            java.lang.Integer r2 = r8.LIZLLL()
            r6 = 2
            if (r2 == 0) goto L6f
            int r1 = r2.intValue()
            r0 = 1
            if (r1 != r0) goto L66
            java.lang.String r2 = "连接中"
        L10:
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r3.<init>()
            X.04YG r5 = com.bytedance.android.livesdk.chatroom.RoomContext.R9
            com.bytedance.ies.sdk.widgets.DataCenter r4 = r7.dataCenter
            r0 = 0
            com.bytedance.android.livesdk.chatroom.RoomContext r0 = X.C04YG.LIZLLL(r5, r4, r0, r6)
            if (r0 == 0) goto L64
            X.04Zt r0 = r0.getRoom()
            if (r0 == 0) goto L64
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = (com.bytedance.android.livesdkapi.depend.model.live.Room) r0
            if (r0 == 0) goto L64
            long r0 = r0.getRoomId()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
        L37:
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "room_id"
            r3.put(r0, r1)
            java.lang.Long r0 = r8.LIZ()
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "card_device_id"
            r3.put(r0, r1)
            java.lang.String r0 = "status"
            r3.put(r0, r2)
            java.util.Map<java.lang.String, java.lang.String> r0 = r7.extra
            r3.putAll(r0)
            com.bytedance.android.livesdk.log.ILiveLogger r2 = X.C2359291HGy.LIZLLL()
            r0 = 0
            java.lang.Object[] r1 = new java.lang.Object[r0]
            java.lang.String r0 = "device_connect_card_show"
            r2.sendLog(r0, r3, r1)
            return
        L64:
            r0 = 0
            goto L37
        L66:
            int r0 = r2.intValue()
            if (r0 != r6) goto L6f
            java.lang.String r2 = "已连接"
            goto L10
        L6f:
            java.lang.String r2 = "未连接"
            goto L10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.panel.ConnectSubDeviceDialog.mobConnectCardShow(X.0BVP):void");
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public void onMessage(IMessage iMessage) {
        CameraDirectorNotifyMessage cameraDirectorNotifyMessage;
        Integer status;
        Long lValueOf;
        InterfaceC1162204Zt<Room> room;
        Room value;
        if ((iMessage instanceof CameraDirectorNotifyMessage) && isShowing() && (status = (cameraDirectorNotifyMessage = (CameraDirectorNotifyMessage) iMessage).getStatus()) != null && status.intValue() == 1) {
            String toast = cameraDirectorNotifyMessage.getToast();
            if (toast != null) {
                PadOrientationHelperKt.centerToast(toast);
                ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
                RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.dataCenter, 0L, 2);
                if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null) {
                    lValueOf = Long.valueOf(value.getRoomId());
                } else {
                    lValueOf = null;
                }
                iLiveLoggerLIZLLL.sendLog("device_connect_success_toast_show", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("room_id", String.valueOf(lValueOf))), new Object[0]);
            }
            dismiss();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConnectSubDeviceDialog(Context context, DataCenter dataCenter, Map<String, String> extra, C0BVQ c0bvq) {
        C0BVO value;
        InterfaceC1162704Zy<C0BVO> interfaceC1162704ZyPo1;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.dataCenter = dataCenter;
        this.extra = extra;
        this.initData = c0bvq;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, dataCenter, 0L, 2);
        if (roomContextLIZLLL != null && (interfaceC1162704ZyPo1 = roomContextLIZLLL.po1()) != null) {
            value = interfaceC1162704ZyPo1.getValue();
        } else {
            value = null;
        }
        this.rtcManager = value;
        this.lifecycleRegistry = new LifecycleRegistry(this);
        this.firstShow = true;
        this.dialogLifecycle = new AbstractC1430105c0() { // from class: X.06Ml
            @Override // X.AbstractC1430105c0
            public final Lifecycle.State LIZLLL() {
                return this.a.lifecycleRegistry.getCurrentState();
            }

            @Override // androidx.lifecycle.Lifecycle
            public final void addObserver(LifecycleObserver observer) {
                Intrinsics.checkNotNullParameter(observer, "observer");
                this.a.lifecycleRegistry.addObserver(observer);
            }

            @Override // androidx.lifecycle.Lifecycle
            public final void removeObserver(LifecycleObserver observer) {
                Intrinsics.checkNotNullParameter(observer, "observer");
                this.a.lifecycleRegistry.removeObserver(observer);
            }
        };
    }
}
