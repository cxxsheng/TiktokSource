package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FXr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C395960FXr {

    @SerializedName("key")
    public final String LIZ;

    @SerializedName("operate")
    public final String LIZIZ;

    @SerializedName("value")
    public final String LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C395960FXr) {
            return CheckNpe.checkEqual(((C395960FXr) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ConsecutiveChatFakeChatConfig$ExtMatcher:%s,%s,%s", LIZIZ());
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public C395960FXr() {
        this("", "", "");
    }

    public C395960FXr(String key, String operator, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(operator, "operator");
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZ = key;
        this.LIZIZ = operator;
        this.LIZJ = value;
    }
}
