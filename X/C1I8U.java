package X;

import com.ss.android.ugc.aweme.videoquality.model.BaseVideoQualityParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1I8U, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1I8U {
    public final Object LIZ = new Object();
    public final String LIZIZ = "SourceStage:RecordScene:SoftQuality";

    public final Integer LIZ() {
        final String str = this.LIZIZ;
        C1I8X c1i8x = (C1I8X) new C1I2A(new C1I2B<C1I8X>(str) { // from class: X.1I8V
            public final String LIZ;
            public final String LIZIZ;

            @Override // X.C1I2B
            public final String getName() {
                return this.LIZIZ;
            }

            @Override // X.C1I2B
            public final BaseVideoQualityParams execute() {
                C1I8X c1i8x2 = new C1I8X(this.LIZ, this.LIZIZ);
                c1i8x2.LIZJ.setValue(c1i8x2, C1I8X.LIZLLL[0], Integer.valueOf(C704590Rde.LJIIIZ()));
                return c1i8x2;
            }

            {
                Intrinsics.checkNotNullParameter(str, "processorName");
                this.LIZ = str;
                this.LIZIZ = "Default";
            }
        }).LIZ();
        return Integer.valueOf(c1i8x.LIZJ.getValue(c1i8x, C1I8X.LIZLLL[0]).intValue());
    }
}
