package X;

import O.O;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.GlobalProxyLancet;
import com.airbnb.lottie.ImageAssetDelegateOpt;
import com.airbnb.lottie.LottieImageAsset;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;

/* renamed from: X.0fen, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1139780fen implements ImageAssetDelegateOpt {
    public final /* synthetic */ String a;

    @Override // com.airbnb.lottie.ImageAssetDelegateOpt
    public final boolean forbidBitmapCopy() {
        return true;
    }

    public C1139780fen(String str) {
        this.a = str;
    }

    @Override // com.airbnb.lottie.ImageAssetDelegate
    public final Bitmap fetchBitmap(LottieImageAsset lottieImageAsset) {
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = null;
        if (lottieImageAsset != null) {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inScaled = true;
            options.inDensity = UIUtils.getDpi(AppContextManager.INSTANCE.getApplicationContext());
            try {
                new StringBuilder();
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(O.C(this.a, File.separator, lottieImageAsset.getFileName()), options);
                return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.spe.int24.LottieViewEntrance$createImageAssetDelegate$1", "fetbit", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile;
    }
}
