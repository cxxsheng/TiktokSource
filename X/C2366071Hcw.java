package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Hcw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2366071Hcw {
    public static final /* synthetic */ int LJFF = 0;
    public final boolean LIZ = false;
    public final int LIZIZ = 0;
    public final boolean LIZJ = true;
    public final int LIZLLL = 1;
    public final int LJ = 1;

    static {
        new C2366071Hcw();
    }

    public final int hashCode() {
        int i;
        int i2 = 1231;
        if (this.LIZ) {
            i = 1231;
        } else {
            i = 1237;
        }
        int i3 = ((i * 31) + this.LIZIZ) * 31;
        if (!this.LIZJ) {
            i2 = 1237;
        }
        return (((((i3 + i2) * 31) + this.LIZLLL) * 31) + this.LJ) * 31;
    }

    public final String toString() {
        boolean z;
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImeOptions(singleLine=");
        sb.append(this.LIZ);
        sb.append(", capitalization=");
        int i = this.LIZIZ;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        String str2 = "Invalid";
        if (z) {
            str = "None";
        } else if (i == 1) {
            str = "Characters";
        } else if (i == 2) {
            str = "Words";
        } else if (i != 3) {
            str = "Invalid";
        } else {
            str = "Sentences";
        }
        sb.append((Object) str);
        sb.append(", autoCorrect=");
        sb.append(this.LIZJ);
        sb.append(", keyboardType=");
        int i2 = this.LIZLLL;
        if (i2 == 1) {
            str2 = "Text";
        } else if (i2 == 2) {
            str2 = "Ascii";
        } else if (i2 == 3) {
            str2 = "Number";
        } else if (i2 == 4) {
            str2 = "Phone";
        } else if (i2 == 5) {
            str2 = "Uri";
        } else if (i2 == 6) {
            str2 = "Email";
        } else if (i2 == 7) {
            str2 = "Password";
        } else if (i2 == 8) {
            str2 = "NumberPassword";
        } else if (i2 == 9) {
            str2 = "Decimal";
        }
        sb.append((Object) str2);
        sb.append(", imeAction=");
        sb.append((Object) C2366101Hcz.LIZ(this.LJ));
        sb.append(", platformImeOptions=");
        sb.append((Object) null);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2366071Hcw)) {
            return false;
        }
        C2366071Hcw c2366071Hcw = (C2366071Hcw) obj;
        if (this.LIZ != c2366071Hcw.LIZ || this.LIZIZ != c2366071Hcw.LIZIZ || this.LIZJ != c2366071Hcw.LIZJ || this.LIZLLL != c2366071Hcw.LIZLLL || this.LJ != c2366071Hcw.LJ) {
            return false;
        }
        c2366071Hcw.getClass();
        if (Intrinsics.areEqual((Object) null, (Object) null)) {
            return true;
        }
        return false;
    }
}
