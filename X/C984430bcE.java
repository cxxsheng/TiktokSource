package X;

import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bcE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C984430bcE {
    public static int LIZ;
    public static NearbyPageType LIZIZ;
    public static int LIZJ = -1;
    public static boolean LIZLLL;

    public static void LIZ(NearbyPageType pageType, int i, boolean z) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        if (!z) {
            LIZLLL = false;
            return;
        }
        LIZLLL = true;
        LIZJ = i;
        LIZIZ = pageType;
    }
}
