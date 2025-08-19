package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior;

import X.AbstractC1128204Mr;
import X.C078W;
import X.C0XNL;
import X.C1617380s57;
import X.C1621630sBy;
import X.C1808706vy;
import X.C1888507Lc;
import Y.AConsumerS91S0100000_3;
import android.os.Bundle;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdkapi.room.handler.enterroom.EnterKey;
import com.bytedance.android.livesdkapi.room.handler.enterroom.ILiveEnterRoomCallback;
import com.bytedance.android.livesdkapi.room.handler.enterroom.ILiveEnterRoomParams;
import com.bytedance.android.livesdkapi.room.handler.enterroom.ILivePreviewBusinessBridge;
import com.bytedance.android.livesdkapi.room.handler.enterroom.ILivePreviewBusinessInject;
import com.bytedance.android.livesdkapi.room.handler.enterroom.ILivePreviewBusinessSession;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ToolbarPreviewGiftBehavior implements C078W, ILivePreviewBusinessInject {
    public ILivePreviewBusinessBridge b;
    public final CompositeDisposable a = new CompositeDisposable();
    public final C1617380s57 c = new ILiveEnterRoomCallback() { // from class: X.0s57
        @Override // com.bytedance.android.livesdkapi.room.handler.enterroom.ILiveEnterRoomCallback
        public final ILiveEnterRoomParams getEnterParams(ILivePreviewBusinessSession session) {
            Intrinsics.checkNotNullParameter(session, "session");
            return new ILiveEnterRoomParams() { // from class: X.0s4j
                public final EnterKey.PreviewToolbar.Gift LIZ = EnterKey.PreviewToolbar.Gift.INSTANCE;
                public final Bundle LIZIZ = new Bundle();
                public final String LIZJ = "send_gift_btn";
                public final Map<String, String> LIZLLL = MapsKt__MapsKt.emptyMap();

                @Override // com.bytedance.android.livesdkapi.room.handler.enterroom.ILiveEnterRoomParams
                public final Bundle getFirstRoomLogParams() {
                    return null;
                }

                @Override // com.bytedance.android.livesdkapi.room.handler.enterroom.ILiveEnterRoomParams
                public final Bundle getBusinessBundle() {
                    return this.LIZIZ;
                }

                @Override // com.bytedance.android.livesdkapi.room.handler.enterroom.ILiveEnterRoomParams
                public final String getClickMethod() {
                    return this.LIZJ;
                }

                @Override // com.bytedance.android.livesdkapi.room.handler.enterroom.ILiveEnterRoomParams
                public final Map<String, String> getCommonLogParams() {
                    return this.LIZLLL;
                }

                @Override // com.bytedance.android.livesdkapi.room.handler.enterroom.ILiveEnterRoomParams
                public final EnterKey getEnterKey() {
                    return this.LIZ;
                }
            };
        }

        @Override // com.bytedance.android.livesdkapi.room.handler.enterroom.ILiveEnterRoomCallback
        public final void onBeforeEnterRoom(ILivePreviewBusinessSession session) {
            Intrinsics.checkNotNullParameter(session, "session");
            HashMap map = new HashMap();
            map.put("module_name", "send_gift_btn");
            ILivePreviewBusinessBridge iLivePreviewBusinessBridge = this.LIZ.b;
            if (iLivePreviewBusinessBridge != null) {
                iLivePreviewBusinessBridge.sendLogger("livesdk_preview_guide_click", map);
            }
            ILiveEnterRoomCallback.DefaultImpls.onBeforeEnterRoom(this, session);
        }
    };

    @Override // X.C078W
    public final /* synthetic */ void Fq(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
    }

    @Override // X.C078W
    public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
    }

    @Override // X.C078W
    public final /* synthetic */ void onDialogClose() {
        IToolbarManager$IToolbarBehavior$CC.$default$onDialogClose(this);
    }

    @Override // X.C078W
    public final /* synthetic */ void onHide(boolean z) {
        IToolbarManager$IToolbarBehavior$CC.$default$onHide(this, z);
    }

    @Override // X.C078W
    public final /* synthetic */ RedDot q() {
        return IToolbarManager$IToolbarBehavior$CC.$default$configRedDot(this);
    }

    @Override // X.C078W
    public final /* synthetic */ void qd(AbstractC1128204Mr abstractC1128204Mr) {
        IToolbarManager$IToolbarBehavior$CC.$default$onCommand(this, abstractC1128204Mr);
    }

    @Override // X.C078W
    public final /* synthetic */ void ry(ToolbarButton toolbarButton) {
        IToolbarManager$IToolbarBehavior$CC.$default$setCurToolbarButton(this, toolbarButton);
    }

    @Override // X.C078W
    public final /* synthetic */ void setAlpha(float f) {
        IToolbarManager$IToolbarBehavior$CC.$default$setAlpha(this, f);
    }

    @Override // X.C078W
    public final /* synthetic */ boolean showRedDot() {
        return IToolbarManager$IToolbarBehavior$CC.$default$showRedDot(this);
    }

    @Override // com.bytedance.android.livesdkapi.room.handler.enterroom.ILivePreviewBusinessInject
    public final ILiveEnterRoomCallback onBindBridge(ILivePreviewBusinessBridge bridge) {
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        this.b = bridge;
        return this.c;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, ToolbarPreviewGiftBehavior.class.getName());
            LIZ(this, view);
        }
    }

    @Override // X.C078W
    public final void j0(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.a.clear();
    }

    public static void LIZ(ToolbarPreviewGiftBehavior toolbarPreviewGiftBehavior, View view) {
        String simpleName;
        toolbarPreviewGiftBehavior.getClass();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(toolbarPreviewGiftBehavior.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.too.ToolbarPreviewGiftBehavior", "com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_behavior_ToolbarPreviewGiftBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        Observable<Unit> observableObserveVHSelect;
        Disposable disposableSubscribe;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yz7);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.aw3);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n8f);
        ILivePreviewBusinessBridge iLivePreviewBusinessBridge = this.b;
        if (iLivePreviewBusinessBridge != null && (observableObserveVHSelect = iLivePreviewBusinessBridge.observeVHSelect()) != null && (disposableSubscribe = observableObserveVHSelect.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS916S0100000_32(this, 242), 403))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.a);
        }
        if (C1808706vy.LIZIZ(Boolean.FALSE)) {
            C1808706vy.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            C1808706vy.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(R.drawable.__res_0x7f08716b);
        }
        LayoutParamExtensionsKt.LJIILL(view, UtilityKotlinExtentionsKt.LJIIJ(38));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            LayoutParamExtensionsKt.LJIIJJI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, C1621630sBy.LIZJ(-14.0f));
        }
    }
}
