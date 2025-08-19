package X;

import com.bytedane.aweme.map.api.data.SimpleLatLng;
import java.math.BigDecimal;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Dnz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2271001Dnz {
    public static final C1920290zxg LIZ(SimpleLatLng simpleLatLng) {
        Intrinsics.checkNotNullParameter(simpleLatLng, "<this>");
        double d = 10000000;
        return new C1920290zxg(new BigDecimal(simpleLatLng.lat * d).setScale(0, 4).longValue(), new BigDecimal(simpleLatLng.lng * d).setScale(0, 4).longValue());
    }

    public static final SimpleLatLng LIZIZ(C1920290zxg c1920290zxg) {
        Intrinsics.checkNotNullParameter(c1920290zxg, "<this>");
        double d = 10000000;
        return new SimpleLatLng(new BigDecimal(c1920290zxg.LIZ / d).setScale(7, 4).doubleValue(), new BigDecimal(c1920290zxg.LIZIZ / d).setScale(7, 4).doubleValue());
    }
}
