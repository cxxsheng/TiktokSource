package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.sticker.template.TaskStatus;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0U9G, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0U9G {
    public final String LIZ;
    public final String LIZIZ;
    public boolean LIZJ;
    public final Effect LIZLLL;
    public float LJ;
    public int LJFF;
    public boolean LJI;
    public TaskStatus LJII;
    public String LJIIIIZZ;
    public final String LJIIIZ;

    public C0U9G() {
        this(null, null, false, null, 0.0f, 0, null, null, 1023);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0U9G)) {
            return false;
        }
        C0U9G c0u9g = (C0U9G) obj;
        return Intrinsics.areEqual(this.LIZ, c0u9g.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0u9g.LIZIZ) && this.LIZJ == c0u9g.LIZJ && Intrinsics.areEqual(this.LIZLLL, c0u9g.LIZLLL) && Float.compare(this.LJ, c0u9g.LJ) == 0 && this.LJFF == c0u9g.LJFF && this.LJI == c0u9g.LJI && Intrinsics.areEqual(this.LJII, c0u9g.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c0u9g.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c0u9g.LJIIIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        Effect effect = this.LIZLLL;
        int iHashCode3 = (((((((iHashCode2 + (effect == null ? 0 : effect.hashCode())) * 31) + Float.floatToIntBits(this.LJ)) * 31) + this.LJFF) * 31) + (this.LJI ? 1231 : 1237)) * 31;
        TaskStatus taskStatus = this.LJII;
        int iHashCode4 = (iHashCode3 + (taskStatus == null ? 0 : taskStatus.hashCode())) * 31;
        String str3 = this.LJIIIIZZ;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJIIIZ;
        return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Template(tab=");
        sb.append(this.LIZ);
        sb.append(", tabName=");
        sb.append(this.LIZIZ);
        sb.append(", select=");
        sb.append(this.LIZJ);
        sb.append(", effect=");
        sb.append(this.LIZLLL);
        sb.append(", progress=");
        sb.append(this.LJ);
        sb.append(", index=");
        sb.append(this.LJFF);
        sb.append(", show=");
        sb.append(this.LJI);
        sb.append(", taskStatus=");
        sb.append(this.LJII);
        sb.append(", source=");
        sb.append(this.LJIIIIZZ);
        sb.append(", placeholderText=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        Effect effect = this.LIZLLL;
        if (effect != null && C0U83.LIZJ(effect)) {
            return true;
        }
        Effect effect2 = this.LIZLLL;
        if (effect2 != null && C0U83.LIZLLL(effect2)) {
            return true;
        }
        return false;
    }

    public C0U9G(String str, String str2, boolean z, Effect effect, float f, int i, String str3, String str4, int i2) {
        str = (i2 & 1) != 0 ? null : str;
        str2 = (i2 & 2) != 0 ? null : str2;
        z = (i2 & 4) != 0 ? false : z;
        effect = (i2 & 8) != 0 ? null : effect;
        f = (i2 & 16) != 0 ? 0.0f : f;
        i = (i2 & 32) != 0 ? -1 : i;
        str3 = (i2 & 256) != 0 ? null : str3;
        str4 = (i2 & 512) != 0 ? null : str4;
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = z;
        this.LIZLLL = effect;
        this.LJ = f;
        this.LJFF = i;
        this.LJI = false;
        this.LJII = null;
        this.LJIIIIZZ = str3;
        this.LJIIIZ = str4;
    }
}
