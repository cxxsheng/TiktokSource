package X;

import android.net.Uri;
import com.bytedance.ies.bullet.service.base.utils.KitType;
import com.ss.android.ugc.aweme.SifAdSdkServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qLI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1550530qLI {
    public static boolean LIZ(String str) {
        KitType kitType;
        int iHashCode;
        Uri uri = Uri.parse(str);
        Intrinsics.checkNotNull(uri);
        String scheme = uri.getScheme();
        if (scheme != null && ((iHashCode = scheme.hashCode()) == 3213448 ? scheme.equals("http") : iHashCode == 99617003 && scheme.equals("https"))) {
            kitType = KitType.WEB;
        } else {
            kitType = KitType.LYNX;
        }
        int i = C1170060gRd.LIZ[kitType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                return false;
            }
            return SifAdSdkServiceImpl.LJIIJJI().LIZJ();
        }
        return SifAdSdkServiceImpl.LJIIJJI().LJI();
    }
}
