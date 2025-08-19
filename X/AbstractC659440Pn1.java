package X;

import com.ss.avframework.effect.IVideoEffectProcessor;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0Pn1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC659440Pn1 implements InterfaceC1439660nST {
    public List<IVideoEffectProcessor.FaceDetectListener> a;
    public InterfaceC637860OtJ b;
    public InterfaceC637850OtI c;

    public abstract void LIZIZ();

    public abstract void LIZJ();

    public abstract void LJ();

    public abstract void LJFF();

    public abstract int LJI(int i, int i2, int i3, String str);

    public abstract void LJII();

    public abstract void LJIIIIZZ(InterfaceC637840OtH interfaceC637840OtH);

    public abstract void LJIIIZ();

    public abstract void LJIIJ();

    public final synchronized void LIZ(IVideoEffectProcessor.FaceDetectListener faceDetectListener) {
        if (this.a == null) {
            this.a = new ArrayList();
        }
        ((ArrayList) this.a).add(faceDetectListener);
    }
}
