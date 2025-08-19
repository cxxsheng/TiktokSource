package X;

import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.ies.popviewmanager.PopViewBusiness;
import com.bytedance.ies.popviewmanager.PopViewDescription;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.popviewmanager.PopViewOwner;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.triggerbarrier.Avoid;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.pad.palycontrol.autoplay.data.PadAutoPlayKeva;
import com.ss.android.ugc.aweme.feed.plato.business.pad.palycontrol.autoplay.dialog.FeedAutoNextEnablePromptStyle1DialogFragment;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.main.manager.EnterHomeTrigger;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.experiment.PadLongPressSpeedExperiment;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.jvm.internal.Intrinsics;

@PopViewBusiness(business = "UG")
@PopViewOwner(owner = "yanguangyu")
@PopViewDescription(description = "引导开启「自动连播」")
/* renamed from: X.11D4, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C11D4 implements InterfaceC19821612aB {
    public static final C11D4 LIZ = new C11D4();
    public static final C19507611Dr LIZIZ = new AbstractC19823812aX<DialogFragment>() { // from class: X.11Dr
        @Override // com.bytedance.ies.popviewmanager.IPopViewTask
        public final Object LIZLLL(C112J context) {
            FragmentManager supportFragmentManager;
            FeedAutoNextEnablePromptStyle1DialogFragment feedAutoNextEnablePromptStyle1DialogFragment;
            Intrinsics.checkNotNullParameter(context, "context");
            FragmentActivity fragmentActivityLIZJ = context.LIZJ();
            if (fragmentActivityLIZJ != null && (supportFragmentManager = fragmentActivityLIZJ.getSupportFragmentManager()) != null) {
                C11D4 c11d4 = C11D4.LIZ;
                Aweme aweme = (Aweme) PopViewManager.LIZLLL("ShowAutoPlayPromptRegistry");
                PadAutoPlayKeva.LIZIZ("pad_all_scene_auto_play_guide_show_key", true);
                FeedAutoNextEnablePromptStyle1DialogFragment.Companion.getClass();
                String canonicalName = FeedAutoNextEnablePromptStyle1DialogFragment.class.getCanonicalName();
                Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag(canonicalName);
                if (!(fragmentFindFragmentByTag instanceof FeedAutoNextEnablePromptStyle1DialogFragment) || (feedAutoNextEnablePromptStyle1DialogFragment = (FeedAutoNextEnablePromptStyle1DialogFragment) fragmentFindFragmentByTag) == null) {
                    feedAutoNextEnablePromptStyle1DialogFragment = new FeedAutoNextEnablePromptStyle1DialogFragment();
                }
                feedAutoNextEnablePromptStyle1DialogFragment.setMAweme(aweme);
                FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
                fragmentTransactionBeginTransaction.add(feedAutoNextEnablePromptStyle1DialogFragment, canonicalName);
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                return feedAutoNextEnablePromptStyle1DialogFragment;
            }
            ALog.w("ShowAutoPlayPopViewTask", "host activity is not FragmentActivity");
            return null;
        }

        @Override // X.InterfaceC1022400cbT
        public final boolean canShowBySync(C112J context) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (C1110110esw.LIZ("ShowAutoPlayPromptRegistry")) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("needMutePopupForNewUser() called with: popupStrategyId = ");
                sb.append(C11D4.LIZ);
                CrashlyticsWrapper.log(4, "UserPopupStrategyImpl", StringBuilderCache.release(sb));
                return false;
            }
            IPadCommonServiceDelegate iPadCommonServiceDelegate = IPadCommonServiceDelegate.INSTANCE;
            if ((!iPadCommonServiceDelegate.LJII() && !iPadCommonServiceDelegate.LJIILJJIL()) || !C2375009Cf.LIZ().getBoolean("hasSwipedUp", false) || PadLongPressSpeedExperiment.LIZ().LIZJ()) {
                return false;
            }
            return !PadAutoPlayKeva.LIZ("pad_all_scene_auto_play_guide_show_key", false);
        }
    };
    public static final EnterHomeTrigger LIZJ = EnterHomeTrigger.LIZ;
    public static final C19822912aO LIZLLL = C19822912aO.LIZJ;

    @Override // X.InterfaceC19821612aB
    public final String getId() {
        return "ShowAutoPlayPromptRegistry";
    }

    @Override // X.InterfaceC19821612aB
    public final int getPriority() {
        return UserPublishActiveness.INVALID_VALUE;
    }

    @Override // X.InterfaceC19821612aB
    public final C11EK getBarrierCondition() {
        return Avoid.INSTANCE;
    }

    @Override // X.InterfaceC19821612aB
    public final AbstractC19823412aT getCondition() {
        return LIZLLL;
    }

    @Override // X.InterfaceC19821612aB
    public final AbstractC856610XcG getTask() {
        return LIZIZ;
    }

    @Override // X.InterfaceC19821612aB
    public final Trigger getTrigger() {
        return LIZJ;
    }
}
