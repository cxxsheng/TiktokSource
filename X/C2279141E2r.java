package X;

import com.bytedance.android.formatimpl.typer.BaseTypeWriter;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* renamed from: X.1E2r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2279141E2r extends BaseTypeWriter {
    public final boolean LJIL;
    public final long LJJ;

    @Override // com.bytedance.android.formatimpl.typer.BaseTypeWriter
    public final void LIZIZ(boolean z) {
    }

    @Override // com.bytedance.android.formatimpl.typer.BaseTypeWriter
    public final Object LIZJ() {
        boolean z;
        int i = this.LJIIJ + 1;
        int i2 = 0;
        while (i < this.LJIIJJI) {
            String strValueOf = String.valueOf(this.LJIIL.charAt(i));
            if (this.LJIILLIIL.contains(strValueOf) && this.LJIL) {
                z = true;
            } else {
                z = false;
            }
            this.LIZLLL = z;
            byte[] bytes = strValueOf.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            int length = bytes.length;
            i2 += length;
            if (length > 2 || i2 >= this.LJIILJJIL || this.LIZLLL) {
                break;
            }
            i++;
        }
        this.LJIIJ = i;
        return Boxing.boxLong(this.LJJ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2279141E2r(C2278741E1d config, C1E2I delayConfig) {
        super(config);
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(delayConfig, "delayConfig");
        this.LJIL = false;
        this.LJJ = delayConfig.LIZ();
        this.LIZJ = delayConfig.LIZIZ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2279141E2r(C2278741E1d config, C1719890ukS delayConfig) {
        super(config);
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(delayConfig, "delayConfig");
        this.LJIL = true;
        this.LJJ = delayConfig.LIZ();
        this.LJ = delayConfig.LIZLLL();
        this.LIZJ = delayConfig.LIZIZ();
    }
}
