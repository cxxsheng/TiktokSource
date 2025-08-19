package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lHK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1355870lHK {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ClickSearchKeywordEvent:%s", this.LIZ);
    }

    public C1355870lHK(String keyword) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        this.LIZ = keyword;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1355870lHK)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1355870lHK) obj).LIZ}, new Object[]{this.LIZ});
    }
}
