package X;

import com.ss.android.ugc.aweme.videoquality.model.BaseVideoQualityParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IAA, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IAA {
    public final String LIZ;

    public C1IAA() {
        new Object();
        this.LIZ = "SourceStage:RecordScene:VideoEncode";
    }

    public final Boolean LIZ() {
        final String str = this.LIZ;
        C1IA8 c1ia8 = (C1IA8) new C1I2A(new C1I2B<C1IA8>(str) { // from class: X.1IA9
            public final String LIZ;
            public final String LIZIZ;

            @Override // X.C1I2B
            public final String getName() {
                return this.LIZIZ;
            }

            @Override // X.C1I2B
            public final BaseVideoQualityParams execute() {
                C1IA8 c1ia82 = new C1IA8(this.LIZ, this.LIZIZ);
                c1ia82.LIZJ.setValue(c1ia82, C1IA8.LIZLLL[0], Boolean.valueOf(C704590Rde.LIZIZ()));
                return c1ia82;
            }

            {
                Intrinsics.checkNotNullParameter(str, "processorName");
                this.LIZ = str;
                this.LIZIZ = "Default";
            }
        }).LIZ();
        return Boolean.valueOf(c1ia8.LIZJ.getValue(c1ia8, C1IA8.LIZLLL[0]).booleanValue());
    }
}
