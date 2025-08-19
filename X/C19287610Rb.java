package X;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.ability.interf.IAbility;
import com.ss.android.ugc.aweme.profile.ui.core.MyPandaFragment;
import java.lang.ref.WeakReference;

/* renamed from: X.10Rb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19287610Rb {
    public static WeakReference<MyPandaFragment> LIZ;

    public static C19290610Sf LIZJ(Fragment fragment) {
        MyPandaFragment myPandaFragmentLIZ = LIZ(fragment);
        if (myPandaFragmentLIZ != null) {
            return myPandaFragmentLIZ.n;
        }
        return null;
    }

    public static MyPandaFragment LIZ(Fragment fragment) {
        if (fragment == null) {
            return null;
        }
        if (fragment instanceof MyPandaFragment) {
            return (MyPandaFragment) fragment;
        }
        return LIZ(fragment.getParentFragment());
    }

    public static Boolean LIZLLL(Fragment fragment) {
        C19290810Sh c19290810ShLIZIZ = LIZIZ(fragment);
        if (c19290810ShLIZIZ != null) {
            return Boolean.valueOf(C098S.LIZIZ(Boolean.valueOf(c19290810ShLIZIZ.a.LJJI())));
        }
        return null;
    }

    public static C19290810Sh LIZIZ(Fragment fragment) {
        WeakReference<MyPandaFragment> weakReference;
        MyPandaFragment myPandaFragmentLIZ = LIZ(fragment);
        if (myPandaFragmentLIZ == null && ((weakReference = LIZ) == null || (myPandaFragmentLIZ = weakReference.get()) == null)) {
            return null;
        }
        C788130Up6.LIZ.getClass();
        IAbility iAbilityLJFF = C788130Up6.LJFF(InterfaceC1326450kVs.class, myPandaFragmentLIZ);
        if (!(iAbilityLJFF instanceof C19290810Sh)) {
            return null;
        }
        return (C19290810Sh) iAbilityLJFF;
    }
}
