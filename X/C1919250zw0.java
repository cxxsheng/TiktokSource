package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zw0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1919250zw0 {

    @SerializedName("reminder")
    public final C805302yW LIZ;

    @SerializedName("receiver")
    public final C1919260zw1 LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1919250zw0) {
            return CheckNpe.checkEqual(((C1919250zw0) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SettingData:%s,%s", LIZ());
    }

    public final C1919260zw1 LIZIZ() {
        return this.LIZIZ;
    }

    public C1919250zw0() {
        this(new C805302yW(1, 3, 6.0f, 3, 10), new C1919260zw1(12.0f, 3, 3.0f));
    }

    public C1919250zw0(C805302yW reminder, C1919260zw1 receiver) {
        Intrinsics.checkNotNullParameter(reminder, "reminder");
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        this.LIZ = reminder;
        this.LIZIZ = receiver;
    }
}
