package X;

import com.bytedance.creativex.camerakit.camera.session.builder.IStrategicalContextBuilder;
import java.lang.Enum;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rdj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C704640Rdj<KEY extends Enum<KEY>> {
    public final C0RA8<KEY> LIZ;
    public final boolean LIZIZ;
    public final Function1<C704580Rdd, InterfaceC700340RSj<KEY>> LIZJ;
    public final Function1<IStrategicalContextBuilder<KEY>, Unit> LIZLLL;

    /* JADX WARN: Multi-variable type inference failed */
    public C704640Rdj(C0RA8<KEY> key, boolean z, Function1<? super C704580Rdd, ? extends InterfaceC700340RSj<KEY>> function1, Function1<? super IStrategicalContextBuilder<KEY>, Unit> contextBuilder) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(contextBuilder, "contextBuilder");
        this.LIZ = key;
        this.LIZIZ = z;
        this.LIZJ = function1;
        this.LIZLLL = contextBuilder;
    }
}
