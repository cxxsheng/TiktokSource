package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r27, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1577080r27 {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ChatChannelPlayIMEmojiAnimEvent:%s", this.LIZ);
    }

    public C1577080r27(String emojiName) {
        Intrinsics.checkNotNullParameter(emojiName, "emojiName");
        this.LIZ = emojiName;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1577080r27)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1577080r27) obj).LIZ}, new Object[]{this.LIZ});
    }
}
