package X;

import android.graphics.PointF;
import android.util.Property;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FWO, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FWO {
    public static final C1FWU LIZ = new Property<C1FWQ, float[]>() { // from class: X.1FWU
        @Override // android.util.Property
        public final /* bridge */ /* synthetic */ float[] get(C1FWQ c1fwq) {
            return null;
        }

        @Override // android.util.Property
        public final void set(C1FWQ c1fwq, float[] fArr) {
            C1FWQ c1fwq2 = c1fwq;
            float[] values = fArr;
            c1fwq2.getClass();
            Intrinsics.checkNotNullParameter(values, "values");
            System.arraycopy(values, 0, c1fwq2.LJ, 0, values.length);
            c1fwq2.LIZ();
        }
    };
    public static final C1FWS LIZIZ;

    /* JADX WARN: Type inference failed for: r0v0, types: [X.1FWU] */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.1FWS] */
    static {
        final Class<PointF> cls = PointF.class;
        LIZIZ = new Property<C1FWQ, PointF>(cls) { // from class: X.1FWS
            @Override // android.util.Property
            public final /* bridge */ /* synthetic */ PointF get(C1FWQ c1fwq) {
                return null;
            }

            @Override // android.util.Property
            public final void set(C1FWQ c1fwq, PointF pointF) {
                C1FWQ c1fwq2 = c1fwq;
                PointF translation = pointF;
                c1fwq2.getClass();
                Intrinsics.checkNotNullParameter(translation, "translation");
                c1fwq2.LJFF = translation.x;
                c1fwq2.LJI = translation.y;
                c1fwq2.LIZ();
            }
        };
    }
}
