package X;

import android.content.Context;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DZr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2262241DZr {
    @JvmStatic
    public static boolean LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (C464000I1j.LIZIZ()) {
            return false;
        }
        if (C1326220kVV.LIZ(context)) {
            if (C1326220kVV.LIZIZ == null) {
                C1326220kVV.LIZIZ = NetworkUtils.LIZ(context);
            }
            if (C1326220kVV.LIZIZ != NetworkUtils.NetworkType.WIFI) {
                return false;
            }
        }
        return Keva.getRepo("keva_repo_profile_component").getBoolean(C08RA.LIZ("dynamic_cover_consumer_show_dynamic_cover"), false);
    }
}
