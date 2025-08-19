package com.bytedance.android.live.room.widget;

import X.C1604930rl2;
import X.C1605200rlT;
import X.C1621630sBy;
import X.C1689206ch;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1591810rPs;
import X.InterfaceC1613830rzO;
import X.InterfaceC1689306ci;
import X.InterfaceC1689806cn;
import Y.ACListenerS41S0100000_3;
import Y.AConsumerS91S0100000_3;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.template.ITemplateContext;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.platform.IHostLog;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.chatroom.event.VrLandscapeEnterImmersedMode;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomRecyclableWidget;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.landscape.LandscapeNewStyleUtils;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class LandscapeRankInfoWidget extends MiddlewareRoomRecyclableWidget implements InterfaceC1689806cn, Observer<KVData> {
    public IRoom a;
    public C1605200rlT b;
    public boolean c;
    public boolean d = true;
    public final CompositeDisposable e = new CompositeDisposable();

    @Override // X.InterfaceC1689806cn
    public final void er(List<C1604930rl2> list) {
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3e57;
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.IWidget
    public final /* synthetic */ String getLogTag() {
        return getClass().getName();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a100.a263";
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.IWidget
    public final /* synthetic */ void logThrowable(Throwable th) {
        ALogger.stacktrace(6, getLogTag(), th.getStackTrace());
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        C1605200rlT c1605200rlT = this.b;
        if (c1605200rlT == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLiveWatchUserPresenter");
            c1605200rlT = null;
        }
        c1605200rlT.detachView();
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
        this.e.clear();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        C1605200rlT c1605200rlT = new C1605200rlT();
        this.b = c1605200rlT;
        c1605200rlT.c = this.c;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Ig(com.bytedance.android.livesdkapi.depend.model.live.IRoom r5) {
        /*
            r4 = this;
            boolean r0 = r4.isViewValid()
            if (r0 != 0) goto L7
            return
        L7:
            if (r5 == 0) goto L37
            com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus r0 = r5.getRoomAuthStatus()
            if (r0 == 0) goto L37
            boolean r1 = r0.isEnableUpRightStatsFloatingLayer()
            r0 = 1
            if (r1 != r0) goto L37
        L16:
            r4.d = r0
            X.0rlT r3 = r4.b
            r1 = 0
            if (r3 != 0) goto L23
            java.lang.String r0 = "mLiveWatchUserPresenter"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r3 = r1
        L23:
            if (r5 == 0) goto L35
            com.bytedance.android.live.base.model.live.RoomViewStats r2 = r5.getViewStats()
            long r0 = r5.getRoomId()
            java.lang.Long r1 = java.lang.Long.valueOf(r0)
        L31:
            r3.LJJJJZI(r2, r1)
            return
        L35:
            r2 = r1
            goto L31
        L37:
            r0 = 0
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.room.widget.LandscapeRankInfoWidget.Ig(com.bytedance.android.livesdkapi.depend.model.live.IRoom):void");
    }

    public final void onEvent(VrLandscapeEnterImmersedMode vrLandscapeEnterImmersedMode) {
        View view;
        InterfaceC1613830rzO interfaceC1613830rzOLIZJ = C1689206ch.LIZJ(0L, this.dataCenter);
        int i = 0;
        if ((interfaceC1613830rzOLIZJ == null || interfaceC1613830rzOLIZJ.isInVrLandscape(this.dataCenter)) && (view = this.contentView) != null) {
            if (vrLandscapeEnterImmersedMode != null && vrLandscapeEnterImmersedMode.isHide()) {
                i = 8;
            }
            view.setVisibility(i);
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        Boolean bool;
        KVData kVData = (KVData) obj;
        if (isViewValid() && kVData != null) {
            String key2 = kVData.getKey();
            boolean zBooleanValue = true;
            if (key2 != null && key2.length() != 0 && kVData != null && (key = kVData.getKey()) != null && key.hashCode() == 146203553 && key.equals("cmd_enable_click_online")) {
                if (kVData != null && (bool = (Boolean) kVData.getData()) != null) {
                    zBooleanValue = bool.booleanValue();
                }
                this.d = zBooleanValue;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("cmd  enableClickOnline is :  ");
                sb.append(this.d);
                ALogger.i("LiveRoomAudienceWidget", StringBuilderCache.release(sb));
            }
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        boolean z;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        String idString;
        String idStr;
        IBaseUser owner;
        IRoomContextService iRoomContextService;
        float f;
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1591810rPs roomDataContext2;
        InterfaceC1162704Zy<ITemplateContext> templateContext;
        ITemplateContext value;
        View view;
        int i;
        InterfaceC1591810rPs roomDataContext3;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtI5;
        this.a = (IRoom) this.dataCenter.get("data_room");
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        dataCenter.get("log_enter_live_source");
        String str = "";
        Intrinsics.checkNotNull(this.context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        DataCenter dataCenter2 = this.dataCenter;
        if (dataCenter2 != null) {
            Object obj = dataCenter2.get("data_is_anchor", (String) Boolean.FALSE);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            this.c = ((Boolean) obj).booleanValue();
        }
        C1605200rlT c1605200rlT = this.b;
        if (c1605200rlT == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLiveWatchUserPresenter");
            c1605200rlT = null;
        }
        c1605200rlT.attachView((C1605200rlT) this);
        DataCenter dataCenter3 = this.dataCenter;
        if (dataCenter3 != null) {
            dataCenter3.observe("cmd_enable_click_online", this);
        }
        InterfaceC1613830rzO interfaceC1613830rzOLIZJ = C1689206ch.LIZJ(0L, this.dataCenter);
        if (interfaceC1613830rzOLIZJ != null && interfaceC1613830rzOLIZJ.isInVrLandscape(this.dataCenter)) {
            RxUtilKt.LIZIZ(RxBus.LIZJ().LIZIZ(VrLandscapeEnterImmersedMode.class).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new LandscapeRankInfoWidget$initEvents$1(this), 67)), this.e);
        }
        Ig(this.a);
        runWithRoomEntered(new ALambdaS887S0100000_3(this, 139));
        InterfaceC1613830rzO interfaceC1613830rzOLIZJ2 = C1689206ch.LIZJ(0L, this.dataCenter);
        if (interfaceC1613830rzOLIZJ2 != null && interfaceC1613830rzOLIZJ2.isInVrLandscape(this.dataCenter)) {
            z = true;
        } else {
            z = false;
        }
        if (z && (view = this.contentView) != null) {
            IRoomContextService iRoomContextService2 = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
            if (iRoomContextService2 != null && (roomDataContext3 = iRoomContextService2.getRoomDataContext(null, 0L)) != null && (interfaceC1162204ZtI5 = roomDataContext3.i5()) != null && interfaceC1162204ZtI5.getValue().booleanValue()) {
                i = 8;
            } else {
                i = 0;
            }
            view.setVisibility(i);
        }
        View view2 = this.contentView;
        if (view2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._2tb_res_0x7f0abb18);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS41S0100000_3(this, 93));
            }
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        if (LandscapeNewStyleUtils.LIZIZ() && ((iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class)) == null || (roomDataContext2 = iRoomContextService.getRoomDataContext(null, 0L)) == null || (templateContext = roomDataContext2.getTemplateContext()) == null || (value = templateContext.getValue()) == null || !value.isTemplateComponentSwitchOpen("user_count"))) {
            IRoomContextService iRoomContextService3 = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
            if (iRoomContextService3 != null && (roomDataContext = iRoomContextService3.getRoomDataContext(null, 0L)) != null && roomDataContext.jb()) {
                f = 20.0f;
            } else {
                f = 28.0f;
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                LayoutParamExtensionsKt.LJIIL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, C1621630sBy.LIZJ(f));
            }
        }
        try {
            String[] strArr = {"money", "fans", "nothing", "room_money"};
            Pair[] pairArr = new Pair[3];
            IRoom iRoom = this.a;
            if (iRoom == null || (owner = iRoom.getOwner()) == null || (idString = owner.getIdString()) == null) {
                idString = "";
            }
            pairArr[0] = TuplesKt.to("anchor_id", idString);
            IRoom iRoom2 = this.a;
            if (iRoom2 != null && (idStr = iRoom2.getIdStr()) != null) {
                str = idStr;
            }
            pairArr[1] = TuplesKt.to("room_id", str);
            pairArr[2] = TuplesKt.to("rank_type", strArr[3]);
            ((IHostLog) ServiceManager.LJIIJ(IHostLog.class)).logV3("livesdk_live_room_info", MapsKt__MapsKt.mapOf(pairArr));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.r.w.lan50", "lroi", "java/lang/Exception", ProfileManager.VERSION);
            Logger.throwException(e);
        }
    }

    @Override // X.InterfaceC1689806cn
    public final void Yv(long j, String str, String str2, boolean z) {
        TextView textView;
        if (!isViewValid()) {
            return;
        }
        View view = this.contentView;
        if (view != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2tb_res_0x7f0abb18);
        } else {
            textView = null;
        }
        if (!z && !TextUtils.isEmpty(str2)) {
            if (textView != null) {
                textView.setVisibility(0);
            }
            if (str2 != null) {
                if (textView != null) {
                    textView.setText(str2);
                }
                LiveAccessibilityHelper.LIZIZ(textView, str2, true);
            }
        } else if (textView != null) {
            textView.setVisibility(8);
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("data_member_count_str", str2);
            dataCenter.lambda$put$1("data_room_pcu", Long.valueOf(j));
            InterfaceC1689306ci interfaceC1689306ciLIZIZ = C1689206ch.LIZIZ();
            if (interfaceC1689306ciLIZIZ != null) {
                interfaceC1689306ciLIZIZ.gT(j);
            }
            InterfaceC1689306ci interfaceC1689306ciLIZIZ2 = C1689206ch.LIZIZ();
            if (interfaceC1689306ciLIZIZ2 != null) {
                interfaceC1689306ciLIZIZ2.Us(str2);
            }
        }
    }
}
