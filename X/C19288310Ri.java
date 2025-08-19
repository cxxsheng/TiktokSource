package X;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.ability.interf.IAbility;
import com.ss.android.ugc.aweme.profile.ui.core.UserPandaFragment;
import java.lang.ref.WeakReference;
import kotlin.Deprecated;

/* renamed from: X.10Ri, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19288310Ri {
    public static WeakReference<UserPandaFragment> LIZ;

    public static C19290610Sf LIZ(Fragment fragment) {
        UserPandaFragment userPandaFragmentLIZIZ = LIZIZ(fragment);
        if (userPandaFragmentLIZIZ != null) {
            return userPandaFragmentLIZIZ.n;
        }
        return null;
    }

    @Deprecated(message = "请使用getProfilePageData()")
    public static C19348710g6 LIZJ(Fragment fragment) {
        UserPandaFragment userPandaFragmentLIZIZ = LIZIZ(fragment);
        if (userPandaFragmentLIZIZ != null) {
            return userPandaFragmentLIZIZ.N;
        }
        return null;
    }

    public static UserPandaFragment LIZIZ(Fragment fragment) {
        if (fragment == null) {
            return null;
        }
        if (fragment instanceof UserPandaFragment) {
            return (UserPandaFragment) fragment;
        }
        return LIZIZ(fragment.getParentFragment());
    }

    public static C19291410Sn LIZLLL(Fragment fragment) {
        WeakReference<UserPandaFragment> weakReference;
        UserPandaFragment userPandaFragmentLIZIZ = LIZIZ(fragment);
        if (userPandaFragmentLIZIZ == null && ((weakReference = LIZ) == null || (userPandaFragmentLIZIZ = weakReference.get()) == null)) {
            return null;
        }
        C788130Up6.LIZ.getClass();
        IAbility iAbilityLJFF = C788130Up6.LJFF(InterfaceC19292010St.class, userPandaFragmentLIZIZ);
        if (!(iAbilityLJFF instanceof C19291410Sn)) {
            return null;
        }
        return (C19291410Sn) iAbilityLJFF;
    }
}
