package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TVk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C752090TVk {
    public final InterfaceC741680SwN LIZ;
    public final String LIZIZ;
    public final InfiniClipOriginalData LIZJ;
    public String LIZLLL;
    public boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C752090TVk)) {
            return false;
        }
        C752090TVk c752090TVk = (C752090TVk) obj;
        return Intrinsics.areEqual(this.LIZ, c752090TVk.LIZ) && Intrinsics.areEqual(this.LIZIZ, c752090TVk.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c752090TVk.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c752090TVk.LIZLLL) && this.LJ == c752090TVk.LJ;
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        String str = this.LIZLLL;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + (this.LJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CopyToDraftInfo(pack=");
        sb.append(this.LIZ);
        sb.append(", clipUUID=");
        sb.append(this.LIZIZ);
        sb.append(", clipOriginalData=");
        sb.append(this.LIZJ);
        sb.append(", targetFilePath=");
        sb.append(this.LIZLLL);
        sb.append(", copyResult=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C752090TVk(InterfaceC741680SwN pack, String clipUUID, InfiniClipOriginalData clipOriginalData) {
        Intrinsics.checkNotNullParameter(pack, "pack");
        Intrinsics.checkNotNullParameter(clipUUID, "clipUUID");
        Intrinsics.checkNotNullParameter(clipOriginalData, "clipOriginalData");
        this.LIZ = pack;
        this.LIZIZ = clipUUID;
        this.LIZJ = clipOriginalData;
        this.LIZLLL = null;
        this.LJ = false;
    }
}
