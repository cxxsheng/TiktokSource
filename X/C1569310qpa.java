package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qpa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1569310qpa {
    public final UrlModel LIZ;
    public final int LIZIZ;
    public final String LIZJ = "/transition/image/";
    public final boolean LIZLLL = true;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1569310qpa)) {
            return false;
        }
        C1569310qpa c1569310qpa = (C1569310qpa) obj;
        return Intrinsics.areEqual(this.LIZ, c1569310qpa.LIZ) && this.LIZIZ == c1569310qpa.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1569310qpa.LIZJ) && this.LIZLLL == c1569310qpa.LIZLLL;
    }

    public final int hashCode() {
        UrlModel urlModel = this.LIZ;
        return ((((((urlModel == null ? 0 : urlModel.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ.hashCode()) * 31) + (this.LIZLLL ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TurnAroundEggInfo(eggResourceUrl=");
        sb.append(this.LIZ);
        sb.append(", startFrame=");
        sb.append(this.LIZIZ);
        sb.append(", imagePath=");
        sb.append(this.LIZJ);
        sb.append(", isCommon=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1569310qpa(int i, UrlModel urlModel) {
        this.LIZ = urlModel;
        this.LIZIZ = i;
    }
}
