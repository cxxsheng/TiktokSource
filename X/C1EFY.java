package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.privacy.model.CommonPanelParams;
import com.ss.android.ugc.aweme.shortvideo.cocreate.model.CoCreateMobParam;
import com.ss.android.ugc.aweme.shortvideo.cocreate.search.CoCreateUserPanel;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EFY, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EFY {
    @JvmStatic
    public static CoCreateUserPanel LIZ(FragmentManager fragmentManager, CommonPanelParams commonPanelParams, InterfaceC2244531CmO interfaceC2244531CmO, CoCreateMobParam coCreateMobParam) {
        CoCreateUserPanel coCreateUserPanel;
        Intrinsics.checkNotNullParameter(commonPanelParams, "commonPanelParams");
        Fragment fragmentFindFragmentByTag = null;
        if (fragmentManager != null) {
            fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("CoCreateUserPanel");
        }
        if (!(fragmentFindFragmentByTag instanceof CoCreateUserPanel) || (coCreateUserPanel = (CoCreateUserPanel) fragmentFindFragmentByTag) == null) {
            coCreateUserPanel = new CoCreateUserPanel();
        }
        coCreateUserPanel.setCommonPanelParams(commonPanelParams);
        coCreateUserPanel.setChecker(interfaceC2244531CmO);
        coCreateUserPanel.setMobParam(coCreateMobParam);
        try {
            if (!coCreateUserPanel.isAdded() && fragmentManager != null) {
                coCreateUserPanel.show(fragmentManager, "CoCreateUserPanel");
                return coCreateUserPanel;
            }
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.coc.sea.coc8", "s", "java/lang/IllegalStateException", ProfileManager.VERSION);
        }
        return coCreateUserPanel;
    }
}
