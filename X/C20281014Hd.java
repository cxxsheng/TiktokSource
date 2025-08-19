package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.ConfigMode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14Hd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20281014Hd implements InterfaceC807002yn {

    @SerializedName("normal_mode")
    public final C20281114He LIZ;

    @SerializedName("teen_mode")
    public final C20281114He LIZIZ;

    @SerializedName("basic_mode")
    public final C20281114He LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20281014Hd)) {
            return false;
        }
        C20281014Hd c20281014Hd = (C20281014Hd) obj;
        return Intrinsics.areEqual(this.LIZ, c20281014Hd.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20281014Hd.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c20281014Hd.LIZJ);
    }

    public final int hashCode() {
        C20281114He c20281114He = this.LIZ;
        int iHashCode = (c20281114He == null ? 0 : c20281114He.hashCode()) * 31;
        C20281114He c20281114He2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c20281114He2 == null ? 0 : c20281114He2.hashCode())) * 31;
        C20281114He c20281114He3 = this.LIZJ;
        return iHashCode2 + (c20281114He3 != null ? c20281114He3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GrayConfig(normalModeConfig=");
        sb.append(this.LIZ);
        sb.append(", teenModeConfig=");
        sb.append(this.LIZIZ);
        sb.append(", basicModeConfig=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20281014Hd() {
        this(null, null, null);
    }

    public final C20281114He LIZ(ConfigMode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        int i = C20281414Hh.LIZ[mode.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return this.LIZJ;
                }
                throw new NoWhenBranchMatchedException();
            }
            return this.LIZIZ;
        }
        return this.LIZ;
    }

    public C20281014Hd(C20281114He c20281114He, C20281114He c20281114He2, C20281114He c20281114He3) {
        this.LIZ = c20281114He;
        this.LIZIZ = c20281114He2;
        this.LIZJ = c20281114He3;
    }
}
