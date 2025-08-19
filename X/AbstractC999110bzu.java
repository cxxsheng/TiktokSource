package X;

import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bzu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public abstract class AbstractC999110bzu implements InterfaceC787540Uo9 {
    public boolean LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;

    public abstract boolean LIZLLL(NearbyPageType nearbyPageType);

    public final void LIZJ(NearbyPageType pageType, boolean z) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZJ = z;
        C979490bUG.LIZ(new C0US8(z), pageType);
    }
}
