package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Upj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C788520Upj {

    @SerializedName("newest_msg_timestamp_s")
    public final long LIZ;

    @SerializedName("chat_description")
    public final Set<Long> LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Long.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C788520Upj) {
            return CheckNpe.checkEqual(((C788520Upj) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DayChatInfo:%s,%s", LIZJ());
    }

    public final Set<Long> LIZ() {
        return this.LIZIZ;
    }

    public final long LIZIZ() {
        return this.LIZ;
    }

    public C788520Upj() {
        this(0L, SetsKt__SetsKt.emptySet());
    }

    public C788520Upj(long j, Set<Long> chatDescription) {
        Intrinsics.checkNotNullParameter(chatDescription, "chatDescription");
        this.LIZ = j;
        this.LIZIZ = chatDescription;
    }
}
