package X;

import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EwR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2301721EwR extends AbstractC2301711EwQ {
    public final AnnieXLynxModel LJIIIIZZ;
    public final int LJIIIZ;
    public final int LJIIJ;
    public final long LJIIJJI;

    public final Object[] LIZJ() {
        return new Object[]{this.LJIIIIZZ, Integer.valueOf(this.LJIIIZ), Integer.valueOf(this.LJIIJ), Long.valueOf(this.LJIIJJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2301721EwR) {
            return CheckNpe.checkEqual(((C2301721EwR) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ChatReceiveCardData:%s,%s,%s,%s", LIZJ());
    }

    @Override // X.AbstractC2325061Fsz
    public final long LIZ() {
        return this.LJIIJJI;
    }

    @Override // X.AbstractC2301711EwQ
    public final int LIZIZ() {
        return this.LJIIIZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2301721EwR(AnnieXLynxModel model, int i, int i2, long j) {
        super(j);
        Intrinsics.checkNotNullParameter(model, "model");
        this.LJIIIIZZ = model;
        this.LJIIIZ = i;
        this.LJIIJ = i2;
        this.LJIIJJI = j;
    }
}
