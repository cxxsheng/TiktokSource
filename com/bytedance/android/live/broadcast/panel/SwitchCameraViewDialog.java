package com.bytedance.android.live.broadcast.panel;

import X.AbstractC1430105c0;
import X.C04YG;
import X.C0B8L;
import X.C0BVD;
import X.C0BVM;
import X.C0BVN;
import X.C0BVO;
import X.C0BVQ;
import X.C0XNL;
import X.C1303504wg;
import X.C2359291HGy;
import X.C291130BMm;
import X.C297850BfA;
import X.C916080Zpz;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1429805bx;
import X.InterfaceC286350B4c;
import Y.ACListenerS100S0300000_6;
import Y.ACListenerS40S0100000_2;
import Y.AObserverS239S0100000_6;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.com.bytedance.android.live.broadcast.presenter.SwitchCameraViewPresenter;
import com.bytedance.android.live.broadcast.panel.ConnectSubDeviceDialog;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.padutils.PadOrientationHelperKt;
import com.bytedance.android.livesdk.widget.CommonBottomDialog;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS479S0200000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes52.dex */
public final class SwitchCameraViewDialog extends CommonBottomDialog implements InterfaceC1429805bx {
    public C0B8L adapter;
    public final DataCenter dataCenter;
    public Lifecycle dialogLifecycle;
    public final Map<String, String> extra;
    public final C0BVQ initData;
    public LifecycleRegistry lifecycleRegistry;
    public SwitchCameraViewPresenter presenter;
    public C0BVO rtcManager;
    public C0BVN viewModel;

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d3852;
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

    @Override // androidx.lifecycle.LifecycleOwner
    public Lifecycle getLifecycle() {
        return getLifecycleCompat();
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        this.lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
    }

    private final void initData() {
        C0BVN c0bvn = new C0BVN();
        this.viewModel = c0bvn;
        MutableLiveData<List<C0BVM>> mutableLiveData = c0bvn.LIZ;
        if (mutableLiveData != null) {
            mutableLiveData.observe(this, new C1303504wg(new ALambdaS890S0100000_6(this, 26)));
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.observe("cmd_anchor_broadcast_end", new AObserverS239S0100000_6(this, 1));
        }
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C0BVN c0bvn2 = this.viewModel;
        Intrinsics.checkNotNull(c0bvn2);
        SwitchCameraViewPresenter switchCameraViewPresenter = new SwitchCameraViewPresenter(this, context, c0bvn2, this.dataCenter);
        this.presenter = switchCameraViewPresenter;
        switchCameraViewPresenter.LIZLLL(this.initData);
    }

