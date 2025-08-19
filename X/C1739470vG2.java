package X;

import com.ss.android.ugc.aweme.emoji.similaremoji.EmojiDetailParams;
import com.ss.android.ugc.aweme.emoji.similaremoji.SimilarEmojiStruct;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;

/* renamed from: X.0vG2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1739470vG2 {
    public final int LIZ;
    public EmojiDetailParams LIZIZ;
    public List<SimilarEmojiStruct> LIZJ;
    public String LIZLLL = "";

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1739470vG2) {
            return CheckNpe.checkEqual(((C1739470vG2) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SimilarEmojiModel:%s", LIZ());
    }

    public C1739470vG2(int i) {
        this.LIZ = i;
    }
}
