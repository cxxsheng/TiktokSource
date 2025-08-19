package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JkY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C505030JkY {

    @SerializedName("im_consecutive_chat_disable_app_versions")
    public final Set<String> LIZ;

    @SerializedName("im_consecutive_chat_reset_over_time_s")
    public final long LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C505030JkY) {
            return CheckNpe.checkEqual(((C505030JkY) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IMConsecutiveChatResetConfig$ResetConfig:%s,%s", LIZIZ());
    }

    public final Set<String> LIZ() {
        return this.LIZ;
    }

    public final long LIZJ() {
        return this.LIZIZ;
    }

    public C505030JkY() {
        this(SetsKt__SetsKt.emptySet(), 172800L);
    }

    public C505030JkY(Set<String> disableVersions, long j) {
        Intrinsics.checkNotNullParameter(disableVersions, "disableVersions");
        this.LIZ = disableVersions;
        this.LIZIZ = j;
    }
}
