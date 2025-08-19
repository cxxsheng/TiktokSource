package X;

import android.net.Uri;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pKq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1511810pKq {
    public final long LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final Uri LIZLLL;
    public final InterfaceC1361680lQh<View> LJ;
    public final DialogInterfaceOnCancelListenerC1334380kif LJFF;
    public final C16ME LJI;
    public final String LJII;
    public final Boolean LJIIIIZZ;

    public C1511810pKq() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1511810pKq)) {
            return false;
        }
        C1511810pKq c1511810pKq = (C1511810pKq) obj;
        return this.LIZ == c1511810pKq.LIZ && this.LIZIZ == c1511810pKq.LIZIZ && this.LIZJ == c1511810pKq.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1511810pKq.LIZLLL) && Intrinsics.areEqual(this.LJ, c1511810pKq.LJ) && Intrinsics.areEqual(this.LJFF, c1511810pKq.LJFF) && Intrinsics.areEqual(this.LJI, c1511810pKq.LJI) && Intrinsics.areEqual(this.LJII, c1511810pKq.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1511810pKq.LJIIIIZZ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((((((int) (j ^ (j >>> 32))) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        Uri uri = this.LIZLLL;
        int iHashCode = (i + (uri == null ? 0 : uri.hashCode())) * 31;
        InterfaceC1361680lQh<View> interfaceC1361680lQh = this.LJ;
        int iHashCode2 = (iHashCode + (interfaceC1361680lQh == null ? 0 : interfaceC1361680lQh.hashCode())) * 31;
        DialogInterfaceOnCancelListenerC1334380kif dialogInterfaceOnCancelListenerC1334380kif = this.LJFF;
        int iHashCode3 = (iHashCode2 + (dialogInterfaceOnCancelListenerC1334380kif == null ? 0 : dialogInterfaceOnCancelListenerC1334380kif.hashCode())) * 31;
        C16ME c16me = this.LJI;
        int iHashCode4 = (iHashCode3 + (c16me == null ? 0 : c16me.hashCode())) * 31;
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

    public C1511810pKq(long j, boolean z, boolean z2, Uri uri, InterfaceC1361680lQh interfaceC1361680lQh, DialogInterfaceOnCancelListenerC1334380kif dialogInterfaceOnCancelListenerC1334380kif, C16ME c16me, String str, Boolean bool, int i) {
        uri = (i & 8) != 0 ? null : uri;
        interfaceC1361680lQh = (i & 16) != 0 ? null : interfaceC1361680lQh;
        dialogInterfaceOnCancelListenerC1334380kif = (i & 32) != 0 ? null : dialogInterfaceOnCancelListenerC1334380kif;
        c16me = (i & 64) != 0 ? null : c16me;
        str = (i & 128) != 0 ? null : str;
        bool = (i & 256) != 0 ? Boolean.FALSE : bool;
        this.LIZ = j;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = uri;
        this.LJ = interfaceC1361680lQh;
        this.LJFF = dialogInterfaceOnCancelListenerC1334380kif;
        this.LJI = c16me;
        this.LJII = str;
        this.LJIIIIZZ = bool;
    }
}