    private final void initView() {
        this.adapter = new C0B8L(0);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.c06);
        if (recyclerView != null) {
            recyclerView.setAdapter(this.adapter);
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        }
        View viewFindViewById = findViewById(R.id.zn5);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new View.OnClickListener() { // from class: com.bytedance.android.live.broadcast.panel.SwitchCameraViewDialog.initView.2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC2427992.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC2427992 viewOnClickListenerC2427992, View view) {
                    C0BVM c0bvm;
                    C0BVM c0bvm2;
                    String str;
                    String strLJIIJJI;
                    String string;
                    Long l;
                    Long l2;
                    Long l3;
                    MutableLiveData<List<C0BVM>> mutableLiveData;
                    List<C0BVM> value;
                    Object next;
                    String strLJIIJJI2;
                    MutableLiveData<List<C0BVM>> mutableLiveData2;
                    List<C0BVM> value2;
                    Object next2;
                    C0BVN c0bvn = SwitchCameraViewDialog.this.viewModel;
                    String simpleName = null;
                    if (c0bvn != null && (mutableLiveData2 = c0bvn.LIZ) != null && (value2 = mutableLiveData2.getValue()) != null) {
                        Iterator<T> it = value2.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next2 = it.next();
                                if (((C0BVM) next2).LJFF) {
                                    break;
                                }
                            } else {
                                next2 = null;
                                break;
                            }
                        }
                        c0bvm = (C0BVM) next2;
                    } else {
                        c0bvm = null;
                    }
                    C0BVN c0bvn2 = SwitchCameraViewDialog.this.viewModel;
                    if (c0bvn2 != null && (mutableLiveData = c0bvn2.LIZ) != null && (value = mutableLiveData.getValue()) != null) {
                        SwitchCameraViewDialog switchCameraViewDialog = SwitchCameraViewDialog.this;
                        Iterator<T> it2 = value.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                next = it2.next();
                                String str2 = ((C0BVM) next).LIZ;
                                C0BVO c0bvo = switchCameraViewDialog.rtcManager;
                                if (c0bvo != null) {
                                    strLJIIJJI2 = c0bvo.LJIIJJI();
                                } else {
                                    strLJIIJJI2 = null;
                                }
                                if (Intrinsics.areEqual(str2, strLJIIJJI2)) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        c0bvm2 = (C0BVM) next;
                    } else {
                        c0bvm2 = null;
                    }
                    if (c0bvm != null) {
                        str = c0bvm.LIZ;
                    } else {
                        str = null;
                    }
                    C0BVO c0bvo2 = SwitchCameraViewDialog.this.rtcManager;
                    if (c0bvo2 != null) {
                        strLJIIJJI = c0bvo2.LJIIJJI();
                    } else {
                        strLJIIJJI = null;
                    }
                    if (Intrinsics.areEqual(str, strLJIIJJI)) {
                        PadOrientationHelperKt.centerToast("已切换至当前画面");
                    } else {
                        SwitchCameraViewDialog switchCameraViewDialog2 = SwitchCameraViewDialog.this;
                        if (c0bvm == null || (l3 = c0bvm.LIZLLL) == null || (string = l3.toString()) == null) {
                            string = "";
                        }
                        switchCameraViewDialog2.mobSwitchCameraPageClick("switch_device", string);
                        SwitchCameraViewDialog switchCameraViewDialog3 = SwitchCameraViewDialog.this;
                        SwitchCameraViewPresenter switchCameraViewPresenter = switchCameraViewDialog3.presenter;
                        if (switchCameraViewPresenter != null) {
                            if (c0bvm != null) {
                                l = c0bvm.LIZJ;
                            } else {
                                l = null;
                            }
                            if (c0bvm2 != null) {
                                l2 = c0bvm2.LIZJ;
                            } else {
                                l2 = null;
                            }
                            switchCameraViewPresenter.LJ(l, l2, new ALambdaS890S0100000_6(switchCameraViewDialog3, 27));
                        }
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC2427992.toString());
                            sb.append(',');
                            if (view != null) {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.bro.pa.SwitchCameraViewDialog$initView$2", "com_bytedance_android_live_broadcast_panel_SwitchCameraViewDialog$initView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        View viewFindViewById2 = findViewById(R.id.f7m);
        if (viewFindViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS40S0100000_2(this, 233));
        }
        C0B8L c0b8l = this.adapter;
        if (c0b8l != null) {
            c0b8l.b = new InterfaceC286350B4c() { // from class: X.0BVL
                @Override // X.InterfaceC286350B4c
                public final void LIZ(C0BVM c0bvm) {
                    String str;
                    if (c0bvm != null) {
                        if (!c0bvm.LJI) {
                            if (1 != 0) {
                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                linkedHashMap.putAll(this.LIZ.getExtra());
                                linkedHashMap.put("from_control_page", ProfileManager.VERSION);
                                Context context = this.LIZ.getContext();
                                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new ConnectSubDeviceDialog(context, this.LIZ.getDataCenter(), linkedHashMap, null));
                                this.LIZ.dismiss();
                                this.LIZ.mobSwitchCameraPageClick("add_device", "");
                                return;
                            }
                            if (c0bvm == null) {
                                return;
                            }
                        }
                        if (c0bvm.LIZ != null && !c0bvm.LJFF) {
                            SwitchCameraViewPresenter switchCameraViewPresenter = this.LIZ.presenter;
                            if (switchCameraViewPresenter != null) {
                                String rtcUid = c0bvm.LIZ;
                                Intrinsics.checkNotNullParameter(rtcUid, "rtcUid");
                                List<C0BVM> value = switchCameraViewPresenter.LIZJ.LIZ.getValue();
                                if (value != null) {
                                    for (C0BVM c0bvm2 : value) {
                                        if (rtcUid.equals(c0bvm2.LIZ)) {
                                            c0bvm2.LJFF = true;
                                        } else {
                                            c0bvm2.LJFF = false;
                                        }
                                    }
                                }
                                switchCameraViewPresenter.LIZJ.LIZ.setValue(value);
                            }
                            TextView textView = (TextView) this.LIZ.findViewById(R.id.f7m);
                            if (textView != null) {
                                C0BVO c0bvo = this.LIZ.rtcManager;
                                if (c0bvo != null && c0bvo.LJ(c0bvm.LIZ)) {
                                    str = "断开全部";
                                } else {
                                    str = "断开连接";
                                }
                                textView.setText(str);
                            }
                        }
                    }
                }
            };
        }
    }

    private final void mobSwitchCameraPageShow() {
        Long lValueOf;
        MutableLiveData<Integer> mutableLiveData;
        InterfaceC1162204Zt<Room> room;
        Room value;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.dataCenter, 0L, 2);
        Integer value2 = null;
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null) {
            lValueOf = Long.valueOf(value.getRoomId());
        } else {
            lValueOf = null;
        }
        linkedHashMap.put("room_id", String.valueOf(lValueOf));
        C0BVN c0bvn = this.viewModel;
        if (c0bvn != null && (mutableLiveData = c0bvn.LIZIZ) != null) {
            value2 = mutableLiveData.getValue();
        }
        linkedHashMap.put("device_num", String.valueOf(value2));
        linkedHashMap.putAll(this.extra);
        C2359291HGy.LIZLLL().sendLog("multi_device_control_page_show", linkedHashMap, new Object[0]);
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        C0BVO value;
        InterfaceC1162704Zy<C0BVO> interfaceC1162704ZyPo1;
        super.onAttachedToWindow();
        this.lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C291130BMm.LIZ(this, context, this.lifecycleRegistry, getLifecycle());
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.dataCenter, 0L, 2);
        if (roomContextLIZLLL != null && (interfaceC1162704ZyPo1 = roomContextLIZLLL.po1()) != null) {
            value = interfaceC1162704ZyPo1.getValue();
        } else {
            value = null;
        }
        this.rtcManager = value;
        initView();
        initData();
        mobSwitchCameraPageShow();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, X.0BVM] */
    /* JADX WARN: Type inference failed for: r1v17 */
    public final void disconnectDevice() {
        ?? r1;
        Long l;
        String str;
        String str2;
        String str3;
        T tLIZLLL;
        String string;
        Long l2;
        MutableLiveData<List<C0BVM>> mutableLiveData;
        List<C0BVM> value;
        Object next;
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = true;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = "disconnect_all";
        final Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
        C0BVN c0bvn = this.viewModel;
        String string2 = null;
        if (c0bvn != null && (mutableLiveData = c0bvn.LIZ) != null && (value = mutableLiveData.getValue()) != null) {
            Iterator<T> it = value.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((C0BVM) next).LJFF) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            r1 = (C0BVM) next;
        } else {
            r1 = 0;
        }
        objectRef3.element = r1;
        C0BVO c0bvo = this.rtcManager;
        String str4 = "是否要断开全部设备连接";
        if (c0bvo != null) {
            if (r1 != 0) {
                str = r1.LIZ;
            } else {
                str = null;
            }
            boolean zLJ = c0bvo.LJ(str);
            booleanRef.element = zLJ;
            if (!zLJ) {
                String strLJIIJJI = c0bvo.LJIIJJI();
                C0BVM c0bvm = (C0BVM) objectRef3.element;
                if (c0bvm != null) {
                    str2 = c0bvm.LIZ;
                } else {
                    str2 = null;
                }
                if (Intrinsics.areEqual(strLJIIJJI, str2)) {
                    str4 = "是否要断开该设备连接，断开后将恢复显示本机画面";
                } else {
                    str4 = "是否要断开该设备连接";
                }
                String strLJIIJJI2 = c0bvo.LJIIJJI();
                C0BVM c0bvm2 = (C0BVM) objectRef3.element;
                if (c0bvm2 != null) {
                    str3 = c0bvm2.LIZ;
                } else {
                    str3 = null;
                }
                if (Intrinsics.areEqual(strLJIIJJI2, str3)) {
                    tLIZLLL = c0bvo.LIZLLL();
                } else {
                    tLIZLLL = 0;
                }
                objectRef.element = tLIZLLL;
                objectRef2.element = "disconnect_subdevice";
                C0BVM c0bvm3 = (C0BVM) objectRef3.element;
                if (c0bvm3 == null || (l2 = c0bvm3.LIZLLL) == null || (string = l2.toString()) == null) {
                    string = "";
                }
                mobSwitchCameraPageClick("disconnect_subdevice", string);
            } else {
                if (!Intrinsics.areEqual(c0bvo.LJIIJJI(), c0bvo.LIZ())) {
                    str4 = "是否要断开全部设备连接，断开后将恢复显示本机画面";
                }
                mobSwitchCameraPageClick((String) objectRef2.element, GeckoXAdapter.INVALID_BUCKET_ID);
            }
        }
        C0BVD c0bvdLIZ = C0BVD.LIZ();
        Context context = getContext();
        c0bvdLIZ.getClass();
        LiveDialog.Builder builder = new LiveDialog.Builder(context, 10);
        C297850BfA c297850BfA = builder.LIZ;
        c297850BfA.LJIIJJI = false;
        c297850BfA.LIZJ = "断开连接";
        c297850BfA.LIZLLL = str4;
        builder.LIZJ(0, "确认断开", new DialogInterface.OnClickListener() { // from class: com.bytedance.android.live.broadcast.panel.SwitchCameraViewDialog.disconnectDevice.2
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                Long l3;
                Long l4;
                String string3 = null;
                if (booleanRef.element) {
                    SwitchCameraViewDialog switchCameraViewDialog = this;
                    SwitchCameraViewPresenter switchCameraViewPresenter = switchCameraViewDialog.presenter;
                    if (switchCameraViewPresenter != null) {
                        switchCameraViewPresenter.LIZIZ(new ALambdaS890S0100000_6(switchCameraViewDialog, 25));
                    }
                } else {
                    SwitchCameraViewPresenter switchCameraViewPresenter2 = this.presenter;
                    if (switchCameraViewPresenter2 != null) {
                        C0BVM c0bvm4 = objectRef3.element;
                        if (c0bvm4 != null) {
                            l3 = c0bvm4.LIZJ;
                        } else {
                            l3 = null;
                        }
                        switchCameraViewPresenter2.LIZ(C916080Zpz.LIZIZ(CollectionsKt__CollectionsJVMKt.listOf(l3)), objectRef.element, new ALambdaS479S0200000_6((Ref.ObjectRef) objectRef3, (Ref.ObjectRef<C0BVM>) this, (SwitchCameraViewDialog) 8));
                    }
                }
                SwitchCameraViewDialog switchCameraViewDialog2 = this;
                String str5 = objectRef2.element;
                C0BVM c0bvm5 = objectRef3.element;
                if (c0bvm5 != null && (l4 = c0bvm5.LIZLLL) != null) {
                    string3 = l4.toString();
                }
                switchCameraViewDialog2.mobDisconnectPopClick("confirm", str5, string3);
                dialogInterface.dismiss();
            }
        });
        builder.LIZLLL(0, true);
        builder.LIZJ(1, "取消", new ACListenerS100S0300000_6(this, objectRef2, objectRef3, 1));
        builder.LJII();
        String str5 = (String) objectRef2.element;
        C0BVM c0bvm4 = (C0BVM) objectRef3.element;
        if (c0bvm4 != null && (l = c0bvm4.LIZLLL) != null) {
            string2 = l.toString();
        }
        mobDisconnectPopShow(str5, string2);
    }

    private final void mobDisconnectPopShow(String str, String str2) {
        Long lValueOf;
        MutableLiveData<Integer> mutableLiveData;
        InterfaceC1162204Zt<Room> room;
        Room value;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.dataCenter, 0L, 2);
        Integer value2 = null;
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null) {
            lValueOf = Long.valueOf(value.getRoomId());
        } else {
            lValueOf = null;
        }
        linkedHashMap.put("room_id", String.valueOf(lValueOf));
        C0BVN c0bvn = this.viewModel;
        if (c0bvn != null && (mutableLiveData = c0bvn.LIZIZ) != null) {
            value2 = mutableLiveData.getValue();
        }
        linkedHashMap.put("device_num", String.valueOf(value2));
        linkedHashMap.put("disconnet_type", str);
        if (str2 == null) {
            str2 = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        linkedHashMap.put("switch_device_id", str2);
        linkedHashMap.putAll(this.extra);
        C2359291HGy.LIZLLL().sendLog("disconnect_pop_show", linkedHashMap, new Object[0]);
    }

    public final void mobSwitchCameraPageClick(String str, String str2) {
        Long lValueOf;
        MutableLiveData<Integer> mutableLiveData;
        InterfaceC1162204Zt<Room> room;
        Room value;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.dataCenter, 0L, 2);
        Integer value2 = null;
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null) {
            lValueOf = Long.valueOf(value.getRoomId());
        } else {
            lValueOf = null;
        }
        linkedHashMap.put("room_id", String.valueOf(lValueOf));
        C0BVN c0bvn = this.viewModel;
        if (c0bvn != null && (mutableLiveData = c0bvn.LIZIZ) != null) {
            value2 = mutableLiveData.getValue();
        }
        linkedHashMap.put("device_num", String.valueOf(value2));
        linkedHashMap.put("click_name", str);
        linkedHashMap.put("switch_device_id", str2);
        linkedHashMap.putAll(this.extra);
        C2359291HGy.LIZLLL().sendLog("multi_device_control_page_click", linkedHashMap, new Object[0]);
    }

    public final void mobDisconnectPopClick(String str, String str2, String str3) {
        Long lValueOf;
        MutableLiveData<Integer> mutableLiveData;
        InterfaceC1162204Zt<Room> room;
        Room value;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.dataCenter, 0L, 2);
        Integer value2 = null;
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null) {
            lValueOf = Long.valueOf(value.getRoomId());
        } else {
            lValueOf = null;
        }
        linkedHashMap.put("room_id", String.valueOf(lValueOf));
        C0BVN c0bvn = this.viewModel;
        if (c0bvn != null && (mutableLiveData = c0bvn.LIZIZ) != null) {
            value2 = mutableLiveData.getValue();
        }
        linkedHashMap.put("device_num", String.valueOf(value2));
        linkedHashMap.put("disconnet_type", str2);
        linkedHashMap.put("click_name", str);
        if (str3 == null) {
            str3 = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        linkedHashMap.put("switch_device_id", str3);
        linkedHashMap.putAll(this.extra);
        C2359291HGy.LIZLLL().sendLog("disconnect_pop_click", linkedHashMap, new Object[0]);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwitchCameraViewDialog(Context context, DataCenter dataCenter, Map<String, String> extra, C0BVQ c0bvq) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.dataCenter = dataCenter;
        this.extra = extra;
        this.initData = c0bvq;
        this.lifecycleRegistry = new LifecycleRegistry(this);
        this.dialogLifecycle = new AbstractC1430105c0() { // from class: X.05by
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
