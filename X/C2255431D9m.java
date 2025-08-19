package X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.detail.model.PrivacySettingParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.privatestatussetting.privacysettingdialog.PrivacySettingDialogHolderFragment;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1D9m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2255431D9m {
    @JvmStatic
    public static void LIZ(PrivacySettingParam privacySettingParam) {
        BaseListFragmentPanel baseListFragmentPanel;
        Intrinsics.checkNotNullParameter(privacySettingParam, "privacySettingParam");
        View viewLJI = privacySettingParam.LJI();
        FragmentManager fragmentManagerLJFF = privacySettingParam.LJFF();
        Aweme awemeLIZ = privacySettingParam.LIZ();
        String strLIZJ = privacySettingParam.LIZJ();
        AbstractC1979207iN abstractC1979207iNLIZLLL = privacySettingParam.LIZLLL();
        if (abstractC1979207iNLIZLLL instanceof BaseListFragmentPanel) {
            baseListFragmentPanel = (BaseListFragmentPanel) abstractC1979207iNLIZLLL;
        } else {
            baseListFragmentPanel = null;
        }
        Integer numLIZIZ = privacySettingParam.LIZIZ();
        if (viewLJI != null && fragmentManagerLJFF != null && awemeLIZ != null && strLIZJ != null && numLIZIZ != null) {
            ViewGroup viewGroup = (ViewGroup) viewLJI;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.uof);
            Fragment fragmentFindFragmentByTag = fragmentManagerLJFF.findFragmentByTag("PrivacySettingDialogHolder");
            if (fragmentFindFragmentByTag != null) {
                FragmentTransaction fragmentTransactionBeginTransaction = fragmentManagerLJFF.beginTransaction();
                fragmentTransactionBeginTransaction.remove(fragmentFindFragmentByTag);
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
                RelativeLayout relativeLayout = new RelativeLayout(viewGroup.getContext());
                relativeLayout.setId(R.id.uof);
                SceneContextHookUtil.setViewInvokePoint(relativeLayout, "com.ss.android.ugc.aweme.privatestatussetting.privacysettingdialog.PrivacySettingDialogHolderFragment$Companion.showPrivacyDialog()");
                viewGroup.addView(relativeLayout, new ViewGroup.LayoutParams(-1, -1));
            }
            LifecycleOwner lifecycleOwnerLJ = privacySettingParam.LJ();
            PrivacySettingDialogHolderFragment privacySettingDialogHolderFragment = new PrivacySettingDialogHolderFragment();
            privacySettingDialogHolderFragment.k = awemeLIZ;
            privacySettingDialogHolderFragment.f = strLIZJ;
            privacySettingDialogHolderFragment.e = numLIZIZ.intValue();
            privacySettingDialogHolderFragment.j = baseListFragmentPanel;
            privacySettingDialogHolderFragment.f11781m = lifecycleOwnerLJ;
            FragmentTransaction fragmentTransactionBeginTransaction2 = fragmentManagerLJFF.beginTransaction();
            fragmentTransactionBeginTransaction2.add(R.id.uof, privacySettingDialogHolderFragment, "PrivacySettingDialogHolder");
            fragmentTransactionBeginTransaction2.commitAllowingStateLoss();
        }
    }
}
