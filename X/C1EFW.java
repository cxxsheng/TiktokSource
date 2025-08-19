package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.privacy.model.CommonPanelParams;
import com.ss.android.ugc.aweme.shortvideo.cocreate.model.CoCreateMobParam;
import com.ss.android.ugc.aweme.shortvideo.cocreate.search.CoCreateUserPanelV2;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EFW, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EFW {
    @JvmStatic
    public static CoCreateUserPanelV2 LIZ(FragmentManager fragmentManager, CommonPanelParams commonPanelParams, InterfaceC2244531CmO interfaceC2244531CmO, CoCreateMobParam coCreateMobParam, List roleList, boolean z) {
        CoCreateUserPanelV2 coCreateUserPanelV2;
        Intrinsics.checkNotNullParameter(commonPanelParams, "commonPanelParams");
        Intrinsics.checkNotNullParameter(roleList, "roleList");
        Fragment fragmentFindFragmentByTag = null;
        if (fragmentManager != null) {
            fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("CoCreateUserPanel");
        }
        if (!(fragmentFindFragmentByTag instanceof CoCreateUserPanelV2) || (coCreateUserPanelV2 = (CoCreateUserPanelV2) fragmentFindFragmentByTag) == null) {
            coCreateUserPanelV2 = new CoCreateUserPanelV2();
        }
        coCreateUserPanelV2.setCommonPanelParams(commonPanelParams);
        coCreateUserPanelV2.setChecker(interfaceC2244531CmO);
        coCreateUserPanelV2.setMobParam(coCreateMobParam);
        coCreateUserPanelV2.setRoleList(roleList);
        coCreateUserPanelV2.setImageMode(z);
        try {
            if (!coCreateUserPanelV2.isAdded() && fragmentManager != null) {
                coCreateUserPanelV2.show(fragmentManager, "CoCreateUserPanel");
                return coCreateUserPanelV2;
            }
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.coc.sea.CoCreateUserPanelV2$Companion", "s", "java/lang/IllegalStateException", ProfileManager.VERSION);
        }
        return coCreateUserPanelV2;
    }
}
