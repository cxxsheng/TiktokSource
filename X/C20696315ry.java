package X;

import Y.ARunnableS173S0200000_42;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.imagepipeline.image.CloseableImage;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.qrcode.model.QRCodeInfo;
import com.ss.android.ugc.aweme.share.dialog.BaseQRCodeShareDialog;

/* renamed from: X.15ry, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public class C20696315ry implements InterfaceC20696515s0 {
    public final /* synthetic */ QRCodeInfo LIZ;
    public final /* synthetic */ BaseQRCodeShareDialog LIZIZ;

    @Override // X.InterfaceC20696515s0
    public final void LIZ() {
        CrashlyticsWrapper.log(5, "BaseQRCodeShareDialog", "download qrcode image failed.");
    }

    @Override // X.InterfaceC20696515s0
    public final void LIZIZ(DataSource<CloseableReference<CloseableImage>> dataSource) {
        this.LIZIZ.closeableImageRef = dataSource.getResult();
        Worker.postMain(new ARunnableS173S0200000_42(this, dataSource, this.LIZ, 1));
    }

    public C20696315ry(BaseQRCodeShareDialog baseQRCodeShareDialog, QRCodeInfo qRCodeInfo) {
        this.LIZIZ = baseQRCodeShareDialog;
        this.LIZ = qRCodeInfo;
    }
}
