package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cCT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1006900cCT {
    public static final C1006900cCT LIZLLL = new C1006900cCT(0);
    public final UrlModel LIZ;
    public final int LIZIZ;
    public final int LIZJ;

    public C1006900cCT() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1006900cCT)) {
            return false;
        }
        C1006900cCT c1006900cCT = (C1006900cCT) obj;
        return Intrinsics.areEqual(this.LIZ, c1006900cCT.LIZ) && this.LIZIZ == c1006900cCT.LIZIZ && this.LIZJ == c1006900cCT.LIZJ;
    }

    public final int hashCode() {
        UrlModel urlModel = this.LIZ;
        return ((((urlModel == null ? 0 : urlModel.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CoverInfo(urlModel=");
        sb.append(this.LIZ);
        sb.append(", width=");
        sb.append(this.LIZIZ);
        sb.append(", height=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1006900cCT(int i) {
        this(-1, null, -1);
    }

    public C1006900cCT(int i, UrlModel urlModel, int i2) {
        this.LIZ = urlModel;
        this.LIZIZ = i;
        this.LIZJ = i2;
    }
}
