package X;

import com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* renamed from: X.15Pq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20557915Pq implements C15PC {
    public final C15Q7 LIZ;
    public final Function2<StatTagItem, Integer, Unit> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20557915Pq) {
            return CheckNpe.checkEqual(((C20557915Pq) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CommentStatState:%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C20557915Pq(C15Q7 c15q7, Function2<? super StatTagItem, ? super Integer, Unit> function2) {
        this.LIZ = c15q7;
        this.LIZIZ = function2;
    }
}
