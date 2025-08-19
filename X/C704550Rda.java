package X;

import com.bytedance.creativex.camerakit.camera.session.impls.BaseCameraCaptureSession;
import java.lang.Enum;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rda, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C704550Rda<KEY extends Enum<KEY>> implements InterfaceC704290RdA<KEY> {
    public final Map<C0RA8<KEY>, Function1<C704580Rdd, InterfaceC700340RSj<KEY>>> LIZ = new LinkedHashMap();

    @Override // X.InterfaceC704290RdA
    public final InterfaceC700340RSj<KEY> LIZ(C0RA8<KEY> key, C704580Rdd sessionConfig) {
        InterfaceC700340RSj<KEY> interfaceC700340RSj;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(sessionConfig, "sessionConfig");
        Function1 function1 = (Function1) ((LinkedHashMap) this.LIZ).get(key);
        if (function1 == null || (interfaceC700340RSj = (InterfaceC700340RSj) function1.invoke(sessionConfig)) == null) {
            return new BaseCameraCaptureSession(key, sessionConfig);
        }
        return interfaceC700340RSj;
    }
}
