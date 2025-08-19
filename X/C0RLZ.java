package X;

import com.ss.android.ugc.asve.scanner.IScanController;
import com.ss.android.ugc.aweme.shortvideo.scan.result.CommonScanItem;
import com.ss.android.ugc.aweme.shortvideo.scan.result.QRCodeAutoZoomItem;
import com.ss.android.ugc.aweme.shortvideo.scan.result.QRCodeDetectItem;
import com.ss.android.ugc.aweme.shortvideo.scan.result.QRCodeItem;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RLZ, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RLZ implements IScanController.VEScanAlgorithmCallback {
    public final InterfaceC698430RLa LIZ;
    public final C0RLX LIZIZ;
    public final Function0<Unit> LIZJ;
    public final InterfaceC698560RLn LIZLLL;
    public final List<InterfaceC698440RLb> LJ;
    public final ArrayList<CommonScanItem> LJFF;
    public final ArrayList<QRCodeItem> LJI;
    public QRCodeDetectItem LJII;
    public QRCodeAutoZoomItem LJIIIIZZ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:82:? A[RETURN, SYNTHETIC] */
    @Override // com.ss.android.ugc.asve.scanner.IScanController.VEScanAlgorithmCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onResult(java.util.List<? extends com.ss.android.vesdk.algorithm.VEScanResult> r12) {
        /*
            Method dump skipped, instructions count: 374
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0RLZ.onResult(java.util.List):void");
    }

    public C0RLZ(InterfaceC698430RLa scanContext, C0RLX scanRepo, Function0<Unit> hasResultCallback) {
        Intrinsics.checkNotNullParameter(scanContext, "scanContext");
        Intrinsics.checkNotNullParameter(scanRepo, "scanRepo");
        Intrinsics.checkNotNullParameter(hasResultCallback, "hasResultCallback");
        this.LIZ = scanContext;
        this.LIZIZ = scanRepo;
        this.LIZJ = hasResultCallback;
        scanContext.log();
        this.LIZLLL = C697550RHq.LIZ;
        scanContext.LIZJ();
        this.LJ = new ArrayList();
        this.LJFF = new ArrayList<>();
        this.LJI = new ArrayList<>();
    }
}
