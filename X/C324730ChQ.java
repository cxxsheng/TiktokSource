package X;

import com.bytedance.android.ecom.arch.slice.ISlice;
import com.bytedance.android.ecom.arch.slice.SlcContext;
import com.bytedance.android.ecom.arch.slice.slices.SlcBaseViewHolder;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.KClass;

/* renamed from: X.0ChQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C324730ChQ<Slice extends ISlice> {
    public final KClass<Slice> LIZ;
    public final Function1<SlcContext, SlcBaseViewHolder<Slice>> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C324730ChQ) {
            return CheckNpe.checkEqual(((C324730ChQ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SliceMapValue:%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C324730ChQ(KClass<Slice> kClass, Function1<? super SlcContext, ? extends SlcBaseViewHolder<Slice>> function1) {
        this.LIZ = kClass;
        this.LIZIZ = function1;
    }
}
