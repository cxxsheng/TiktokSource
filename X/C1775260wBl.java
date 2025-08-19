package X;

import com.google.zxing.MultiFormatReader;
import com.google.zxing.Reader;
import com.google.zxing.ResultPoint;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0wBl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1775260wBl implements InterfaceC1779110wHy {
    public final Reader LIZ;
    public final List<ResultPoint> LIZIZ = new ArrayList();

    @Override // X.InterfaceC1779110wHy
    public final void LIZ(ResultPoint resultPoint) {
        ((ArrayList) this.LIZIZ).add(resultPoint);
    }

    public C1775260wBl(MultiFormatReader multiFormatReader) {
        this.LIZ = multiFormatReader;
    }
}
