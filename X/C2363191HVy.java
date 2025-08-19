package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HVy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2363191HVy {
    public String LIZ;
    public String LIZIZ;
    public int LIZJ;
    public int LIZLLL;

    public C2363191HVy() {
        this(null, null, 0, 15);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2363191HVy)) {
            return false;
        }
        C2363191HVy c2363191HVy = (C2363191HVy) obj;
        return Intrinsics.areEqual(this.LIZ, c2363191HVy.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2363191HVy.LIZIZ) && this.LIZJ == c2363191HVy.LIZJ && this.LIZLLL == c2363191HVy.LIZLLL;
    }

    public final int hashCode() {
        return (((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ) * 31) + this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("\n                ContainerItem(\n                    mimeType='");
        sb.append(this.LIZ);
        sb.append("', \n                    semantic='");
        sb.append(this.LIZIZ);
        sb.append("', \n                    length=");
        sb.append(this.LIZJ);
        sb.append(", \n                    padding=");
        sb.append(this.LIZLLL);
        sb.append("\n                )");
        return StringBuilderCache.release(sb);
    }

    public C2363191HVy(String mimeType, String semantic, int i, int i2) {
        mimeType = (i2 & 1) != 0 ? "" : mimeType;
        semantic = (i2 & 2) != 0 ? "" : semantic;
        i = (i2 & 4) != 0 ? -1 : i;
        int i3 = (i2 & 8) == 0 ? 0 : -1;
        Intrinsics.checkNotNullParameter(mimeType, "mimeType");
        Intrinsics.checkNotNullParameter(semantic, "semantic");
        this.LIZ = mimeType;
        this.LIZIZ = semantic;
        this.LIZJ = i;
        this.LIZLLL = i3;
    }
}
