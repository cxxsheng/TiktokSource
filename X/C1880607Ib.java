package X;

import com.bytedance.android.live.base.model.Extra;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07Ib, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1880607Ib extends Extra {

    @SerializedName("duration")
    public final int a;

    @SerializedName("text_limit")
    public final int b;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.a), Integer.valueOf(this.b)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1880607Ib) {
            return CheckNpe.checkEqual(((C1880607Ib) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PromptsListExtra:%s,%s", LIZ());
    }

    public final int LIZIZ() {
        return this.b;
    }

    public final int getDuration() {
        return this.a;
    }

    public C1880607Ib(int i, int i2) {
        this.a = i;
        this.b = i2;
    }
}
