package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Eu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20529715Eu {
    public final String LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20529715Eu) {
            return CheckNpe.checkEqual(((C20529715Eu) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("StoryDeleteParam:%s,%s", LIZ());
    }

    public C20529715Eu(String storyId, String userId) {
        Intrinsics.checkNotNullParameter(storyId, "storyId");
        Intrinsics.checkNotNullParameter(userId, "userId");
        this.LIZ = storyId;
        this.LIZIZ = userId;
    }
}
