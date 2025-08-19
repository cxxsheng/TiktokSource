package X;

import android.graphics.Bitmap;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.android.ug.UGPermissionsCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.BitmapUtils;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.photo.PhotoContext;
import com.ss.android.ugc.aweme.services.photo.IPhotoProcessService;
import com.ss.android.ugc.aweme.services.watermark.IWaterMarkService;
import com.ss.android.ugc.aweme.shortvideo.view.AwemeProgressDialog;
import com.ss.android.ugc.aweme.watermark.WaterMarkServiceImpl;
import java.io.File;

/* renamed from: X.15wY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20724715wY extends C20707215tj {
    public final /* synthetic */ String LIZ;
    public final /* synthetic */ C20724315wU LIZIZ;

    @Override // X.C20707215tj
    public final void LIZIZ() {
        this.LIZIZ.LIZIZ();
    }

    @Override // X.C20707215tj
    public final void LIZ() {
        IWaterMarkService iWaterMarkServiceLIZ;
        if (ServiceManagerExt.getOrNull(IWaterMarkService.class) != null) {
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IWaterMarkService.class, false);
            if (serviceFromMap != null) {
                iWaterMarkServiceLIZ = (IWaterMarkService) serviceFromMap;
            } else {
                iWaterMarkServiceLIZ = WaterMarkServiceImpl.LIZ();
            }
            IPhotoProcessService iPhotoProcessServicePhotoProcessService = iWaterMarkServiceLIZ.photoProcessService();
            if (iPhotoProcessServicePhotoProcessService != null && C1087470eIQ.LIZLLL(this.LIZIZ.LIZIZ)) {
                iPhotoProcessServicePhotoProcessService.photoAddWaterMarker(BitmapUtils.decodeBitmap(new File(this.LIZ)), new IPhotoProcessService.IPhotoServiceListener() { // from class: X.15wW
                    @Override // com.ss.android.ugc.aweme.services.photo.IPhotoProcessService.IPhotoServiceListener
                    public final void onSaved(int i, PhotoContext photoContext) {
                    }

                    @Override // com.ss.android.ugc.aweme.services.photo.IPhotoProcessService.IPhotoServiceListener
                    public final void onWaterMakerAdded(Bitmap bitmap) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(UGFileUtilsKt.getExternalStorageDirectory("/Camera/", true, false));
                        sb.append(this.LIZ.LIZIZ.LJIIJJI);
                        if (UGFileUtilsKt.saveBitmap(bitmap, StringBuilderCache.release(sb), UGPermissionsCert.LIZ.getProviderQrcodeCert())) {
                            C20724315wU c20724315wU = this.LIZ.LIZIZ;
                            c20724315wU.LIZ = 100;
                            Worker.postMain(c20724315wU.LJIILJJIL);
                            UGFileUtilsKt.removeFile(c20724315wU.LIZLLL, false);
                            AwemeProgressDialog awemeProgressDialog = c20724315wU.LJI;
                            if (awemeProgressDialog != null) {
                                try {
                                    awemeProgressDialog.dismiss();
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha.ut.ima95", "disdi", "java/lang/Exception", ProfileManager.VERSION);
                                }
                                c20724315wU.LJI = null;
                            }
                            c20724315wU.LIZJ(c20724315wU.LIZ());
                            return;
                        }
                        this.LIZ.LIZIZ.LIZIZ();
                    }
                });
                return;
            }
        }
        this.LIZIZ.LIZIZ();
    }

    public C20724715wY(C20724315wU c20724315wU, String str) {
        this.LIZIZ = c20724315wU;
        this.LIZ = str;
    }
}
