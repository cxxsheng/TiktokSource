package X;

import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c9B, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1004860c9B {
    public final NearbyPageType LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public boolean LJI;

    public C1004860c9B(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ = pageType;
    }

    public static void LIZ(int i, String str, int i2, NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct) {
        C1004930c9I c1004930c9I = new C1004930c9I();
        c1004930c9I.LIZ = i;
        c1004930c9I.LIZIZ = false;
        c1004930c9I.LIZJ = str;
        c1004930c9I.LJFF = Integer.valueOf(i2);
        c1004930c9I.LJI = true;
        c1004930c9I.LJII = 1;
        c1004930c9I.LJIIIIZZ = false;
        c1004930c9I.LJIIIZ = nearbyGeneralBubbleStruct;
        C1004750c90.LIZIZ(c1004930c9I.LIZ());
    }
}
