package X;

import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.matchroom.MatchRoomLandScapeAnimUtil;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayFragmentScope;
import com.bytedance.android.livesdk.chatroom.vs_base.base.util.ReplayRoomFragmentScopeUtil;
import com.bytedance.android.livesdk.chatroom.vsplayer.model.PlayerViewControl;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.AutoFallbackHybridComponentContainer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.07Gk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1876307Gk extends LiveRecyclableWidget implements InterfaceC1893807Nd, InterfaceC1668106Yi {
    public boolean a;
    public String b = "";
    public AutoFallbackHybridComponentContainer c;
    public PaidSceneEnum d;

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1893807Nd
    public final boolean c7() {
        AutoFallbackHybridComponentContainer autoFallbackHybridComponentContainer = this.c;
        if (autoFallbackHybridComponentContainer == null || autoFallbackHybridComponentContainer.getVisibility() != 0) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
        AbstractC1711206gF abstractC1711206gFLIZ = ReplayRoomFragmentScopeUtil.LIZ(C18404072p.class);
        if (abstractC1711206gFLIZ.LJI() && abstractC1711206gFLIZ.LJ()) {
            return R.layout.__res_0x7f0d4012;
        }
        return R.layout.__res_0x7f0d4011;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        PaidSceneEnum paidSceneEnum = this.d;
        if (paidSceneEnum != null) {
            d3(paidSceneEnum, false);
        }
        AutoFallbackHybridComponentContainer autoFallbackHybridComponentContainer = this.c;
        if (autoFallbackHybridComponentContainer != null) {
            autoFallbackHybridComponentContainer.e = null;
            HybridCard hybridCard = autoFallbackHybridComponentContainer.c;
            if (hybridCard != null) {
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(hybridCard, null);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(autoFallbackHybridComponentContainer, autoFallbackHybridComponentContainer.c);
                autoFallbackHybridComponentContainer.c.release();
                autoFallbackHybridComponentContainer.c = null;
            }
        }
        AutoFallbackHybridComponentContainer autoFallbackHybridComponentContainer2 = this.c;
        if (autoFallbackHybridComponentContainer2 != null) {
            autoFallbackHybridComponentContainer2.setTranslationY(0.0f);
        }
        this.a = false;
        C06YM c06ymProvideVSPlayerViewControlService = C1704906fE.LJ().provideVSPlayerViewControlService(this.dataCenter);
        if (c06ymProvideVSPlayerViewControlService != null) {
            c06ymProvideVSPlayerViewControlService.LJ(PlayerViewControl.KEY.PaidLiveTempWatch);
        }
        C07NN.LIZLLL(this.dataCenter).Lg(InterfaceC1893807Nd.class, null);
    }

    @Override // X.InterfaceC1893807Nd
    public final boolean ug(PaidSceneEnum sceneEnum) {
        AutoFallbackHybridComponentContainer autoFallbackHybridComponentContainer;
        Intrinsics.checkNotNullParameter(sceneEnum, "sceneEnum");
        if (this.d != sceneEnum || (autoFallbackHybridComponentContainer = this.c) == null || autoFallbackHybridComponentContainer.getVisibility() != 0) {
            return false;
        }
        return true;
    }

    public final void Ig(String str) {
        String str2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PaidReplayConversionCardWidget[");
        sb.append(hashCode());
        sb.append("][");
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && DataCenterExtensionsKt.isPortrait(dataCenter, true)) {
            str2 = "P";
        } else {
            DataCenter dataCenter2 = this.dataCenter;
            if (dataCenter2 != null && !DataCenterExtensionsKt.isPortrait(dataCenter2, true)) {
                str2 = "L";
            } else {
                str2 = "null";
            }
        }
        sb.append(str2);
        sb.append(']');
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(' ');
        sb2.append(str);
        ALogger.i(strRelease, StringBuilderCache.release(sb2));
    }

    @Override // X.InterfaceC1668106Yi
    public final boolean canControlByPlayer(PlayerViewControl.KEY key) {
        Boolean boolValueOf;
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(key, "key");
        if (!this.a || !c7()) {
            return false;
        }
        ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
        AbstractC1711206gF abstractC1711206gFLIZ = ReplayRoomFragmentScopeUtil.LIZ(C18404072p.class);
        DataCenter dataCenter = this.dataCenter;
        if (!abstractC1711206gFLIZ.LJ()) {
            return false;
        }
        C06YM c06ymProvideVSPlayerViewControlService = C1704906fE.LJ().provideVSPlayerViewControlService(dataCenter);
        if (c06ymProvideVSPlayerViewControlService != null) {
            boolValueOf = Boolean.valueOf(c06ymProvideVSPlayerViewControlService.getVisibilityStatus());
        } else {
            boolValueOf = null;
        }
        MatchRoomLandScapeAnimUtil.LIZ.getClass();
        boolean z3 = MatchRoomLandScapeAnimUtil.LIZIZ;
        if (MatchRoomLandScapeAnimUtil.LIZLLL == 0) {
            z = true;
        } else {
            z = false;
        }
        if ((Intrinsics.areEqual(boolValueOf, Boolean.TRUE) && (!z3 || z)) || (Intrinsics.areEqual(boolValueOf, Boolean.FALSE) && z3 && !z)) {
            z2 = true;
        } else {
            z2 = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("paidLiveTicketTetris playerViewControl, canhandle = ");
        sb.append(z2);
        sb.append(", visible = ");
        sb.append(boolValueOf);
        sb.append(", AnimState = ");
        sb.append(MatchRoomLandScapeAnimUtil.LIZLLL);
        ALogger.d("PaidReplayLogTag", StringBuilderCache.release(sb));
        if (!z2) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        ViewGroup.LayoutParams layoutParams;
        AutoFallbackHybridComponentContainer autoFallbackHybridComponentContainer;
        this.c = (AutoFallbackHybridComponentContainer) findViewById(R.id.v_r_res_0x7f0a9198);
        ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
        AbstractC1711206gF abstractC1711206gFLIZ = ReplayRoomFragmentScopeUtil.LIZ(C18404072p.class);
        AutoFallbackHybridComponentContainer autoFallbackHybridComponentContainer2 = this.c;
        ViewGroup.MarginLayoutParams marginLayoutParams = null;
        if (autoFallbackHybridComponentContainer2 != null) {
            layoutParams = autoFallbackHybridComponentContainer2.getLayoutParams();
        } else {
            layoutParams = null;
        }
        abstractC1711206gFLIZ.getClass();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        }
        if (marginLayoutParams != null) {
            if (abstractC1711206gFLIZ.LJII() && (abstractC1711206gFLIZ.LJIIL() || abstractC1711206gFLIZ.LIZJ())) {
                marginLayoutParams.bottomMargin = C1621630sBy.LIZJ(140.0f);
                marginLayoutParams.rightMargin = C1621630sBy.LIZJ(20.0f);
            } else if (abstractC1711206gFLIZ.LJIIL()) {
                marginLayoutParams.bottomMargin = C1621630sBy.LIZJ(((C1739906ks) ReplayRoomFragmentScopeUtil.LIZ(C1739906ks.class)).LJIILLIIL() + 48.0f);
                marginLayoutParams.rightMargin = C1621630sBy.LIZJ(12.0f);
            } else if (abstractC1711206gFLIZ.LJ() && abstractC1711206gFLIZ.LJI()) {
                marginLayoutParams.bottomMargin = 0;
                marginLayoutParams.rightMargin = 0;
            } else {
                marginLayoutParams.bottomMargin = C1621630sBy.LIZJ(60.0f);
                marginLayoutParams.rightMargin = C1621630sBy.LIZJ(12.0f);
            }
        }
        if (layoutParams != null && (autoFallbackHybridComponentContainer = this.c) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(autoFallbackHybridComponentContainer, layoutParams);
        }
        AutoFallbackHybridComponentContainer autoFallbackHybridComponentContainer3 = this.c;
        if (autoFallbackHybridComponentContainer3 != null) {
            TimonTransmit.android_view_View_postDelayed(autoFallbackHybridComponentContainer3, new Runnable() { // from class: X.06Yr
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    float f;
                    C06YQ c06yq;
                    ReplayFragmentScope replayFragmentScope2 = ReplayRoomFragmentScopeUtil.LIZ;
                    AbstractC1711206gF abstractC1711206gFLIZ2 = ReplayRoomFragmentScopeUtil.LIZ(C18404072p.class);
                    C1876307Gk c1876307Gk = this.a;
                    AutoFallbackHybridComponentContainer autoFallbackHybridComponentContainer4 = c1876307Gk.c;
                    if (autoFallbackHybridComponentContainer4 == null) {
                        abstractC1711206gFLIZ2.getClass();
                        return;
                    }
                    if (abstractC1711206gFLIZ2.LJIIL() || (abstractC1711206gFLIZ2.LJII() && !abstractC1711206gFLIZ2.LJIIIZ())) {
                        if (abstractC1711206gFLIZ2.LJII()) {
                            f = 20.0f;
                        } else {
                            f = 12.0f;
                        }
                        c06yq = new C06YQ(f, autoFallbackHybridComponentContainer4, null, PlayerViewControl.KEY.PaidLiveTempWatch, PlayerViewControl.Style.ATTACH, PlayerViewControl.Type.BOTTOM, false, false, false);
                    } else {
                        if (!abstractC1711206gFLIZ2.LJ() || !abstractC1711206gFLIZ2.LJI()) {
                            return;
                        }
                        c06yq = new C06YQ(0.0f, autoFallbackHybridComponentContainer4, c1876307Gk, PlayerViewControl.KEY.PaidLiveTempWatch, PlayerViewControl.Style.HIDE, PlayerViewControl.Type.ALPHA, true, false, false);
                    }
                    C1876307Gk c1876307Gk2 = this.a;
                    c06yq.LJIILIIL = true;
                    C06YM c06ymProvideVSPlayerViewControlService = C1704906fE.LJ().provideVSPlayerViewControlService(c1876307Gk2.dataCenter);
                    if (c06ymProvideVSPlayerViewControlService == null) {
                        return;
                    }
                    c06ymProvideVSPlayerViewControlService.LIZIZ(c06yq);
                }
            }, 100L);
        }
        d3(PaidSceneEnum.ALL, false);
        this.a = false;
        this.b = "";
        C07NN.LIZLLL(this.dataCenter).Lg(InterfaceC1893807Nd.class, this);
    }

    @Override // X.InterfaceC1893807Nd
    public final void M8(PaidSceneEnum sceneEnum, C07V8 card) {
        Intrinsics.checkNotNullParameter(sceneEnum, "sceneEnum");
        Intrinsics.checkNotNullParameter(card, "card");
        if (this.d != sceneEnum) {
            this.a = false;
        }
        this.d = sceneEnum;
        String strVq0 = card.vq0();
        if (this.a && Intrinsics.areEqual(this.b, strVq0)) {
            Ig("loadConversionCard try load same card, skip");
            return;
        }
        if (strVq0.length() == 0) {
            Ig("paid conversion card url is empty");
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load paid conversion card finalUrl = ");
        sb.append(strVq0);
        Ig(StringBuilderCache.release(sb));
        this.a = true;
        AutoFallbackHybridComponentContainer autoFallbackHybridComponentContainer = this.c;
        if (autoFallbackHybridComponentContainer != null) {
            autoFallbackHybridComponentContainer.LIZ(strVq0);
        }
        this.b = strVq0;
    }

    @Override // X.InterfaceC1893807Nd
    public final void b5(PaidSceneEnum sceneEnum, long j) {
        Intrinsics.checkNotNullParameter(sceneEnum, "sceneEnum");
        if (sceneEnum == PaidSceneEnum.PAID_REPLAY_PRIVILEGE_CLARITY) {
            return;
        }
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("remain_second", Long.valueOf(j)));
        try {
            AutoFallbackHybridComponentContainer autoFallbackHybridComponentContainer = this.c;
            if (autoFallbackHybridComponentContainer != null) {
                String json = GsonHelper.get().toJson(mapMutableMapOf);
                json.toString();
                HybridCard hybridCard = autoFallbackHybridComponentContainer.c;
                if (hybridCard != null) {
                    hybridCard.sendJsEvent("onTrialLiveCountDown", json);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.vsc.pai.w.rep2.pai18", "norem4sec4tfor9end", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("notify remain second error ! ");
            sb.append(e.getMessage());
            Ig(StringBuilderCache.release(sb));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0062  */
    @Override // X.InterfaceC1893807Nd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d3(com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum r4, boolean r5) {
        /*
            r3 = this;
            java.lang.String r0 = "sceneEnum"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.AutoFallbackHybridComponentContainer r0 = r3.c
            if (r0 != 0) goto La
            return
        La:
            if (r5 == 0) goto L62
            com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayFragmentScope r0 = com.bytedance.android.livesdk.chatroom.vs_base.base.util.ReplayRoomFragmentScopeUtil.LIZ
            java.lang.Class<X.072p> r0 = X.C18404072p.class
            X.06gF r1 = com.bytedance.android.livesdk.chatroom.vs_base.base.util.ReplayRoomFragmentScopeUtil.LIZ(r0)
            X.072p r1 = (X.C18404072p) r1
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r3.dataCenter
            boolean r0 = r1.LJIILL(r0)
            if (r0 == 0) goto L62
            r2 = 1
        L1f:
            com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.AutoFallbackHybridComponentContainer r0 = r3.c
            if (r0 == 0) goto L30
            int r1 = r0.getVisibility()
            if (r2 == 0) goto L2d
            r0 = 0
        L2a:
            if (r1 != r0) goto L30
        L2c:
            return
        L2d:
            r0 = 8
            goto L2a
        L30:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "update temp watch ticket component visible to "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r3.Ig(r0)
            com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.AutoFallbackHybridComponentContainer r0 = r3.c
            if (r0 == 0) goto L4a
            com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJJIFFI(r0, r2)
        L4a:
            if (r2 != 0) goto L2c
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r3.dataCenter
            X.07PA r0 = X.C07NN.LIZLLL(r0)
            X.07Tn r0 = r0.Pg(r4)
            if (r0 == 0) goto L2c
            X.07To r0 = X.C1915807Vp.LJII(r0)
            if (r0 == 0) goto L2c
            r0.M81()
            return
        L62:
            r2 = 0
            goto L1f
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1876307Gk.d3(com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum, boolean):void");
    }
}
