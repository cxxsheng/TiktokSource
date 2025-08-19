package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RUl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C700880RUl {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public Float LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C700880RUl)) {
            return false;
        }
        C700880RUl c700880RUl = (C700880RUl) obj;
        return Intrinsics.areEqual(this.LIZ, c700880RUl.LIZ) && Intrinsics.areEqual(this.LIZIZ, c700880RUl.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c700880RUl.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c700880RUl.LIZLLL) && Intrinsics.areEqual(this.LJ, c700880RUl.LJ) && Intrinsics.areEqual((Object) this.LJFF, (Object) c700880RUl.LJFF);
    }

    public final int hashCode() {
        int iHashCode = ((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31;
        Float f = this.LJFF;
        return iHashCode + (f == null ? 0 : f.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CKBeautyComposerNodeInfo(unZipPath=");
        sb.append(this.LIZ);
        sb.append(", extra=");
        sb.append(this.LIZIZ);
        sb.append(", effectId=");
        sb.append(this.LIZJ);
        sb.append(", resourceId=");
        sb.append(this.LIZLLL);
        sb.append(", tag=");
        sb.append(this.LJ);
        sb.append(", featureValue=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C700880RUl(String str, String str2, String str3, String str4) {
        this(str, str2, str3, str4, "", null);
    }

    public C700880RUl(String unZipPath, String extra, String effectId, String resourceId, String tag, Float f) {
        Intrinsics.checkNotNullParameter(unZipPath, "unZipPath");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(resourceId, "resourceId");
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.LIZ = unZipPath;
        this.LIZIZ = extra;
        this.LIZJ = effectId;
        this.LIZLLL = resourceId;
        this.LJ = tag;
        this.LJFF = f;
    }
}
