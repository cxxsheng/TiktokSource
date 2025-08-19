package X;

import com.bytedance.creativex.camerakit.camera.session.builder.IStrategicalContextBuilder;
import java.lang.Enum;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rdk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C704650Rdk<KEY extends Enum<KEY>> {
    public final Function1<IStrategicalContextBuilder<KEY>, Unit> LIZ;
    public C704740Rdt<KEY> LIZIZ;

    public final C704740Rdt<KEY> LIZ() {
        C704740Rdt<KEY> c704740Rdt = this.LIZIZ;
        if (c704740Rdt == null) {
            C704740Rdt<KEY> c704740Rdt2 = new C704740Rdt<>(true);
            this.LIZ.invoke(c704740Rdt2);
            this.LIZIZ = c704740Rdt2;
            return c704740Rdt2;
        }
        return c704740Rdt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C704650Rdk(Function1<? super IStrategicalContextBuilder<KEY>, Unit> builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.LIZ = builder;
    }
}
