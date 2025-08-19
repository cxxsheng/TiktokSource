package X;

import com.ss.android.ugc.aweme.emoji.emojichoose.model.Resources;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;

/* renamed from: X.0vLN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1742780vLN {
    public final int LIZ;
    public Resources LIZIZ;
    public List<? extends Emoji> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1742780vLN) {
            return CheckNpe.checkEqual(((C1742780vLN) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EmojiStoreSearchModel:%s", LIZ());
    }

    public C1742780vLN(int i) {
        this.LIZ = i;
    }
}
