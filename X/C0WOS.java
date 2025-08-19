package X;

import android.text.SpannableStringBuilder;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WOS, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WOS {
    public final String LIZ;
    public final SpannableStringBuilder LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0WOS) {
            return CheckNpe.checkEqual(((C0WOS) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PoiDislikeSecondInfo:%s,%s", LIZ());
    }

    public C0WOS(SpannableStringBuilder info, String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(info, "info");
        this.LIZ = title;
        this.LIZIZ = info;
    }
}
