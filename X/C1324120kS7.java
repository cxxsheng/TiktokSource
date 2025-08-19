package X;

import com.ss.android.ugc.aweme.o.c2feed.core.diff.C2FeedPayloads;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kS7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1324120kS7 implements C2Model {
    public final C20140813kZ a;

    public final int hashCode() {
        return Objects.hash(this.a);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LAC2CardParam:%s", this.a);
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model
    public final C2FeedPayloads changePayload(C2Model c2Model) {
        return C2Model.DefaultImpls.changePayload(this, c2Model);
    }

    public C1324120kS7(C20140813kZ item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.a = item;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1324120kS7)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1324120kS7) obj).a}, new Object[]{this.a});
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model
    public final boolean areContentsTheSame(C2Model c2Model, C2Model c2Model2) {
        return C2Model.DefaultImpls.areContentsTheSame(this, c2Model, c2Model2);
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model
    public final boolean areItemsTheSame(C2Model c2Model, C2Model c2Model2) {
        C1324120kS7 c1324120kS7;
        C1324120kS7 c1324120kS72;
        C20140813kZ c20140813kZ;
        C20140813kZ c20140813kZ2 = null;
        if (c2Model instanceof C1324120kS7) {
            c1324120kS7 = (C1324120kS7) c2Model;
        } else {
            c1324120kS7 = null;
        }
        if (c2Model2 instanceof C1324120kS7) {
            c1324120kS72 = (C1324120kS7) c2Model2;
        } else {
            c1324120kS72 = null;
        }
        if (c1324120kS7 != null) {
            c20140813kZ = c1324120kS7.a;
        } else {
            c20140813kZ = null;
        }
        if (c1324120kS72 != null) {
            c20140813kZ2 = c1324120kS72.a;
        }
        if (!Intrinsics.areEqual(c20140813kZ, c20140813kZ2) && !Intrinsics.areEqual(c2Model, c2Model2)) {
            return false;
        }
        return true;
    }
}
