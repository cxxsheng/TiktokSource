package X;

import O.O;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.business.chat.root.HalfChatDialogFragment;
import com.ss.android.ugc.aweme.im.business.chat.root.RipsChatRoomFragment;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips.DI;

/* renamed from: X.0uxt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1728220uxt {
    public static final FragmentManager LIZIZ(int i, View view) {
        Fragment fragmentLIZ = LIZ(i, view);
        if (fragmentLIZ != null) {
            return fragmentLIZ.getChildFragmentManager();
        }
        return null;
    }

    public static final Fragment LIZ(int i, View view) {
        Fragment fragmentFindFragment;
        String simpleName;
        if (view == null) {
            return null;
        }
        try {
            fragmentFindFragment = FragmentManager.findFragment(view);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.ut.cha41", "fincha3rofrbexp", "java/lang/Exception", ProfileManager.VERSION);
            fragmentFindFragment = null;
        }
        IMModuleTag iMModuleTag = IMModuleTag.CHAT_ROOM;
        Integer numValueOf = Integer.valueOf(i);
        String simpleName2 = view.getClass().getSimpleName();
        if (fragmentFindFragment != null) {
            simpleName = fragmentFindFragment.getClass().getSimpleName();
        } else {
            simpleName = null;
        }
        IMLog2.LIZ(iMModuleTag, O.C("ImDialogBindLifeCycleSetting tag ", numValueOf, " bind fragment, view is ", simpleName2, " ,and fragment is ", simpleName), null);
        if (fragmentFindFragment == null) {
            return null;
        }
        if (!(fragmentFindFragment instanceof RipsChatRoomFragment) && !(fragmentFindFragment instanceof HalfChatDialogFragment)) {
            return null;
        }
        return fragmentFindFragment;
    }

    public static final FragmentManager LIZJ(DI di, int i) {
        String simpleName;
        Fragment fragment;
        Object objLIZ;
        IMModuleTag iMModuleTag = IMModuleTag.CHAT_ROOM;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImDialogBindLifeCycleSetting ");
        sb.append(i);
        sb.append(" get chatroom fragment ");
        if (di != null && (objLIZ = di.getInjectionAware().LIZ(Fragment.class, null)) != null) {
            simpleName = objLIZ.getClass().getSimpleName();
        } else {
            simpleName = null;
        }
        sb.append(simpleName);
        sb.append(" tag is ");
        sb.append(i);
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (di == null || (fragment = (Fragment) di.getInjectionAware().LIZ(Fragment.class, null)) == null || fragment.getHost() == null) {
            return null;
        }
        return fragment.getChildFragmentManager();
    }
}
