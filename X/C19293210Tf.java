package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.main.IMainActivity;
import java.util.HashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Tf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19293210Tf {
    @JvmStatic
    public static C19361110i6 LIZ(Fragment fragment, boolean z) {
        Fragment fragmentLIZIZ;
        int iHashCode;
        FragmentActivity activity;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (z) {
            fragmentLIZIZ = C19287610Rb.LIZ(fragment);
        } else {
            fragmentLIZIZ = C19288310Ri.LIZIZ(fragment);
        }
        if (fragmentLIZIZ != null) {
            iHashCode = fragmentLIZIZ.hashCode();
        } else {
            iHashCode = 0;
        }
        HashMap<Integer, C19361110i6> map = C19361110i6.LJIJJLI;
        C19361110i6 c19361110i6 = map.get(Integer.valueOf(iHashCode));
        if (c19361110i6 == null) {
            c19361110i6 = new C19361110i6(z);
            if (z) {
                if (fragmentLIZIZ != null) {
                    activity = fragmentLIZIZ.getActivity();
                } else {
                    activity = null;
                }
                if (activity instanceof IMainActivity) {
                    c19361110i6.LIZJ = C19293310Tg.LIZIZ;
                }
            }
            map.put(Integer.valueOf(iHashCode), c19361110i6);
        }
        return c19361110i6;
    }
}
