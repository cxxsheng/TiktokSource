package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uQS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1707490uQS {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1707490uQS) {
            return CheckNpe.checkEqual(((C1707490uQS) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AiGuidanceData:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1707490uQS(String words, String sugId, String emojiText, String sugType, String itemId, String taskId, String bizId) {
        Intrinsics.checkNotNullParameter(words, "words");
        Intrinsics.checkNotNullParameter(sugId, "sugId");
        Intrinsics.checkNotNullParameter(emojiText, "emojiText");
        Intrinsics.checkNotNullParameter(sugType, "sugType");
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        this.LIZ = words;
        this.LIZIZ = sugId;
        this.LIZJ = emojiText;
        this.LIZLLL = sugType;
        this.LJ = itemId;
        this.LJFF = taskId;
        this.LJI = bizId;
    }
}
