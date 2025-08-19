package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.ConfigMode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14Hc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20280914Hc implements InterfaceC807002yn {

    @SerializedName("normal_mode")
    public final C14HX LIZ;

    @SerializedName("teen_mode")
    public final C14HX LIZIZ;

    @SerializedName("basic_mode")
    public final C14HX LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20280914Hc)) {
            return false;
        }
        C20280914Hc c20280914Hc = (C20280914Hc) obj;
        return Intrinsics.areEqual(this.LIZ, c20280914Hc.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20280914Hc.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c20280914Hc.LIZJ);
    }

    public final int hashCode() {
        C14HX c14hx = this.LIZ;
        int iHashCode = (c14hx == null ? 0 : c14hx.hashCode()) * 31;
        C14HX c14hx2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c14hx2 == null ? 0 : c14hx2.hashCode())) * 31;
        C14HX c14hx3 = this.LIZJ;
        return iHashCode2 + (c14hx3 != null ? c14hx3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TabBarSkinConfig(normalModeConfig=");
        sb.append(this.LIZ);
        sb.append(", teenModeConfig=");
        sb.append(this.LIZIZ);
        sb.append(", basicModeConfig=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20280914Hc() {
        this(null, null, null);
    }

    public final C14HX LIZ(ConfigMode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        int i = C20281514Hi.LIZ[mode.ordinal()];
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

    public C20280914Hc(C14HX c14hx, C14HX c14hx2, C14HX c14hx3) {
        this.LIZ = c14hx;
        this.LIZIZ = c14hx2;
        this.LIZJ = c14hx3;
    }
}
