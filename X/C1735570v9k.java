package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v9k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1735570v9k extends AbstractC1735650v9s {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AutoEmojiDataSource$UselessKeywordCache:%s", this.LIZ);
    }

    public C1735570v9k(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZ = source;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1735570v9k)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1735570v9k) obj).LIZ}, new Object[]{this.LIZ});
    }
}
