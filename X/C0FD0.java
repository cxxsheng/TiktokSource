package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0FD0, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FD0 {
    public static final C0FD0 LIZJ = new C0FD0(C390580FCz.LIZIZ, 17);
    public final float LIZ;
    public final int LIZIZ;

    public final int hashCode() {
        float f = this.LIZ;
        float f2 = C390580FCz.LIZ;
        return (Float.floatToIntBits(f) * 31) + this.LIZIZ;
    }

    public final String toString() {
        boolean z;
        String strRelease;
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LineHeightStyle(alignment=");
        float f = this.LIZ;
        float f2 = C390580FCz.LIZ;
        if (f == 0.0f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            strRelease = "LineHeightStyle.Alignment.Top";
        } else if (f == C390580FCz.LIZ) {
            strRelease = "LineHeightStyle.Alignment.Center";
        } else if (f == C390580FCz.LIZIZ) {
            strRelease = "LineHeightStyle.Alignment.Proportional";
        } else if (f == C390580FCz.LIZJ) {
            strRelease = "LineHeightStyle.Alignment.Bottom";
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("LineHeightStyle.Alignment(topPercentage = ");
            sb2.append(f);
            sb2.append(')');
            strRelease = StringBuilderCache.release(sb2);
        }
        sb.append((Object) strRelease);
        sb.append(", trim=");
        int i = this.LIZIZ;
        if (i == 1) {
            str = "LineHeightStyle.Trim.FirstLineTop";
        } else if (i == 16) {
            str = "LineHeightStyle.Trim.LastLineBottom";
        } else if (i == 17) {
            str = "LineHeightStyle.Trim.Both";
        } else if (i == 0) {
            str = "LineHeightStyle.Trim.None";
        } else {
            str = "Invalid";
        }
        sb.append((Object) str);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0FD0)) {
            return false;
        }
        float f = this.LIZ;
        C0FD0 c0fd0 = (C0FD0) obj;
        float f2 = c0fd0.LIZ;
        float f3 = C390580FCz.LIZ;
        if (Float.compare(f, f2) == 0 && this.LIZIZ == c0fd0.LIZIZ) {
            return true;
        }
        return false;
    }

    public C0FD0(float f, int i) {
        this.LIZ = f;
        this.LIZIZ = i;
    }
}
