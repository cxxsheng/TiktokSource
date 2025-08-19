package X;

import com.bytedance.kmp.live.bean.base.ImageModel;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Evg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C384530Evg {
    public final ImageModel LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;

    public C384530Evg() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C384530Evg)) {
            return false;
        }
        C384530Evg c384530Evg = (C384530Evg) obj;
        return Intrinsics.areEqual(this.LIZ, c384530Evg.LIZ) && Intrinsics.areEqual(this.LIZIZ, c384530Evg.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c384530Evg.LIZJ) && this.LIZLLL == c384530Evg.LIZLLL;
    }

    public final int hashCode() {
        ImageModel imageModel = this.LIZ;
        int iHashCode = (imageModel == null ? 0 : imageModel.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + (this.LIZLLL ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HistoryUIStates(icon=");
        sb.append(this.LIZ);
        sb.append(", title=");
        sb.append(this.LIZIZ);
        sb.append(", schema=");
        sb.append(this.LIZJ);
        sb.append(", visible=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C384530Evg(int i) {
        this(null, null, null, false);
    }

    public C384530Evg(ImageModel imageModel, String str, String str2, boolean z) {
        this.LIZ = imageModel;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = z;
    }
}
