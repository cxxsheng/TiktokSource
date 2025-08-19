package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d2n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1039340d2n implements InterfaceC961310b0w {
    public final boolean LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReplyRelationState(shouldShowReplyRelationTag=");
        sb.append(this.LIZ);
        sb.append(", fromText=");
        sb.append(this.LIZIZ);
        sb.append(", toText=");
        sb.append(this.LIZJ);
        sb.append(", labelText=");
        sb.append(this.LIZLLL);
        sb.append(", ipText=");
        sb.append(this.LJ);
        sb.append(", timeText=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int hashCode() {
        int i;
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        if (this.LIZ) {
            i = 1231;
        } else {
            i = 1237;
        }
        int i2 = i * 31;
        String str = this.LIZIZ;
        int iHashCode4 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i3 = (i2 + iHashCode) * 31;
        String str2 = this.LIZJ;
        if (str2 != null) {
            iHashCode2 = str2.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i4 = (i3 + iHashCode2) * 31;
        String str3 = this.LJ;
        if (str3 != null) {
            iHashCode3 = str3.hashCode();
        } else {
            iHashCode3 = 0;
        }
        int i5 = (i4 + iHashCode3) * 31;
        String str4 = this.LJFF;
        if (str4 != null) {
            iHashCode4 = str4.hashCode();
        }
        return i5 + iHashCode4;
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C1039340d2n.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.comment.adapter.vh.components.ReplyRelationState");
        C1039340d2n c1039340d2n = (C1039340d2n) obj;
        if (this.LIZ == c1039340d2n.LIZ && Intrinsics.areEqual(this.LIZIZ, c1039340d2n.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1039340d2n.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1039340d2n.LIZLLL) && Intrinsics.areEqual(this.LJ, c1039340d2n.LJ) && Intrinsics.areEqual(this.LJFF, c1039340d2n.LJFF)) {
            return true;
        }
        return false;
    }

    public C1039340d2n(boolean z, String str, String str2, String str3, String str4, String str5) {
        this.LIZ = z;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = str5;
    }
}
