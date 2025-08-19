package X;

import android.content.Context;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.back_ground_play.datasource.BgPlayAwemeRecommendFlow;
import com.ss.android.ugc.aweme.back_ground_play.helper.BgPlayHelper;
import com.ss.android.ugc.aweme.back_ground_play.helper.BgPlaybackModeHelper;
import com.ss.android.ugc.aweme.back_ground_play.impl.KeepBgPlayServiceImpl;
import com.ss.android.ugc.aweme.back_ground_play.model.BgPlayAbilityConfig;
import com.ss.android.ugc.aweme.back_ground_play.settings.BgAudioPlayAutoPlayConfig;
import com.ss.android.ugc.aweme.back_ground_play.settings.BgAudioPlaybackModeConfig;
import com.ss.android.ugc.aweme.back_ground_play.settings.BgPIPPlayOptConfig;
import com.ss.android.ugc.aweme.back_ground_play.settings.BgPlaySwitchOptConfig;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.experiments.PortraitSupportTimingCloseExp;
import com.ss.android.ugc.aweme.feed.detail_page_panel.DetailPagePanelProxy;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay.AutoPlayViewModel;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.keepbgplay.KeepBgPlayComponent;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.player.VideoPlayManager;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tTz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1671240tTz {
    public final /* synthetic */ KeepBgPlayComponent LIZ;

    public final void LIZJ() {
        int iLLI = this.LIZ.LLI();
        KeepBgPlayComponent keepBgPlayComponent = this.LIZ;
        InterfaceC1671250tU0 interfaceC1671250tU0 = keepBgPlayComponent.k;
        if (interfaceC1671250tU0 != null) {
            interfaceC1671250tU0.LJIIIZ(iLLI, keepBgPlayComponent.a.feedPlayerContext().LJIIJ().getCurrentPosition());
        }
    }

    public final void LJ() {
        InterfaceC1671250tU0 interfaceC1671250tU0;
        CrashlyticsWrapper.log(6, "KeepBgPlayComponent", "unbindService");
        InterfaceC1671250tU0 interfaceC1671250tU02 = this.LIZ.k;
        if (interfaceC1671250tU02 != null && interfaceC1671250tU02.LIZLLL() && (interfaceC1671250tU0 = this.LIZ.k) != null) {
            interfaceC1671250tU0.LJII();
        }
    }

    public final boolean LIZ() {
        FragmentActivity activity;
        boolean z;
        Fragment fragment = this.LIZ.getFragment();
        if (fragment != null) {
            activity = fragment.getActivity();
        } else {
            activity = null;
        }
        if (!Intrinsics.areEqual(activity, ActivityStack.getValidTopActivity()) || DetailPagePanelProxy.LIZIZ(activity)) {
            return false;
        }
        if (!BgPIPPlayOptConfig.LIZ() ? !(!KeepBgPlayServiceImpl.LJFF().LIZJ() || C1671290tU4.LJIILJJIL()) : !(!KeepBgPlayServiceImpl.LJFF().LIZJ() && !C1671290tU4.LJIILJJIL())) {
            z = true;
        } else {
            z = false;
        }
        boolean zLIZLLL = C1671300tU5.LIZIZ.LIZLLL(this.LIZ.LJLIL());
        if ((!z && !zLIZLLL) || !C1671290tU4.LJIIZILJ(this.LIZ.LJLIL()) || C1671290tU4.LJIIIZ(this.LIZ.getFragment()) || C1671290tU4.LJIILLIIL(activity, new C1091720ePH(this.LIZ.a.getFeedParamP()).LIZ)) {
            return false;
        }
        return true;
    }

    public final void LIZIZ() {
        String tabName;
        Boolean boolValueOf;
        boolean z;
        String aid;
        String tabName2;
        boolean z2;
        String tabName3;
        boolean z3;
        Context context;
        CrashlyticsWrapper.log(6, "KeepBgPlayComponent", "startBgPlay");
        KeepBgPlayComponent keepBgPlayComponent = this.LIZ;
        String eventType = keepBgPlayComponent.getEventType();
        FeedParam paramP = this.LIZ.a.getParamP();
        String aid2 = null;
        if (paramP != null) {
            tabName = paramP.getTabName();
        } else {
            tabName = null;
        }
        AutoPlayViewModel autoPlayViewModel = (AutoPlayViewModel) this.LIZ.w.getValue();
        if (autoPlayViewModel != null) {
            boolValueOf = Boolean.valueOf(autoPlayViewModel.Zk1());
        } else {
            boolValueOf = null;
        }
        if (AppMonitor.INSTANCE.isAppBackground() && C1671290tU4.LJFF() && !C1671290tU4.LJIILJJIL() && (!BgAudioPlaybackModeConfig.LIZLLL() ? !(!BgAudioPlaybackModeConfig.LIZJ() || !C1671290tU4.LJIJ(eventType, tabName) || !Intrinsics.areEqual(boolValueOf, Boolean.TRUE) || !TextUtils.equals(eventType, "homepage_hot")) : !(!BgPlaybackModeHelper.LIZ() || !TextUtils.equals(eventType, "homepage_hot")))) {
            z = true;
        } else {
            z = false;
        }
        keepBgPlayComponent.j = z;
        if (this.LIZ.j) {
            BgPlayAwemeRecommendFlow bgPlayAwemeRecommendFlow = BgPlayAwemeRecommendFlow.i;
            bgPlayAwemeRecommendFlow.h = false;
            ((ArrayList) bgPlayAwemeRecommendFlow.d).clear();
            Aweme currentAweme = this.LIZ.getCurrentAweme();
            int iLJJLIL = this.LIZ.LJJLIL();
            InterfaceC1659530tB6 feedContext = this.LIZ.a;
            Intrinsics.checkNotNullParameter(feedContext, "feedContext");
            bgPlayAwemeRecommendFlow.f = currentAweme;
            bgPlayAwemeRecommendFlow.g = currentAweme;
            bgPlayAwemeRecommendFlow.e = feedContext.getFeedParamP();
            ((ArrayList) bgPlayAwemeRecommendFlow.d).addAll(feedContext.feedDataContext().v3().subList(0, iLJJLIL));
            if (currentAweme != null) {
                ((ArrayList) bgPlayAwemeRecommendFlow.d).add(currentAweme);
            }
            bgPlayAwemeRecommendFlow.Zk1(null);
        }
        BgPlayHelper.LIZ = true;
        Aweme awemeLJLIL = this.LIZ.LJLIL();
        if (awemeLJLIL != null) {
            aid = awemeLJLIL.getAid();
        } else {
            aid = null;
        }
        BgPlayHelper.LIZIZ = aid;
        C2062207vl c2062207vl = BgAudioPlayAutoPlayConfig.LIZ;
        String eventType2 = this.LIZ.getEventType();
        FeedParam paramP2 = this.LIZ.a.getParamP();
        String str = "";
        if (paramP2 == null || (tabName2 = paramP2.getTabName()) == null) {
            tabName2 = "";
        }
        if ((BgAudioPlayAutoPlayConfig.LJ(eventType2, tabName2) || this.LIZ.LJLLI()) && C1671290tU4.LJI()) {
            this.LIZ.a.feedPlayerContext().LJIIJJI().setRadioModeEnable(true);
        }
        KeepBgPlayComponent keepBgPlayComponent2 = this.LIZ;
        keepBgPlayComponent2.o = (Boolean) keepBgPlayComponent2.a.feedPlayerContext().LJIIJ().LLIIJLIL().execCommand(new C13QC());
        this.LIZ.a.feedPlayerContext().LJIIJ().LLIIJLIL().execCommand(new C1685790trS(false));
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
        C1068800doJ.LJFF(eventMapBuilderNewBuilder, this.LIZ, CollectionsKt__CollectionsKt.emptyList());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("background_play_start", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.keepbgplay.KeepBgPlayComponent", "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.keepbgplay.KeepBgPlayComponent$keepBgPlayAbilityProxy$1", "bindService", "()V", "0");
        KeepBgPlayComponent keepBgPlayComponent3 = this.LIZ;
        if (keepBgPlayComponent3.k == null && keepBgPlayComponent3.getContext() != null && (context = this.LIZ.getContext()) != null) {
            KeepBgPlayComponent keepBgPlayComponent4 = this.LIZ;
            keepBgPlayComponent4.k = KeepBgPlayServiceImpl.LJFF().LJ(context, keepBgPlayComponent4.LJLIL());
            StringBuilder sb = StringBuilderCache.get();
            sb.append("bgPlayConnection = ");
            sb.append(keepBgPlayComponent4.k);
            sb.append(", buildConnection");
            CrashlyticsWrapper.log(6, "KeepBgPlayComponent", StringBuilderCache.release(sb));
        }
        KeepBgPlayComponent keepBgPlayComponent5 = this.LIZ;
        InterfaceC1671250tU0 interfaceC1671250tU0 = keepBgPlayComponent5.k;
        if (interfaceC1671250tU0 != null) {
            if (BgAudioPlaybackModeConfig.LIZIZ()) {
                if (keepBgPlayComponent5.LJLLI() && C1671290tU4.LJII()) {
                    Aweme awemeLJLIL2 = keepBgPlayComponent5.LJLIL();
                    if (awemeLJLIL2 != null && keepBgPlayComponent5.LJL(awemeLJLIL2) > 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    interfaceC1671250tU0.LIZIZ(new BgPlayAbilityConfig(true, false, false, z3, true, 6));
                } else {
                    interfaceC1671250tU0.LIZIZ(new BgPlayAbilityConfig(false, true, true, false, false, 24));
                }
            } else {
                String eventType3 = keepBgPlayComponent5.getEventType();
                FeedParam paramP3 = keepBgPlayComponent5.a.getParamP();
                if (paramP3 != null && (tabName3 = paramP3.getTabName()) != null) {
                    str = tabName3;
                }
                if (BgAudioPlayAutoPlayConfig.LJ(eventType3, str) && C1671290tU4.LJI()) {
                    Aweme awemeLJLIL3 = keepBgPlayComponent5.LJLIL();
                    if (awemeLJLIL3 != null && keepBgPlayComponent5.LJL(awemeLJLIL3) > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    interfaceC1671250tU0.LIZIZ(new BgPlayAbilityConfig(true, false, false, z2, true, 6));
                } else {
                    interfaceC1671250tU0.LIZIZ(new BgPlayAbilityConfig(false, true, true, false, false, 24));
                }
            }
        }
        InterfaceC1671250tU0 interfaceC1671250tU02 = this.LIZ.k;
        if (interfaceC1671250tU02 != null && !interfaceC1671250tU02.LIZLLL()) {
            Aweme awemeLJLIL4 = this.LIZ.LJLIL();
            if (awemeLJLIL4 != null) {
                KeepBgPlayComponent keepBgPlayComponent6 = this.LIZ;
                InterfaceC1671250tU0 interfaceC1671250tU03 = keepBgPlayComponent6.k;
                if (interfaceC1671250tU03 != null) {
                    interfaceC1671250tU03.LJI(keepBgPlayComponent6);
                }
                InterfaceC1671250tU0 interfaceC1671250tU04 = keepBgPlayComponent6.k;
                if (interfaceC1671250tU04 != null) {
                    interfaceC1671250tU04.LIZ(keepBgPlayComponent6.D);
                }
                InterfaceC1671250tU0 interfaceC1671250tU05 = keepBgPlayComponent6.k;
                if (interfaceC1671250tU05 != null) {
                    interfaceC1671250tU05.LJIIIIZZ(awemeLJLIL4);
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("bgPlayConnection = ");
                sb2.append(keepBgPlayComponent6.k);
                sb2.append(", bindService");
                CrashlyticsWrapper.log(6, "KeepBgPlayComponent", StringBuilderCache.release(sb2));
            }
        } else {
            InterfaceC1671250tU0 interfaceC1671250tU06 = this.LIZ.k;
            if (interfaceC1671250tU06 != null) {
                interfaceC1671250tU06.LIZJ();
            }
        }
        LIZJ();
        this.LIZ.a.feedPlayerContext().observerForever(this.LIZ.F);
        if (BgPlaySwitchOptConfig.LIZIZ() && !C1671290tU4.LJFF() && C1671290tU4.LJIILJJIL() && C1678910tgM.LIZ() && this.LIZ.D.isPlaying()) {
            this.LIZ.D.tryPause();
        }
        if (PortraitSupportTimingCloseExp.LIZ()) {
            ((LiveData) BgPlayHelper.LIZJ.getValue()).observeForever((Observer) this.LIZ.A.getValue());
            ((LiveData) BgPlayHelper.LIZLLL.getValue()).observeForever((Observer) this.LIZ.B.getValue());
        }
        KeepBgPlayComponent keepBgPlayComponent7 = this.LIZ;
        Aweme awemeLJLIL5 = keepBgPlayComponent7.LJLIL();
        if (awemeLJLIL5 != null) {
            aid2 = awemeLJLIL5.getAid();
        }
        keepBgPlayComponent7.f9958t = aid2;
        KeepBgPlayComponent keepBgPlayComponent8 = this.LIZ;
        keepBgPlayComponent8.u = keepBgPlayComponent8.a.feedPlayerContext().LJII();
        VideoPlayManager.LIZ.getClass();
        VideoPlayManager.LJFF = true;
    }

    public C1671240tTz(KeepBgPlayComponent keepBgPlayComponent) {
        this.LIZ = keepBgPlayComponent;
    }

    public final void LIZLLL(long j) {
        if (j <= 0) {
            this.LIZ.a.feedPlayerContext().LJJIIZ(0.0f);
            KeepBgPlayComponent keepBgPlayComponent = this.LIZ;
            int iLLI = keepBgPlayComponent.LLI();
            InterfaceC1671250tU0 interfaceC1671250tU0 = keepBgPlayComponent.k;
            if (interfaceC1671250tU0 != null) {
                interfaceC1671250tU0.LJIIIZ(iLLI, 0L);
                return;
            }
            return;
        }
        long duration = this.LIZ.a.feedPlayerContext().LJIIJ().getDuration();
        KeepBgPlayComponent keepBgPlayComponent2 = this.LIZ;
        if (duration <= 0) {
            return;
        }
        keepBgPlayComponent2.a.feedPlayerContext().LJJIIZ((j * 100) / duration);
        int iLLI2 = keepBgPlayComponent2.LLI();
        InterfaceC1671250tU0 interfaceC1671250tU02 = keepBgPlayComponent2.k;
        if (interfaceC1671250tU02 == null) {
            return;
        }
        interfaceC1671250tU02.LJIIIZ(iLLI2, j);
    }
}
