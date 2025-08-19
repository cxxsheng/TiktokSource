package X;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Sb2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C728450Sb2 {
    public final int LIZ;
    public final int LIZIZ;
    public final InterfaceC728490Sb6 LIZJ;
    public final C0SXH LIZLLL;
    public final InterfaceC728580SbF LJ;

    public C728450Sb2() {
        this(0, 0, null, null, 31);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C728450Sb2)) {
            return false;
        }
        C728450Sb2 c728450Sb2 = (C728450Sb2) obj;
        return this.LIZ == c728450Sb2.LIZ && this.LIZIZ == c728450Sb2.LIZIZ && Intrinsics.areEqual(this.LIZJ, c728450Sb2.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c728450Sb2.LIZLLL) && Intrinsics.areEqual(this.LJ, c728450Sb2.LJ);
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        InterfaceC728490Sb6 interfaceC728490Sb6 = this.LIZJ;
        int iHashCode = (i + (interfaceC728490Sb6 == null ? 0 : interfaceC728490Sb6.hashCode())) * 31;
        C0SXH c0sxh = this.LIZLLL;
        int iHashCode2 = (iHashCode + (c0sxh == null ? 0 : c0sxh.hashCode())) * 31;
        InterfaceC728580SbF interfaceC728580SbF = this.LJ;
        return iHashCode2 + (interfaceC728580SbF != null ? interfaceC728580SbF.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EditStickerConfig(defaultVideoWidth=");
        sb.append(this.LIZ);
        sb.append(", defaultVideoHeight=");
        sb.append(this.LIZIZ);
        sb.append(", stickerDeleteViewFactory=");
        sb.append(this.LIZJ);
        sb.append(", borderLineViewFactory=");
        sb.append(this.LIZLLL);
        sb.append(", fakeFeedViewFactory=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v2, types: [X.0Sbk] */
    public C728450Sb2(int i, int i2, C0SZS c0szs, C728540SbB c728540SbB, int i3) {
        C728500Sb7 c728500Sb7;
        i = (i3 & 1) != 0 ? 0 : i;
        i2 = (i3 & 2) != 0 ? 0 : i2;
        if ((i3 & 4) != 0) {
            c728500Sb7 = C728500Sb7.LIZ;
        } else {
            c728500Sb7 = null;
        }
        C0SZS c0szs2 = (i3 & 8) != 0 ? new C0SXH() { // from class: X.0Sbk
            @Override // X.C0SXH
            public final C0SXG LIZ(int i4, Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                int i5 = C743860Szt.C;
                return C743500SzJ.LIZ(context, 0, 0, 0.0f, -1, 0.0f, null);
            }
        } : c0szs;
        c728540SbB = (i3 & 16) != 0 ? null : c728540SbB;
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = c728500Sb7;
        this.LIZLLL = c0szs2;
        this.LJ = c728540SbB;
    }
}
