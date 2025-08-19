package X;

import com.ss.android.ttvecamera.TECameraFrame;
import com.ss.android.ttvecamera.TECameraSettings$PictureCallback$CC;

/* renamed from: X.0vzm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1767830vzm implements InterfaceC1768430w0k {
    public final /* synthetic */ RunnableC1767740vzd LIZ;

    @Override // X.InterfaceC1768430w0k
    public final /* synthetic */ void LIZJ(int i, Exception exc) {
        TECameraSettings$PictureCallback$CC.$default$onTakenFail(this, exc, i);
    }

    @Override // X.InterfaceC1768430w0k
    public final /* synthetic */ void onShutter() {
        TECameraSettings$PictureCallback$CC.$default$onShutter(this);
    }

    public C1767830vzm(RunnableC1767740vzd runnableC1767740vzd) {
        this.LIZ = runnableC1767740vzd;
    }

    @Override // X.InterfaceC1768430w0k
    public final void LIZ(Exception exc) {
        this.LIZ.b.mCameraClientCondition.open();
        InterfaceC1768430w0k interfaceC1768430w0k = this.LIZ.a;
        if (interfaceC1768430w0k != null) {
            interfaceC1768430w0k.LIZ(exc);
        }
    }

    @Override // X.InterfaceC1768430w0k
    public final void LIZIZ(TECameraFrame tECameraFrame, AbstractC1768600w11 abstractC1768600w11) {
        this.LIZ.b.mCameraClientCondition.open();
        InterfaceC1768430w0k interfaceC1768430w0k = this.LIZ.a;
        if (interfaceC1768430w0k != null) {
            interfaceC1768430w0k.LIZIZ(tECameraFrame, abstractC1768600w11);
        }
    }
}
