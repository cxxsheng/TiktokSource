package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aJl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C934540aJl {
    public final Long LIZ;
    public final Long LIZIZ;
    public final UrlModel LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C934540aJl)) {
            return false;
        }
        C934540aJl c934540aJl = (C934540aJl) obj;
        return Intrinsics.areEqual(this.LIZ, c934540aJl.LIZ) && Intrinsics.areEqual(this.LIZIZ, c934540aJl.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c934540aJl.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c934540aJl.LIZLLL) && Intrinsics.areEqual(this.LJ, c934540aJl.LJ) && Intrinsics.areEqual(this.LJFF, c934540aJl.LJFF);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        UrlModel urlModel = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        String str = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJFF;
        return iHashCode5 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LogModel(creativeId=");
        sb.append(this.LIZ);
        sb.append(", groupId=");
        sb.append(this.LIZIZ);
        sb.append(", trackUrlList=");
        sb.append(this.LIZJ);
        sb.append(", jsActlogUrl=");
        sb.append(this.LIZLLL);
        sb.append(", logExtra=");
        sb.append(this.LJ);
        sb.append(", backgroundType=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C934540aJl(Long l, Long l2, UrlModel urlModel, String str, String str2, String str3) {
        this.LIZ = l;
        this.LIZIZ = l2;
        this.LIZJ = urlModel;
        this.LIZLLL = str;
        this.LJ = str2;
        this.LJFF = str3;
    }
}
