package X;

import android.graphics.PointF;
import android.util.Property;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FWN, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FWN {
    public static final C1FWT LIZ = new Property<C1FWP, float[]>() { // from class: X.1FWT
        @Override // android.util.Property
        public final /* bridge */ /* synthetic */ float[] get(C1FWP c1fwp) {
            return null;
        }

        @Override // android.util.Property
        public final void set(C1FWP c1fwp, float[] fArr) {
            C1FWP c1fwp2 = c1fwp;
            float[] values = fArr;
            c1fwp2.getClass();
            Intrinsics.checkNotNullParameter(values, "values");
            System.arraycopy(values, 0, c1fwp2.LJ, 0, values.length);
            c1fwp2.LIZ();
        }
    };
    public static final C1FWR LIZIZ;

    /* JADX WARN: Type inference failed for: r0v0, types: [X.1FWT] */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.1FWR] */
    static {
        final Class<PointF> cls = PointF.class;
        LIZIZ = new Property<C1FWP, PointF>(cls) { // from class: X.1FWR
            @Override // android.util.Property
            public final /* bridge */ /* synthetic */ PointF get(C1FWP c1fwp) {
                return null;
            }

            @Override // android.util.Property
            public final void set(C1FWP c1fwp, PointF pointF) {
                C1FWP c1fwp2 = c1fwp;
                PointF translation = pointF;
                c1fwp2.getClass();
                Intrinsics.checkNotNullParameter(translation, "translation");
                c1fwp2.LJFF = translation.x;
                c1fwp2.LJI = translation.y;
                c1fwp2.LIZ();
            }
        };
    }
}
