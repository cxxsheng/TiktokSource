package X;

import android.net.Uri;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pKs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1511830pKs {
    public final long LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final Uri LIZLLL;
    public final C16Q2<View> LJ;
    public final DialogInterfaceOnCancelListenerC1334350kic LJFF;
    public final InterfaceC20802716Lu LJI;
    public final String LJII;
    public final Boolean LJIIIIZZ;

    public C1511830pKs() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1511830pKs)) {
            return false;
        }
        C1511830pKs c1511830pKs = (C1511830pKs) obj;
        return this.LIZ == c1511830pKs.LIZ && this.LIZIZ == c1511830pKs.LIZIZ && this.LIZJ == c1511830pKs.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1511830pKs.LIZLLL) && Intrinsics.areEqual(this.LJ, c1511830pKs.LJ) && Intrinsics.areEqual(this.LJFF, c1511830pKs.LJFF) && Intrinsics.areEqual(this.LJI, c1511830pKs.LJI) && Intrinsics.areEqual(this.LJII, c1511830pKs.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1511830pKs.LJIIIIZZ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((((((int) (j ^ (j >>> 32))) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        Uri uri = this.LIZLLL;
        int iHashCode = (i + (uri == null ? 0 : uri.hashCode())) * 31;
        C16Q2<View> c16q2 = this.LJ;
        int iHashCode2 = (iHashCode + (c16q2 == null ? 0 : c16q2.hashCode())) * 31;
        DialogInterfaceOnCancelListenerC1334350kic dialogInterfaceOnCancelListenerC1334350kic = this.LJFF;
        int iHashCode3 = (iHashCode2 + (dialogInterfaceOnCancelListenerC1334350kic == null ? 0 : dialogInterfaceOnCancelListenerC1334350kic.hashCode())) * 31;
        InterfaceC20802716Lu interfaceC20802716Lu = this.LJI;
        int iHashCode4 = (iHashCode3 + (interfaceC20802716Lu == null ? 0 : interfaceC20802716Lu.hashCode())) * 31;
        String str = this.LJII;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.LJIIIIZZ;
        return iHashCode5 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GoodsDetailFragmentBuildParams(launchTimestamps=");
        sb.append(this.LIZ);
        sb.append(", isFull=");
        sb.append(this.LIZIZ);
        sb.append(", includeFullPageInCoordinatorLayout=");
        sb.append(this.LIZJ);
        sb.append(", passParams=");
        sb.append(this.LIZLLL);
        sb.append(", behaviorProvider=");
        sb.append(this.LJ);
        sb.append(", dialogFragment=");
        sb.append(this.LJFF);
        sb.append(", pageContainer=");
        sb.append(this.LJI);
        sb.append(", sessionId=");
        sb.append(this.LJII);
        sb.append(", isSplitPage=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1511830pKs(long j, boolean z, boolean z2, Uri uri, C16Q2 c16q2, DialogInterfaceOnCancelListenerC1334350kic dialogInterfaceOnCancelListenerC1334350kic, InterfaceC20802716Lu interfaceC20802716Lu, String str, int i) {
        uri = (i & 8) != 0 ? null : uri;
        c16q2 = (i & 16) != 0 ? null : c16q2;
        dialogInterfaceOnCancelListenerC1334350kic = (i & 32) != 0 ? null : dialogInterfaceOnCancelListenerC1334350kic;
        interfaceC20802716Lu = (i & 64) != 0 ? null : interfaceC20802716Lu;
        str = (i & 128) != 0 ? null : str;
        Boolean bool = (i & 256) != 0 ? Boolean.FALSE : null;
        this.LIZ = j;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = uri;
        this.LJ = c16q2;
        this.LJFF = dialogInterfaceOnCancelListenerC1334350kic;
        this.LJI = interfaceC20802716Lu;
        this.LJII = str;
        this.LJIIIIZZ = bool;
    }
}
