package X;

import com.bytedance.android.ecom.arch.slice.render.SlcCreateViewInfo;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EwP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2301701EwP extends AbstractC2301711EwQ {
    public final SlcCreateViewInfo LJIIIIZZ;
    public final Map<String, Object> LJIIIZ;
    public final int LJIIJ;
    public final int LJIIJJI;
    public final long LJIIL;

    public final Object[] LIZJ() {
        return new Object[]{this.LJIIIIZZ, this.LJIIIZ, Integer.valueOf(this.LJIIJ), Integer.valueOf(this.LJIIJJI), Long.valueOf(this.LJIIL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2301701EwP) {
            return CheckNpe.checkEqual(((C2301701EwP) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ChatReceiveSliceData:%s,%s,%s,%s,%s", LIZJ());
    }

    @Override // X.AbstractC2325061Fsz
    public final long LIZ() {
        return this.LJIIL;
    }

    @Override // X.AbstractC2301711EwQ
    public final int LIZIZ() {
        return this.LJIIJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2301701EwP(SlcCreateViewInfo model, Map<String, ? extends Object> data, int i, int i2, long j) {
        super(j);
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(data, "data");
        this.LJIIIIZZ = model;
        this.LJIIIZ = data;
        this.LJIIJ = i;
        this.LJIIJJI = i2;
        this.LJIIL = j;
    }
}
