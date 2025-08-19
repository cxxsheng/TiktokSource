package X;

import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.KotlinUtilsKt;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.matchroom.MatchRoomLandScapeAnimUtil;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService;
import com.bytedance.android.livesdk.chatroom.vsplayer.model.PlayerViewControl;
import com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget;
import com.bytedance.android.livesdk.log.model.LiveAdLog;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneViewEntry;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.AutoFallbackHybridComponentContainer;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.paidlive.IPaidLiveTraceMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Gl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1876407Gl extends RoomRecyclableWidget implements InterfaceC1893807Nd, InterfaceC1668106Yi {
    public boolean a;
    public AutoFallbackHybridComponentContainer d;
    public AbstractC1625090sHY e;
    public View f;
    public PaidSceneEnum g;
    public String b = "";
    public final CompositeDisposable c = new CompositeDisposable();
    public boolean h = true;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d4397;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onStart() {
        super.onStart();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onStop() {
        super.onStop();
    }

    @Override // X.InterfaceC1893807Nd
    public final boolean c7() {
        AutoFallbackHybridComponentContainer autoFallbackHybridComponentContainer = this.d;
        if (autoFallbackHybridComponentContainer == null || autoFallbackHybridComponentContainer.getVisibility() != 0) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        AutoFallbackHybridComponentContainer autoFallbackHybridComponentContainer = this.d;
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
        this.c.clear();
        View view = this.f;
        if (view != null) {
            LayoutParamExtensionsKt.LJIIJJI(view, 0);
        }
        this.g = null;
        C07NN.LIZLLL(this.dataCenter).Lg(InterfaceC1893807Nd.class, null);
    }

    public final String Ig() {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PaidConversionCardWidget[");
        sb.append(hashCode());
        sb.append("][");
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && DataCenterExtensionsKt.isPortrait(dataCenter, true)) {
            str = "P";
        } else {
            DataCenter dataCenter2 = this.dataCenter;
            if (dataCenter2 != null && !DataCenterExtensionsKt.isPortrait(dataCenter2, true)) {
                str = "L";
            } else {
                str = "null";
            }
        }
        sb.append(str);
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    public final void Jg(String str) {
        String strIg = Ig();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(' ');
        sb.append(str);
        ALogger.i(strIg, StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1893807Nd
    public final boolean ug(PaidSceneEnum sceneEnum) {
        AutoFallbackHybridComponentContainer autoFallbackHybridComponentContainer;
        Intrinsics.checkNotNullParameter(sceneEnum, "sceneEnum");
        if (this.g != sceneEnum || (autoFallbackHybridComponentContainer = this.d) == null || autoFallbackHybridComponentContainer.getVisibility() != 0) {
            return false;
        }
        return true;
    }

    public final void Kg(String str) {
        long jLongValue;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtG2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        RoomContext dataContext = getDataContext();
        if (dataContext != null && (interfaceC1162204ZtG2 = dataContext.G2()) != null) {
            jLongValue = interfaceC1162204ZtG2.getValue().longValue();
        } else {
            jLongValue = 0;
        }
        long j = jCurrentTimeMillis - jLongValue;
        String strIg = Ig();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("performance time [");
        sb.append(str);
        sb.append("]:");
        sb.append(j);
        ALogger.d(strIg, StringBuilderCache.release(sb));
        C2359291HGy.LIZLLL().sendLog("livesdk_live_paidlive_try_card_performance", MapsKt__MapsKt.mapOf(TuplesKt.to("step", str), TuplesKt.to("duration_from_enter", String.valueOf(j)), TuplesKt.to("from_content_type", "live")), Room.class, C274780Aj3.class, LiveAdLog.class);
    }

    @Override // X.InterfaceC1668106Yi
    public final boolean canControlByPlayer(PlayerViewControl.KEY key) {
        boolean z;
        Intrinsics.checkNotNullParameter(key, "key");
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        boolean z2 = false;
        Boolean boolValueOf = null;
        if (DataCenterExtensionsKt.isPortrait(dataCenter, true)) {
            return false;
        }
        C06XK c06xkProvideVSPlayerViewControlService = ((IVSPlayerService) ServiceManager.LJIIJ(IVSPlayerService.class)).provideVSPlayerViewControlService(this.dataCenter);
        if (c06xkProvideVSPlayerViewControlService != null) {
            boolValueOf = Boolean.valueOf(c06xkProvideVSPlayerViewControlService.getVisibilityStatus());
        }
        MatchRoomLandScapeAnimUtil matchRoomLandScapeAnimUtil = MatchRoomLandScapeAnimUtil.LIZ;
        matchRoomLandScapeAnimUtil.getClass();
        boolean z3 = MatchRoomLandScapeAnimUtil.LIZIZ;
        matchRoomLandScapeAnimUtil.getClass();
        if (MatchRoomLandScapeAnimUtil.LIZLLL == 0) {
            z = true;
        } else {
            z = false;
        }
        View view = this.f;
        if (view != null && view.getVisibility() == 0) {
            z2 = true;
        }
        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE) && ((!z3 || z) && !z2)) {
            View view2 = this.f;
            if (view2 != null) {
                UtilityKotlinExtentionsKt.LJIL(view2);
            }
            Jg("paidLiveTicketTetris playerViewControl, change to visible");
        } else if (Intrinsics.areEqual(boolValueOf, Boolean.FALSE) && z3 && !z && z2) {
            View view3 = this.f;
            if (view3 != null) {
                UtilityKotlinExtentionsKt.LJIJJ(view3);
            }
            Jg("paidLiveTicketTetris playerViewControl, change to invisible");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("paidLiveTicketTetris playerViewControl, currentVisible = ");
        sb.append(z2);
        sb.append(", visible = ");
        sb.append(boolValueOf);
        sb.append(", AnimState = ");
        matchRoomLandScapeAnimUtil.getClass();
        sb.append(MatchRoomLandScapeAnimUtil.LIZLLL);
        Jg(StringBuilderCache.release(sb));
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0166  */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onLoad(java.lang.Object[] r16) {
        /*
            Method dump skipped, instructions count: 494
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1876407Gl.onLoad(java.lang.Object[]):void");
    }

    @Override // X.InterfaceC1893807Nd
    public final void b5(PaidSceneEnum sceneEnum, long j) {
        View view;
        Intrinsics.checkNotNullParameter(sceneEnum, "sceneEnum");
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("remain_second", Long.valueOf(j)));
        try {
            AutoFallbackHybridComponentContainer autoFallbackHybridComponentContainer = this.d;
            if (autoFallbackHybridComponentContainer != null) {
                String json = GsonHelper.get().toJson(mapMutableMapOf);
                json.toString();
                HybridCard hybridCard = autoFallbackHybridComponentContainer.c;
                if (hybridCard != null) {
                    hybridCard.sendJsEvent("onTrialLiveCountDown", json);
                }
            }
            DataCenter dataCenter = this.dataCenter;
            Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
            if (DataCenterExtensionsKt.isPortrait(dataCenter, true) && this.a) {
                View view2 = this.f;
                if ((view2 == null || view2.getVisibility() != 0) && (view = this.f) != null) {
                    UtilityKotlinExtentionsKt.LJIL(view);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.vsc.pai.w.pai9", "norem4sec4tfor9end", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("notify remain second error ! ");
            sb.append(e.getMessage());
            Jg(StringBuilderCache.release(sb));
        }
    }

    @Override // X.InterfaceC1893807Nd
    public final void M8(PaidSceneEnum sceneEnum, C07V8 card) {
        String strName;
        InterfaceC1910407Tn interfaceC1910407Tn;
        PaidSceneViewEntry paidSceneViewEntryPv0;
        Intrinsics.checkNotNullParameter(sceneEnum, "sceneEnum");
        Intrinsics.checkNotNullParameter(card, "card");
        if (this.g != sceneEnum) {
            this.a = false;
        }
        this.g = sceneEnum;
        String strVq0 = card.vq0();
        if (this.a && Intrinsics.areEqual(this.b, strVq0)) {
            Jg("loadConversionCard try load same card, skip");
            return;
        }
        if (strVq0 != null && strVq0.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("load paid conversion card finalUrl = ");
            sb.append(strVq0);
            Jg(StringBuilderCache.release(sb));
            C929640aBr c929640aBr = C929640aBr.LIZIZ;
            Map.Entry entryLIZIZ = KotlinUtilsKt.LIZIZ(C07NN.LIZLLL(this.dataCenter).Bg());
            if (entryLIZIZ != null && (interfaceC1910407Tn = (InterfaceC1910407Tn) entryLIZIZ.getValue()) != null && (paidSceneViewEntryPv0 = interfaceC1910407Tn.Pv0()) != null) {
                strName = paidSceneViewEntryPv0.name();
            } else {
                strName = null;
            }
            IPaidLiveTraceMonitor.DefaultImpls.trace$default(c929640aBr, IPaidLiveTraceMonitor.SERVICE.PAIDLIVE_AUDIENCE_TRY_WATCH_CARD_SHOW, null, null, strName, sceneEnum.name(), 6, null);
            this.a = true;
            Kg("startLoadUriTime");
            AutoFallbackHybridComponentContainer autoFallbackHybridComponentContainer = this.d;
            if (autoFallbackHybridComponentContainer != null) {
                autoFallbackHybridComponentContainer.LIZ(strVq0);
            }
            this.b = strVq0;
            return;
        }
        Jg("paid conversion card url is empty");
    }

    @Override // X.InterfaceC1893807Nd
    public final void d3(PaidSceneEnum sceneEnum, boolean z) {
        int i;
        InterfaceC1910407Tn interfaceC1910407TnPg;
        InterfaceC1910507To interfaceC1910507ToLJII;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(sceneEnum, "sceneEnum");
        if (this.d == null) {
            return;
        }
        if (C07YC.LIZJ()) {
            AbstractC1625090sHY abstractC1625090sHY = this.e;
            if (z) {
                if (abstractC1625090sHY == null || abstractC1625090sHY.isShowing()) {
                    return;
                }
            } else if (abstractC1625090sHY == null || !abstractC1625090sHY.isShowing()) {
                return;
            }
        } else {
            AutoFallbackHybridComponentContainer autoFallbackHybridComponentContainer = this.d;
            if (autoFallbackHybridComponentContainer != null) {
                int visibility = autoFallbackHybridComponentContainer.getVisibility();
                if (z) {
                    i = 0;
                } else {
                    i = 8;
                }
                if (visibility == i) {
                    return;
                }
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("update temp watch ticket component visible to ");
        sb.append(z);
        Jg(StringBuilderCache.release(sb));
        if (C07YC.LIZJ()) {
            AbstractC1625090sHY abstractC1625090sHY2 = this.e;
            if (z) {
                if (abstractC1625090sHY2 != null) {
                    abstractC1625090sHY2.show();
                }
                if (this.h) {
                    Kg("firstShowTime");
                    this.h = false;
                }
            } else {
                if (abstractC1625090sHY2 != null) {
                    abstractC1625090sHY2.dismiss();
                }
                interfaceC1910407TnPg = C07NN.LIZLLL(this.dataCenter).Pg(sceneEnum);
                if (interfaceC1910407TnPg != null && (interfaceC1910507ToLJII = C1915807Vp.LJII(interfaceC1910407TnPg)) != null) {
                    interfaceC1910507ToLJII.M81();
                }
            }
        } else {
            AutoFallbackHybridComponentContainer autoFallbackHybridComponentContainer2 = this.d;
            if (autoFallbackHybridComponentContainer2 != null) {
                UtilityKotlinExtentionsKt.LJJIFFI(autoFallbackHybridComponentContainer2, z);
            }
            if (!z) {
                interfaceC1910407TnPg = C07NN.LIZLLL(this.dataCenter).Pg(sceneEnum);
                if (interfaceC1910407TnPg != null) {
                    interfaceC1910507ToLJII.M81();
                }
            }
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            numValueOf = Integer.valueOf(dataCenter.hashCode());
        } else {
            numValueOf = null;
        }
        C1631206Kd c1631206KdLIZ = C1630906Ka.LIZ(numValueOf);
        if (c1631206KdLIZ != null) {
            c1631206KdLIZ.LIZIZ(new C1587250rIW(true, false, "CMD_PAY_PERFORM_TEMP_WATCH_TICKET Tetris"));
        }
    }
}
