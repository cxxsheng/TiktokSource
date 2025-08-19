package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Gfw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C425730Gfw {
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public boolean LJI;

    public C425730Gfw() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C425730Gfw)) {
            return false;
        }
        C425730Gfw c425730Gfw = (C425730Gfw) obj;
        return Intrinsics.areEqual(this.LIZ, c425730Gfw.LIZ) && Intrinsics.areEqual(this.LIZIZ, c425730Gfw.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c425730Gfw.LIZJ) && this.LIZLLL == c425730Gfw.LIZLLL && this.LJ == c425730Gfw.LJ && this.LJFF == c425730Gfw.LJFF && this.LJI == c425730Gfw.LJI;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        return ((((((((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237)) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + (this.LJI ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReshootModel(stickerId=");
        sb.append(this.LIZ);
        sb.append(", templateId=");
        sb.append(this.LIZIZ);
        sb.append(", musicId=");
        sb.append(this.LIZJ);
        sb.append(", isAI=");
        sb.append(this.LIZLLL);
        sb.append(", isAITemplate=");
        sb.append(this.LJ);
        sb.append(", isStickerProcessing=");
        sb.append(this.LJFF);
        sb.append(", isTemplateProcessing=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C425730Gfw(int i) {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = false;
        this.LJ = false;
        this.LJFF = false;
        this.LJI = false;
    }
}
