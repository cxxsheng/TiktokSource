package X;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.YuvImage;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qrcode.QrcodeManager;
import com.google.zxing.ResultMetadataType;
import com.google.zxing.ResultPoint;
import com.journeyapps.barcodescanner.BarcodeCallback;
import com.journeyapps.barcodescanner.BarcodeResult;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.0wBq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1775310wBq implements BarcodeCallback {
    public final /* synthetic */ C1775360wBv LIZ;

    public C1775310wBq(C1775360wBv c1775360wBv) {
        this.LIZ = c1775360wBv;
    }

    @Override // com.journeyapps.barcodescanner.BarcodeCallback
    public final void possibleResultPoints(List<ResultPoint> list) {
        QrcodeManager.getInstance().LIZ(list);
    }

    @Override // com.journeyapps.barcodescanner.BarcodeCallback
    public final void barcodeResult(final BarcodeResult barcodeResult) {
        this.LIZ.LIZIZ.a.LIZIZ();
        this.LIZ.LJI.LIZIZ();
        this.LIZ.LJII.postDelayed(new Runnable() { // from class: X.0wBp
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws IOException {
                String absolutePath;
                QrcodeManager qrcodeManager = QrcodeManager.getInstance();
                BarcodeResult barcodeResult2 = barcodeResult;
                List<BarcodeCallback> list = qrcodeManager.LIZ;
                if (list != null && ((ArrayList) list).size() > 0) {
                    Iterator it = ((ArrayList) qrcodeManager.LIZ).iterator();
                    while (it.hasNext()) {
                        ((BarcodeCallback) it.next()).barcodeResult(barcodeResult2);
                    }
                }
                C1775360wBv c1775360wBv = this.b.LIZ;
                BarcodeResult barcodeResult3 = barcodeResult;
                int i = 0;
                if (c1775360wBv.LIZLLL) {
                    C1775270wBm c1775270wBm = barcodeResult3.LIZIZ;
                    Rect rect = c1775270wBm.LJFF;
                    if (c1775270wBm.LJ % 180 != 0) {
                        rect = new Rect(rect.top, rect.left, rect.bottom, rect.right);
                    }
                    YuvImage yuvImage = new YuvImage(c1775270wBm.LIZ, c1775270wBm.LIZLLL, c1775270wBm.LIZIZ, c1775270wBm.LIZJ, null);
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    yuvImage.compressToJpeg(rect, 90, byteArrayOutputStream);
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inSampleSize = 2;
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray(byteArray, 0, byteArray.length, options);
                    if (c1775270wBm.LJ != 0) {
                        Matrix matrix = new Matrix();
                        matrix.postRotate(c1775270wBm.LJ);
                        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray, 0, 0, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray.getWidth(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray.getHeight(), matrix, false);
                    }
                    try {
                        File fileCreateTempFile = File.createTempFile("barcodeimage", ".jpg", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(c1775360wBv.LIZ));
                        FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
                        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                        fileOutputStream.close();
                        absolutePath = fileCreateTempFile.getAbsolutePath();
                    } catch (IOException unused) {
                    }
                } else {
                    absolutePath = null;
                }
                Intent intent = new Intent("com.google.zxing.client.android.SCAN");
                intent.addFlags(524288);
                intent.putExtra("SCAN_RESULT", barcodeResult3.toString());
                intent.putExtra("SCAN_RESULT_FORMAT", barcodeResult3.LIZ.getBarcodeFormat().toString());
                byte[] rawBytes = barcodeResult3.LIZ.getRawBytes();
                if (rawBytes != null && rawBytes.length > 0) {
                    intent.putExtra("SCAN_RESULT_BYTES", rawBytes);
                }
                Map<ResultMetadataType, Object> resultMetadata = barcodeResult3.LIZ.getResultMetadata();
                if (resultMetadata != null) {
                    ResultMetadataType resultMetadataType = ResultMetadataType.UPC_EAN_EXTENSION;
                    if (resultMetadata.containsKey(resultMetadataType)) {
                        intent.putExtra("SCAN_RESULT_UPC_EAN_EXTENSION", resultMetadata.get(resultMetadataType).toString());
                    }
                    Number number = (Number) resultMetadata.get(ResultMetadataType.ORIENTATION);
                    if (number != null) {
                        intent.putExtra("SCAN_RESULT_ORIENTATION", number.intValue());
                    }
                    String str = (String) resultMetadata.get(ResultMetadataType.ERROR_CORRECTION_LEVEL);
                    if (str != null) {
                        intent.putExtra("SCAN_RESULT_ERROR_CORRECTION_LEVEL", str);
                    }
                    Iterable<byte[]> iterable = (Iterable) resultMetadata.get(ResultMetadataType.BYTE_SEGMENTS);
                    if (iterable != null) {
                        for (byte[] bArr : iterable) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("SCAN_RESULT_BYTE_SEGMENTS_");
                            sb.append(i);
                            intent.putExtra(StringBuilderCache.release(sb), bArr);
                            i++;
                        }
                    }
                }
                if (absolutePath != null) {
                    intent.putExtra("SCAN_RESULT_IMAGE_PATH", absolutePath);
                }
                c1775360wBv.LIZ.setResult(-1, intent);
                c1775360wBv.LIZ.finish();
            }
        }, 150L);
    }
}
