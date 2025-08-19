package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DDX, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DDX {
    public final String LIZ;
    public final int LIZIZ;
    public final List<C339710DDi> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0DDX) {
            return CheckNpe.checkEqual(((C0DDX) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FeedbackBoardData:%s,%s,%s", LIZ());
    }

    public C0DDX(String title, int i, List<C339710DDi> feedbackListData) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(feedbackListData, "feedbackListData");
        this.LIZ = title;
        this.LIZIZ = i;
        this.LIZJ = feedbackListData;
    }
}
