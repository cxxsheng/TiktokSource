package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uky, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1720210uky {

    @SerializedName("hidAcb")
    public boolean LIZ;

    @SerializedName("inputView")
    public boolean LIZIZ;

    @SerializedName("hidGreeting")
    public boolean LIZJ;

    @SerializedName("followBar")
    public boolean LIZLLL;

    @SerializedName("unfoldBar")
    public C1720190ukw LJ;

    @SerializedName("acceptView")
    public boolean LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1720210uky)) {
            return false;
        }
        C1720210uky c1720210uky = (C1720210uky) obj;
        return this.LIZ == c1720210uky.LIZ && this.LIZIZ == c1720210uky.LIZIZ && this.LIZJ == c1720210uky.LIZJ && this.LIZLLL == c1720210uky.LIZLLL && Intrinsics.areEqual(this.LJ, c1720210uky.LJ) && this.LJFF == c1720210uky.LJFF;
    }

    public final int hashCode() {
        int i = (((((((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        C1720190ukw c1720190ukw = this.LJ;
        return ((i + (c1720190ukw == null ? 0 : c1720190ukw.hashCode())) * 31) + (this.LJFF ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMStrangerOptimizeBusinessConfig(strangerHideAcb=");
        sb.append(this.LIZ);
        sb.append(", strangerHideChannel=");
        sb.append(this.LIZIZ);
        sb.append(", hideGreeting=");
        sb.append(this.LIZJ);
        sb.append(", followBar=");
        sb.append(this.LIZLLL);
        sb.append(", unfoldBar=");
        sb.append(this.LJ);
        sb.append(", acceptView=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZIZ() {
        return this.LIZJ;
    }

    public final boolean LIZJ() {
        return this.LIZIZ;
    }

    public final C1720190ukw LIZLLL() {
        return this.LJ;
    }

    public C1720210uky() {
        this(false, false, false, false, new C1720190ukw(false, "折叠会话", "当前会话已折叠在陌生人消息中", 7), false);
    }

    public C1720210uky(boolean z, boolean z2, boolean z3, boolean z4, C1720190ukw c1720190ukw, boolean z5) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
        this.LJ = c1720190ukw;
        this.LJFF = z5;
    }
}
