package X;

import com.bytedance.bpea.basics.Cert;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.location.LocationCallback;
import com.ss.android.ugc.aweme.location.LocationResult;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15MB, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15MB {
    public static final /* synthetic */ int LIZ = 0;

    static {
        new LocationResult();
    }

    public static LocationResult LIZ(Cert cert) {
        Intrinsics.checkNotNullParameter(cert, "cert");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getLocation ");
        sb.append(cert.certToken());
        String msg = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(msg, "msg");
        return SimpleLocationHelper.Companion.getINSTANCE().getLocationFromCache(cert);
    }

    public static void LIZIZ(Cert cert, LocationCallback locationCallback) {
        Intrinsics.checkNotNullParameter(cert, "cert");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryLocate ");
        sb.append(cert.certToken());
        String msg = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(msg, "msg");
        SimpleLocationHelper.Companion.getINSTANCE().tryToLocate(cert, locationCallback);
    }
}
