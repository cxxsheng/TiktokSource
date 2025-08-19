package X;

import android.graphics.Canvas;

/* renamed from: X.0rfj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public class C1601640rfj<T> extends C1601650rfk<T> implements InterfaceC1601730rfs {
    public Canvas LJFF;

    @Override // X.InterfaceC1601730rfs
    public final void LIZ(Canvas canvas) {
        this.LJFF = canvas;
        Object obj = this.LIZJ;
        if (!(obj instanceof InterfaceC1601730rfs)) {
            obj = null;
        }
        InterfaceC1601730rfs interfaceC1601730rfs = (InterfaceC1601730rfs) obj;
        if (interfaceC1601730rfs != null) {
            interfaceC1601730rfs.LIZ(canvas);
        }
    }

    public C1601640rfj(T t2, InterfaceC1601690rfo<T> interfaceC1601690rfo) {
        super(t2, interfaceC1601690rfo);
    }
}
