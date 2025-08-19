package X;

import android.content.Context;
import com.ss.android.ugc.aweme.utils.NetworkUtils;

/* renamed from: X.0kVV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1326220kVV {
    public static NetworkUtils.NetworkType LIZ;
    public static NetworkUtils.NetworkType LIZIZ;

    public static boolean LIZ(Context context) {
        if (LIZIZ == null) {
            LIZIZ = NetworkUtils.LIZ(context);
        }
        if (LIZIZ != NetworkUtils.NetworkType.NONE) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ(Context context) {
        NetworkUtils.NetworkType networkType = LIZ;
        if (networkType == null || networkType == NetworkUtils.NetworkType.NONE) {
            LIZ = NetworkUtils.LIZ(context);
        }
        if (LIZ == NetworkUtils.NetworkType.WIFI) {
            return true;
        }
        return false;
    }
}
