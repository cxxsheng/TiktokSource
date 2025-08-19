package X;

import com.google.zxing.ResultPoint;
import com.journeyapps.barcodescanner.BarcodeCallback;
import com.journeyapps.barcodescanner.BarcodeResult;
import com.journeyapps.barcodescanner.DecoratedBarcodeView;
import java.util.List;

/* renamed from: X.0WgN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public class C833680WgN implements BarcodeCallback {
    public final BarcodeCallback LIZ;
    public final /* synthetic */ DecoratedBarcodeView LIZIZ;

    @Override // com.journeyapps.barcodescanner.BarcodeCallback
    public final void barcodeResult(BarcodeResult barcodeResult) {
        this.LIZ.barcodeResult(barcodeResult);
    }

    @Override // com.journeyapps.barcodescanner.BarcodeCallback
    public final void possibleResultPoints(List<ResultPoint> list) {
        for (ResultPoint resultPoint : list) {
            List<ResultPoint> list2 = this.LIZIZ.b.f;
            list2.add(resultPoint);
            int size = list2.size();
            if (size > 20) {
                list2.subList(0, size - 10).clear();
            }
        }
        this.LIZ.possibleResultPoints(list);
    }

    public C833680WgN(DecoratedBarcodeView decoratedBarcodeView, BarcodeCallback barcodeCallback) {
        this.LIZIZ = decoratedBarcodeView;
        this.LIZ = barcodeCallback;
    }
}
