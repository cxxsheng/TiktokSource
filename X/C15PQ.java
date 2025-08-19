package X;

import androidx.fragment.app.Fragment;
import com.bytedance.android.shopping.anchorv3.commentv2.base.CommentApiCenter;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15PQ, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15PQ {
    public final CommentApiCenter LIZ;
    public final Fragment LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C15PQ) {
            return CheckNpe.checkEqual(((C15PQ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CommentContext:%s,%s", LIZ());
    }

    public C15PQ(CommentApiCenter apiCenter, Fragment fragment) {
        Intrinsics.checkNotNullParameter(apiCenter, "apiCenter");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ = apiCenter;
        this.LIZIZ = fragment;
    }
}
