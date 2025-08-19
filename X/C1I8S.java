package X;

import com.ss.android.ugc.aweme.videoquality.model.BaseVideoQualityParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1I8S, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1I8S {
    public final Object LIZ = new Object();
    public final String LIZIZ = "SourceStage:RecordScene:VideoBitrate";

    public final Float LIZ() {
        final String str = this.LIZIZ;
        C1I8W c1i8w = (C1I8W) new C1I2A(new C1I2B<C1I8W>(str) { // from class: X.1I8T
            public final String LIZ;
            public final String LIZIZ;

            @Override // X.C1I2B
            public final String getName() {
                return this.LIZIZ;
            }

            @Override // X.C1I2B
            public final BaseVideoQualityParams execute() {
                C1I8W c1i8w2 = new C1I8W(this.LIZ, this.LIZIZ);
                c1i8w2.LIZJ.setValue(c1i8w2, C1I8W.LIZLLL[0], Float.valueOf(C704590Rde.LJIIIIZZ()));
                return c1i8w2;
            }

            {
                Intrinsics.checkNotNullParameter(str, "processorName");
                this.LIZ = str;
                this.LIZIZ = "Default";
            }
        }).LIZ();
        return Float.valueOf(c1i8w.LIZJ.getValue(c1i8w, C1I8W.LIZLLL[0]).floatValue());
    }
}
