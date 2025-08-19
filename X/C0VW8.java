package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VW8, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VW8 {

    @SerializedName("frequency_control")
    public C0VW2 LIZ;

    @SerializedName("fail_remit_strategy")
    public C0VW9 LIZIZ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public C0VW7 LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0VW8)) {
            return false;
        }
        C0VW8 c0vw8 = (C0VW8) obj;
        return Intrinsics.areEqual(this.LIZ, c0vw8.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0vw8.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0vw8.LIZJ);
    }

    public final int hashCode() {
        C0VW2 c0vw2 = this.LIZ;
        int iHashCode = (c0vw2 == null ? 0 : c0vw2.hashCode()) * 31;
        C0VW9 c0vw9 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c0vw9 == null ? 0 : c0vw9.hashCode())) * 31;
        C0VW7 c0vw7 = this.LIZJ;
        return iHashCode2 + (c0vw7 != null ? c0vw7.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LoginGuideStrategyModel(frequencyControl=");
        sb.append(this.LIZ);
        sb.append(", failRemitStrategy=");
        sb.append(this.LIZIZ);
        sb.append(", extraInfo=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C0VW7 LIZ() {
        return this.LIZJ;
    }

    public final C0VW9 LIZIZ() {
        return this.LIZIZ;
    }

    public final C0VW2 LIZJ() {
        return this.LIZ;
    }

    public C0VW8() {
        this(null, null, null);
    }

    public final boolean LIZLLL() {
        if (this.LIZ != null) {
            return true;
        }
        return false;
    }

    public C0VW8(C0VW2 c0vw2, C0VW9 c0vw9, C0VW7 c0vw7) {
        this.LIZ = c0vw2;
        this.LIZIZ = c0vw9;
        this.LIZJ = c0vw7;
    }
}
