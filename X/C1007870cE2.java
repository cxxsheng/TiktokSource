package X;

import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.fence.NearbyC2SearchStyleConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cE2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1007870cE2 {
    public final String LIZ;
    public final NearbyC2SearchStyleConfig LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final NearbyPageType LJ;
    public final LifecycleOwner LJFF;
    public final boolean LJI;
    public final boolean LJII;

    public C1007870cE2(String enterFrom, NearbyC2SearchStyleConfig nearbyC2SearchStyleConfig, String str, String str2, NearbyPageType nearbyPageType, C990460blx lifecycleOwner, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.LIZ = enterFrom;
        this.LIZIZ = nearbyC2SearchStyleConfig;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = nearbyPageType;
        this.LJFF = lifecycleOwner;
        this.LJI = z;
        this.LJII = z2;
    }
}
