package X;

import android.app.Activity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.nita.Nita;
import com.bytedance.nita.view.NitaFullInflaterFactory;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DppPrefExp;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hzH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1229360hzH {
    public static boolean LIZ;

    public static void LIZIZ(Fragment fragment) {
        FragmentActivity activity;
        if (fragment != null && (activity = fragment.getActivity()) != null) {
            C1672450tVw c1672450tVwLIZ = Nita.LIZ(Nita.INSTANCE, "dpp_c2feed_footer_view", null, null, 6);
            c1672450tVwLIZ.b = activity;
            c1672450tVwLIZ.d = fragment;
            fragment.getLifecycle().addObserver(c1672450tVwLIZ);
            c1672450tVwLIZ.LIZIZ(R.layout.__res_0x7f0d0830);
            c1672450tVwLIZ.LIZ();
        }
    }

    public static void LIZJ(Activity activity) {
        if (LIZ) {
            return;
        }
        LIZ = true;
        if (DppPrefExp.LIZJ()) {
            C1672450tVw c1672450tVwLIZ = Nita.LIZ(Nita.INSTANCE, "detail_page_panel_view", NitaFullInflaterFactory.INSTANCE, null, 4);
            c1672450tVwLIZ.b = activity;
            c1672450tVwLIZ.LIZIZ(R.layout.__res_0x7f0d0836);
            c1672450tVwLIZ.LIZ();
            return;
        }
        C1672450tVw c1672450tVwLIZ2 = Nita.LIZ(Nita.INSTANCE, "detail_page_panel_view", null, null, 6);
        c1672450tVwLIZ2.b = activity;
        c1672450tVwLIZ2.LIZIZ(R.layout.__res_0x7f0d0836);
        c1672450tVwLIZ2.LIZ();
    }

    public static void LIZ(FragmentActivity activity, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Nita.INSTANCE.getClass();
        Nita.LJ(activity, "detail_page_panel_view");
        if (z) {
            Nita.LJ(activity, "dpp_sc_item_view");
        }
    }

    public static void LIZLLL(Activity activity, String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(activity, "activity");
        int iHashCode = source.hashCode();
        if (iHashCode != 111173) {
            if (iHashCode != 111188) {
                if (iHashCode == 1198641555 && source.equals("smart_preload")) {
                    LIZJ(activity);
                    return;
                }
                return;
            }
            if (!source.equals("pos")) {
                return;
            }
            LIZJ(activity);
            return;
        }
        if (!source.equals("pod")) {
            return;
        }
        LIZJ(activity);
    }
}
