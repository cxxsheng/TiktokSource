package X;

import com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0R5Y, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0R5Y implements InterfaceC694270R5a {
    public static final /* synthetic */ C0R5Y LIZIZ = new C0R5Y();

    @Override // X.InterfaceC694270R5a
    public final void LIZ(ICaptureSessionProtoService iCaptureSessionProtoService, Function1<? super Integer, Unit> function1) {
        Intrinsics.checkNotNullParameter(iCaptureSessionProtoService, "<this>");
        iCaptureSessionProtoService.getMediaController().LJFF(function1);
    }
}
