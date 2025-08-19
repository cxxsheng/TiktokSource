package X;

import com.bytedance.creativex.camerakit.camera.preview.ckcameraview.basefunction.view.f;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ReX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C705140ReX implements InterfaceC705150ReY {
    public final Function0<Boolean> LIZ;
    public final Function0<C0RAP> LIZIZ;
    public final ConcurrentHashMap<Class<?>, InterfaceC705130ReW<?>> LIZJ;
    public final ConcurrentHashMap<Class<?>, Function1<C0RAP, InterfaceC705130ReW<?>>> LIZLLL;

    @Override // X.InterfaceC705150ReY
    public final <API extends C0RA2> API LIZ(Class<API> cls) {
        Intrinsics.checkNotNullParameter(cls, "cls");
        ConcurrentHashMap<Class<?>, InterfaceC705130ReW<?>> concurrentHashMap = this.LIZJ;
        InterfaceC705130ReW<?> interfaceC705130ReWInvoke = concurrentHashMap.get(cls);
        if (interfaceC705130ReWInvoke == null) {
            Function1<C0RAP, InterfaceC705130ReW<?>> function1 = this.LIZLLL.get(cls);
            if (function1 == null || (interfaceC705130ReWInvoke = function1.invoke(this.LIZIZ.invoke())) == null) {
                return null;
            }
            interfaceC705130ReWInvoke.init();
            InterfaceC705130ReW<?> interfaceC705130ReWPutIfAbsent = concurrentHashMap.putIfAbsent(cls, interfaceC705130ReWInvoke);
            if (interfaceC705130ReWPutIfAbsent != null) {
                interfaceC705130ReWInvoke = interfaceC705130ReWPutIfAbsent;
            }
        }
        if (!(interfaceC705130ReWInvoke instanceof C0RA2)) {
            return null;
        }
        return (API) interfaceC705130ReWInvoke;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C705140ReX(Function0<Boolean> isCKCameraViewInit, Function0<? extends C0RAP> contextProvider) {
        Intrinsics.checkNotNullParameter(isCKCameraViewInit, "isCKCameraViewInit");
        Intrinsics.checkNotNullParameter(contextProvider, "contextProvider");
        this.LIZ = isCKCameraViewInit;
        this.LIZIZ = contextProvider;
        this.LIZJ = new ConcurrentHashMap<>();
        this.LIZLLL = new ConcurrentHashMap<>();
    }

    @Override // X.InterfaceC705150ReY
    public final <API extends C0RA2, IMPL extends f<API>> void LIZIZ(boolean z, Class<API> apiClass, Function1<? super C0RAP, ? extends IMPL> instanceProvider) {
        Intrinsics.checkNotNullParameter(apiClass, "apiClass");
        Intrinsics.checkNotNullParameter(instanceProvider, "instanceProvider");
        if (this.LIZ.invoke().booleanValue()) {
            if (z) {
                this.LIZLLL.put(apiClass, instanceProvider);
                return;
            }
            InterfaceC705130ReW<?> interfaceC705130ReWInvoke = instanceProvider.invoke(this.LIZIZ.invoke());
            this.LIZJ.put(apiClass, interfaceC705130ReWInvoke);
            interfaceC705130ReWInvoke.init();
            return;
        }
        "CKCameraView is not init.".toString();
        throw new IllegalArgumentException("CKCameraView is not init.");
    }
}
