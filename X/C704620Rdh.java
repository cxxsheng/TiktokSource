package X;

import com.bytedance.creativex.camerakit.camera.recorder.factory.IRecorderFactory;
import com.bytedance.creativex.camerakit.camera.recorder.lifecycle.IPlatformLifecycleObserverFactory;
import com.bytedance.creativex.camerakit.camera.session.builder.ICaptureServiceBuilder;
import com.bytedance.creativex.camerakit.camera.session.builder.IStrategicalContextBuilder;
import com.bytedance.creativex.camerakit.camera.session.context.CaptureGlobalContext;
import java.lang.Enum;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rdh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C704620Rdh<KEY extends Enum<KEY>> implements ICaptureServiceBuilder<KEY> {
    public Function0<? extends InterfaceC704660Rdl<KEY>> LIZ;
    public Function0<? extends IPlatformLifecycleObserverFactory> LIZIZ;
    public Function0<? extends IRecorderFactory> LIZJ;
    public Function1<? super CaptureGlobalContext, Unit> LIZLLL;
    public final LinkedHashMap<C0RA8<KEY>, C704640Rdj<KEY>> LJ = new LinkedHashMap<>();

    @Override // com.bytedance.creativex.camerakit.camera.session.builder.ICaptureServiceBuilder
    public final void LIZ(Function1<? super CaptureGlobalContext, Unit> contextBuilder) {
        Intrinsics.checkNotNullParameter(contextBuilder, "contextBuilder");
        this.LIZLLL = contextBuilder;
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.builder.ICaptureServiceBuilder
    public final void LIZJ(Function0<? extends InterfaceC704660Rdl<KEY>> provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.LIZ = provider;
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.builder.ICaptureServiceBuilder
    public final void lifecycleObserverFactory(Function0<? extends IPlatformLifecycleObserverFactory> provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.LIZIZ = provider;
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.builder.ICaptureServiceBuilder
    public final void recorderFactory(Function0<? extends IRecorderFactory> provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.LIZJ = provider;
    }

    @Override // com.bytedance.creativex.camerakit.camera.session.builder.ICaptureServiceBuilder
    public final void LIZIZ(C0RA8<KEY> key, boolean z, Function1<? super C704580Rdd, ? extends InterfaceC700340RSj<KEY>> function1, Function1<? super IStrategicalContextBuilder<KEY>, Unit> contextBuilder) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(contextBuilder, "contextBuilder");
        this.LJ.put(key, new C704640Rdj<>(key, z, function1, contextBuilder));
    }
}
