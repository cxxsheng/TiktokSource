package X;

import android.view.View;
import androidx.core.view.KeyEventDispatcher;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.popviewmanager.PopViewState;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.im.plane.guide.ImPlaneHomepageGuideDialog;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.experiment.ABImGlobalPlaneExp;
import com.ss.android.ugc.aweme.main.IMainActivity;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15eR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20612415eR extends AbstractC19823812aX<DialogFragment> {
    public static boolean c;
    public final String b = "Homepage";

    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
    public final Object LIZLLL(C112J context) {
        Fragment fragment;
        FragmentManager childFragmentManager;
        Intrinsics.checkNotNullParameter(context, "context");
        ImPlaneHomepageGuideDialog imPlaneHomepageGuideDialog = new ImPlaneHomepageGuideDialog();
        View viewPB0 = null;
        if (Intrinsics.areEqual(this.b, "Homepage")) {
            InterfaceC853660XUb topCornerAbility = EzHomePage.getTopCornerAbility();
            if (topCornerAbility != null) {
                viewPB0 = topCornerAbility.PB0("homepage_left_airplane");
            }
            imPlaneHomepageGuideDialog.setHighlightAnchorView(viewPB0);
        } else if (Intrinsics.areEqual(this.b, "Familiar")) {
            C157W familiarTab = PlatformAbility.LIZIZ.getFamiliarTab();
            FragmentActivity fragmentActivityLIZJ = context.LIZJ();
            Intrinsics.checkNotNull(fragmentActivityLIZJ, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            imPlaneHomepageGuideDialog.setHighlightAnchorView(familiarTab.LJIILJJIL(fragmentActivityLIZJ));
        }
        LifecycleOwner lifecycleOwner = context.LIZIZ;
        if ((lifecycleOwner instanceof Fragment) && (fragment = (Fragment) lifecycleOwner) != null && (childFragmentManager = fragment.getChildFragmentManager()) != null) {
            imPlaneHomepageGuideDialog.showNow(childFragmentManager, "ImPlaneHomepageGuideDialog");
            IMKevaConfig.Companion.getClass();
            C1750190vXK.LIZ().setImPlaneHomepageEntranceGuideAleadyShow(true);
        }
        return imPlaneHomepageGuideDialog;
    }

    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        Fragment curFragment;
        Fragment curFragment2;
        IMainActivity iMainActivity;
        IMainActivity iMainActivity2;
        String strCurrentShowTab;
        IMainActivity iMainActivity3;
        Intrinsics.checkNotNullParameter(context, "context");
        boolean zLJIILL = false;
        if (!ABImGlobalPlaneExp.LIZ()) {
            return false;
        }
        IMKevaConfig.Companion.getClass();
        if (C1750190vXK.LIZ().getImPlaneHomepageEntranceGuideAleadyShow() || c) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("canShowBySync context:");
        sb.append(context);
        sb.append(" from=");
        sb.append(this.b);
        sb.append(' ');
        KeyEventDispatcher.Component componentLIZJ = context.LIZJ();
        Fragment curFragment3 = null;
        if ((componentLIZJ instanceof IMainActivity) && (iMainActivity3 = (IMainActivity) componentLIZJ) != null) {
            curFragment = iMainActivity3.getCurFragment();
        } else {
            curFragment = null;
        }
        sb.append(curFragment);
        StringBuilderCache.release(sb);
        FragmentActivity fragmentActivityLIZJ = context.LIZJ();
        if (Intrinsics.areEqual(this.b, "Homepage")) {
            if (fragmentActivityLIZJ != null) {
                AbstractC21647719h2.w.getClass();
                if (Intrinsics.areEqual(C565630M0g.LIZ(fragmentActivityLIZJ).getCurrentPagerName(), "page_feed")) {
                    IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                    if (bottomTabAbility != null) {
                        strCurrentShowTab = bottomTabAbility.currentShowTab();
                    } else {
                        strCurrentShowTab = null;
                    }
                    if (Intrinsics.areEqual(strCurrentShowTab, "homepage_home")) {
                        zLJIILL = true;
                    }
                }
            }
        } else if (Intrinsics.areEqual(this.b, "Familiar")) {
            C157W familiarTab = PlatformAbility.LIZIZ.getFamiliarTab();
            KeyEventDispatcher.Component componentLIZJ2 = context.LIZJ();
            if ((componentLIZJ2 instanceof IMainActivity) && (iMainActivity = (IMainActivity) componentLIZJ2) != null) {
                curFragment2 = iMainActivity.getCurFragment();
            } else {
                curFragment2 = null;
            }
            zLJIILL = familiarTab.LJIILL(curFragment2);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("canShowBySync context:");
        sb2.append(context);
        sb2.append(" from=");
        sb2.append(this.b);
        sb2.append(" fragment=");
        KeyEventDispatcher.Component componentLIZJ3 = context.LIZJ();
        if ((componentLIZJ3 instanceof IMainActivity) && (iMainActivity2 = (IMainActivity) componentLIZJ3) != null) {
            curFragment3 = iMainActivity2.getCurFragment();
        }
        sb2.append(curFragment3);
        sb2.append(" can=");
        sb2.append(zLJIILL);
        StringBuilderCache.release(sb2);
        return zLJIILL;
    }

    @Override // X.AbstractC856610XcG
    public final void onPopViewStateChanged(PopViewState fromState, PopViewState toState) {
        Intrinsics.checkNotNullParameter(fromState, "fromState");
        Intrinsics.checkNotNullParameter(toState, "toState");
        super.onPopViewStateChanged(fromState, toState);
    }
}
