package X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.creativex.camerakit.camera.recorder.factory.IRecorderFactory;
import com.bytedance.creativex.camerakit.camera.recorder.lifecycle.IPlatformLifecycleObserverFactory;
import com.bytedance.creativex.camerakit.camera.session.ICaptureSessionContext;
import com.bytedance.creativex.camerakit.camera.session.impls.DefaultRecorderProvider$updateOutputSize$1;
import com.bytedance.creativex.camerakit.camera.session.impls.DefaultRecorderProvider$updatePreviewSize$1;
import com.bytedance.creativex.camerakit.camera.session.impls.DefaultRecorderProvider$updatePreviewStrategy$1;
import com.bytedance.creativex.camerakit.camera.session.impls.DefaultRecorderProvider$updateRenderSize$1;
import com.bytedance.creativex.camerakit.camera.session.recorder.IRecorder;
import com.bytedance.creativex.camerakit.camera.session.recorder.impl.RecorderConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.asve.context.PreviewSize;
import com.ss.android.ugc.asve.recorder.camera.widecamera.BasicWideCameraOperation;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.vesdk.VECameraSettings;
import com.ss.android.vesdk.VESize;
import java.lang.Enum;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS26S0010000_16;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* renamed from: X.0Rdb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C704560Rdb<KEY extends Enum<KEY>> implements InterfaceC704360RdH<KEY> {
    public final C0RA8<KEY> LIZ;
    public final InterfaceC704260Rd7<KEY> LIZIZ;
    public final Function0<C0RSH> LIZJ;
    public Function0<? extends InterfaceC704290RdA<KEY>> LIZLLL;
    public Function0<? extends IRecorderFactory> LJ;
    public Function0<? extends IPlatformLifecycleObserverFactory> LJFF;

    /* JADX WARN: Type inference failed for: r4v0, types: [X.0ReJ] */
    @Override // X.InterfaceC704360RdH
    public final C704240Rd5 create() {
        final IRecorderFactory c704810Re0;
        InterfaceC704290RdA<KEY> c704550Rda;
        Function0<? extends IRecorderFactory> function0 = this.LJ;
        if (function0 == null || (c704810Re0 = function0.invoke()) == null) {
            IRecorderFactory.LIZ.getClass();
            c704810Re0 = new C704810Re0();
        }
        final Function0<C0RSH> globalContextProvider = this.LIZJ;
        Intrinsics.checkNotNullParameter(globalContextProvider, "globalContextProvider");
        ?? r4 = new InterfaceC704400RdL(c704810Re0, globalContextProvider) { // from class: X.0ReJ
            public final IRecorderFactory LIZ;
            public final Function0<C0RSH> LIZIZ;
            public IRecorder LIZJ;
            public ICaptureSessionContext LIZLLL;

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(c704810Re0, "recorderFactory");
                Intrinsics.checkNotNullParameter(globalContextProvider, "globalContextProvider");
                this.LIZ = c704810Re0;
                this.LIZIZ = globalContextProvider;
            }

            @Override // X.InterfaceC704400RdL
            public final IRecorder LIZ(ICaptureSessionContext context, RecorderConfig recorderConfig) {
                Intrinsics.checkNotNullParameter(context, "context");
                IRecorder iRecorder = this.LIZJ;
                if (iRecorder == null) {
                    if (recorderConfig != null) {
                        InterfaceC1764460vuL origin = recorderConfig.LIZIZ;
                        Intrinsics.checkNotNullParameter(origin, "origin");
                        C1764470vuM c1764470vuM = new C1764470vuM(context, origin);
                        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("CaptureLog createRecorderActual: ");
                        sb.append(context);
                        interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
                        IRecorderFactory iRecorderFactory = this.LIZ;
                        LifecycleOwner lifecycleOwner = recorderConfig.LIZ;
                        Context context2 = recorderConfig.LIZJ;
                        BasicWideCameraOperation basicWideCameraOperation = recorderConfig.LIZLLL;
                        InterfaceC1761530vpc interfaceC1761530vpc = recorderConfig.LJ;
                        C515460K3h c515460K3h = recorderConfig.LJFF;
                        Intrinsics.checkNotNullParameter(context2, "context");
                        IRecorder iRecorderLIZ = iRecorderFactory.LIZ(new RecorderConfig(lifecycleOwner, c1764470vuM, context2, basicWideCameraOperation, interfaceC1761530vpc, c515460K3h));
                        iRecorderLIZ.init();
                        this.LIZJ = iRecorderLIZ;
                    } else {
                        "recorder not created, but recorderConfig is null".toString();
                        throw new IllegalArgumentException("recorder not created, but recorderConfig is null");
                    }
                } else {
                    ICaptureSessionContext iCaptureSessionContext = this.LIZLLL;
                    if (iCaptureSessionContext != null && iCaptureSessionContext != context) {
                        InterfaceC699930RQu interfaceC699930RQuLJFF2 = CukaieManifest.LJFF();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("CaptureLog tryUpdateRecorder oldSessionContext: [");
                        sb2.append(iCaptureSessionContext);
                        sb2.append("], \n newSessionContext:[");
                        sb2.append(context);
                        sb2.append(']');
                        interfaceC699930RQuLJFF2.i(StringBuilderCache.release(sb2));
                        if (this.LIZIZ.invoke().LIZ() == 2) {
                            DefaultRecorderProvider$updatePreviewSize$1 defaultRecorderProvider$updatePreviewSize$1 = new PropertyReference1Impl() { // from class: com.bytedance.creativex.camerakit.camera.session.impls.DefaultRecorderProvider$updatePreviewSize$1
                                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                                public Object get(Object obj) {
                                    return ((ICaptureSessionContext) obj).LIZJ;
                                }
                            };
                            Object objInvoke = defaultRecorderProvider$updatePreviewSize$1.invoke(iCaptureSessionContext);
                            Object objInvoke2 = defaultRecorderProvider$updatePreviewSize$1.invoke(context);
                            if (!Intrinsics.areEqual(objInvoke, objInvoke2)) {
                                iRecorder.getCameraController().LLLFFI(new ALambdaS900S0100000_16((PreviewSize) objInvoke2, 16));
                            }
                        }
                        if (this.LIZIZ.invoke().LIZ() == 2) {
                            DefaultRecorderProvider$updateRenderSize$1 defaultRecorderProvider$updateRenderSize$1 = new PropertyReference1Impl() { // from class: com.bytedance.creativex.camerakit.camera.session.impls.DefaultRecorderProvider$updateRenderSize$1
                                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                                public Object get(Object obj) {
                                    return ((ICaptureSessionContext) obj).LIZLLL;
                                }
                            };
                            Object objInvoke3 = defaultRecorderProvider$updateRenderSize$1.invoke(iCaptureSessionContext);
                            Object objInvoke4 = defaultRecorderProvider$updateRenderSize$1.invoke(context);
                            if (!Intrinsics.areEqual(objInvoke3, objInvoke4)) {
                                PreviewSize previewSize = (PreviewSize) objInvoke4;
                                iRecorder.getMediaController().LJIILJJIL(new ALambdaS489S0200000_16(new VESize(previewSize.getWidth(), previewSize.getHeight()), context, 5));
                            }
                        }
                        DefaultRecorderProvider$updateOutputSize$1 defaultRecorderProvider$updateOutputSize$1 = new PropertyReference1Impl() { // from class: com.bytedance.creativex.camerakit.camera.session.impls.DefaultRecorderProvider$updateOutputSize$1
                            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                            public Object get(Object obj) {
                                return ((ICaptureSessionContext) obj).LIZIZ;
                            }
                        };
                        Object objInvoke5 = defaultRecorderProvider$updateOutputSize$1.invoke(iCaptureSessionContext);
                        Object objInvoke6 = defaultRecorderProvider$updateOutputSize$1.invoke(context);
                        if (!Intrinsics.areEqual(objInvoke5, objInvoke6)) {
                            PreviewSize previewSize2 = (PreviewSize) objInvoke6;
                            iRecorder.getMediaController().LIZ(previewSize2.getWidth(), previewSize2.getHeight());
                        }
                        Pair pair = TuplesKt.to(new PropertyReference1Impl() { // from class: com.bytedance.creativex.camerakit.camera.session.impls.DefaultRecorderProvider$updateFpsRange$1
                            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                            public Object get(Object obj) {
                                return ((ICaptureSessionContext) obj).LJI;
                            }
                        }, new PropertyReference1Impl() { // from class: com.bytedance.creativex.camerakit.camera.session.impls.DefaultRecorderProvider$updateFpsRange$2
                            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                            public Object get(Object obj) {
                                return ((ICaptureSessionContext) obj).LJII;
                            }
                        });
                        Function1 function1 = (Function1) pair.getFirst();
                        Function1 function12 = (Function1) pair.getSecond();
                        Object objInvoke7 = function1.invoke(iCaptureSessionContext);
                        Object objInvoke8 = function1.invoke(context);
                        Object objInvoke9 = function12.invoke(iCaptureSessionContext);
                        Object objInvoke10 = function12.invoke(context);
                        if (!Intrinsics.areEqual(objInvoke7, objInvoke8) && !Intrinsics.areEqual(objInvoke9, objInvoke10)) {
                            Integer num = (Integer) objInvoke10;
                            Integer num2 = (Integer) objInvoke8;
                            if (num2 != null && num != null) {
                                iRecorder.getCameraController().LLLFFI(new ALambdaS489S0200000_16(num2, num, 4));
                            }
                        }
                        Boolean bool = context.LJIIIIZZ;
                        if (bool != null) {
                            boolean zBooleanValue = bool.booleanValue();
                            if (!Intrinsics.areEqual(Boolean.valueOf(zBooleanValue), iCaptureSessionContext.LJIIIIZZ)) {
                                iRecorder.getCameraController().LLLFFI(new ALambdaS26S0010000_16(zBooleanValue, 0));
                            }
                        }
                        if (this.LIZIZ.invoke().LIZ() == 2) {
                            iRecorder.getMediaController().LJIILJJIL(new ALambdaS900S0100000_16(context, 18));
                        }
                        DefaultRecorderProvider$updatePreviewStrategy$1 defaultRecorderProvider$updatePreviewStrategy$1 = new PropertyReference1Impl() { // from class: com.bytedance.creativex.camerakit.camera.session.impls.DefaultRecorderProvider$updatePreviewStrategy$1
                            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                            public Object get(Object obj) {
                                return ((ICaptureSessionContext) obj).LJIIL;
                            }
                        };
                        Object objInvoke11 = defaultRecorderProvider$updatePreviewStrategy$1.invoke(iCaptureSessionContext);
                        Object objInvoke12 = defaultRecorderProvider$updatePreviewStrategy$1.invoke(context);
                        if (!Intrinsics.areEqual(objInvoke11, objInvoke12)) {
                            iRecorder.getCameraController().LLLFFI(new ALambdaS900S0100000_16((VECameraSettings.PREVIEW_SIZE_STRATEGY) objInvoke12, 17));
                        }
                        Boolean bool2 = context.LJIILIIL;
                        if (bool2 != null) {
                            boolean zBooleanValue2 = bool2.booleanValue();
                            if (!Intrinsics.areEqual(Boolean.valueOf(zBooleanValue2), iCaptureSessionContext.LJIILIIL)) {
                                iRecorder.getCameraController().LLLFFI(new ALambdaS26S0010000_16(zBooleanValue2, 2));
                            }
                        }
                        Boolean bool3 = context.LJIILJJIL;
                        if (bool3 != null) {
                            boolean zBooleanValue3 = bool3.booleanValue();
                            if (!Intrinsics.areEqual(Boolean.valueOf(zBooleanValue3), iCaptureSessionContext.LJIILJJIL)) {
                                iRecorder.getCameraController().LLLFFI(new ALambdaS26S0010000_16(zBooleanValue3, 1));
                            }
                        }
                        Boolean bool4 = context.LJIILL;
                        if (bool4 != null) {
                            boolean zBooleanValue4 = bool4.booleanValue();
                            if (!Intrinsics.areEqual(Boolean.valueOf(zBooleanValue4), iCaptureSessionContext.LJIILL)) {
                                iRecorder.getCameraController().LLLFFI(new ALambdaS26S0010000_16(zBooleanValue4, 3));
                            }
                        }
                    }
                }
                this.LIZLLL = context;
                IRecorder iRecorder2 = this.LIZJ;
                if (iRecorder2 != null) {
                    return iRecorder2;
                }
                "Required value was null.".toString();
                throw new IllegalArgumentException("Required value was null.");
            }
        };
        Function0<? extends InterfaceC704290RdA<KEY>> function02 = this.LIZLLL;
        if (function02 == null || (c704550Rda = function02.invoke()) == null) {
            c704550Rda = new C704550Rda<>();
        }
        return new C704240Rd5(this.LIZ, c704550Rda, this.LIZIZ, r4, this.LJFF, this.LIZJ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C704560Rdb(C0RA8<KEY> defaultKey, InterfaceC704260Rd7<KEY> sessionContextProvider, Function0<? extends C0RSH> globalContextProvider) {
        Intrinsics.checkNotNullParameter(defaultKey, "defaultKey");
        Intrinsics.checkNotNullParameter(sessionContextProvider, "sessionContextProvider");
        Intrinsics.checkNotNullParameter(globalContextProvider, "globalContextProvider");
        this.LIZ = defaultKey;
        this.LIZIZ = sessionContextProvider;
        this.LIZJ = globalContextProvider;
    }
}
