package X;

import Y.AObjectS107S0000000_12;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextUtils;
import androidx.core.util.Consumer;
import bolts.Task;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.services.photo.IPhotoProcessService;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.videoprocess.watercompose.WaterMarkPositionConfig;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import java.util.concurrent.Callable;

/* renamed from: X.0KlX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C531120KlX implements IPhotoProcessService {
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0KlZ] */
    @Override // com.ss.android.ugc.aweme.services.photo.IPhotoProcessService
    public final void photoAddWaterMarker(final Bitmap bitmap, final IPhotoProcessService.IPhotoServiceListener iPhotoServiceListener) {
        final ?? r1 = new InterfaceC1389740m9x() { // from class: X.0KlZ
            @Override // X.InterfaceC1389740m9x
            public final void onFinish(Bitmap bitmap2) {
                IPhotoProcessService.IPhotoServiceListener iPhotoServiceListener2 = iPhotoServiceListener;
                if (iPhotoServiceListener2 != null) {
                    iPhotoServiceListener2.onWaterMakerAdded(bitmap2);
                    CreativeMonitorExperiment.LJII("add_watermark", new AObjectS107S0000000_12(1));
                }
            }
        };
        C1389750m9y.LIZIZ(new Consumer<Bitmap>() { // from class: X.0KlY
            @Override // androidx.core.util.Consumer
            public final void accept(Bitmap bitmap2) {
                C1389750m9y.LIZ(bitmap, bitmap2, r1);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.services.photo.IPhotoProcessService
    public final void photoAddStoryWaterMarker(final String str, final String str2, final IPhotoProcessService.IPhotoServiceListener iPhotoServiceListener) {
        Task.callInBackground(new Callable() { // from class: X.0KoA
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String str3 = str;
                IPhotoProcessService.IPhotoServiceListener iPhotoServiceListener2 = iPhotoServiceListener;
                String str4 = str2;
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inMutable = true;
                options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                Bitmap bitmapLIZLLL = FileAdapterUtils.LIZLLL(str3, options);
                if (bitmapLIZLLL != null && !bitmapLIZLLL.isRecycled()) {
                    C1395910mJu c1395910mJu = new C1395910mJu(str3, bitmapLIZLLL.getWidth(), bitmapLIZLLL.getHeight());
                    String[] strArrLIZ = c1395910mJu.LIZ(false, C2317371Fga.LJIJI.getCurrentUser());
                    WaterMarkPositionConfig waterMarkPositionConfigLIZIZ = c1395910mJu.LIZIZ();
                    new Canvas(bitmapLIZLLL).drawBitmap(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(strArrLIZ[0]), (bitmapLIZLLL.getWidth() - waterMarkPositionConfigLIZIZ.xOffset) - r10.getWidth(), (bitmapLIZLLL.getHeight() - waterMarkPositionConfigLIZIZ.yOffset) - r10.getHeight(), (Paint) null);
                    if (TextUtils.isEmpty(str4)) {
                        if (iPhotoServiceListener2 != null) {
                            iPhotoServiceListener2.onWaterMakerAdded(bitmapLIZLLL);
                        }
                    } else if (!TextUtils.isEmpty(C1893040zFj.LIZIZ(13, str4, bitmapLIZLLL))) {
                        if (iPhotoServiceListener2 != null) {
                            iPhotoServiceListener2.onSaved(0, null);
                            return null;
                        }
                    } else if (iPhotoServiceListener2 != null) {
                        iPhotoServiceListener2.onSaved(-1, null);
                        return null;
                    }
                } else if (iPhotoServiceListener2 != null) {
                    iPhotoServiceListener2.onSaved(-1, null);
                    return null;
                }
                return null;
            }
        });
    }
}
