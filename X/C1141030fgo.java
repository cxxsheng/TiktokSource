package X;

import O.O;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.GlobalProxyLancet;
import com.airbnb.lottie.ImageAssetDelegate;
import com.airbnb.lottie.LottieImageAsset;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.specact.pendant.view.LottiePendant;
import java.io.File;

/* renamed from: X.0fgo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1141030fgo implements ImageAssetDelegate {
    public final /* synthetic */ String a;
    public final /* synthetic */ LottiePendant b;

    @Override // com.airbnb.lottie.ImageAssetDelegate
    public final Bitmap fetchBitmap(LottieImageAsset lottieImageAsset) {
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = null;
        if (lottieImageAsset != null) {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inScaled = true;
            options.inDensity = BalanceExecutionNormalLow.ID;
            try {
                new StringBuilder();
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(O.C(this.a, File.separator, lottieImageAsset.getFileName()), options);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.spe.pen1.v.LottiePendant$createDelegate$1", "fetbit", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.logException(e);
            }
            if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile == null) {
                CrashlyticsWrapper.log("newpendant", O.C("bitmap加载出现了问题 called with: asset = [", lottieImageAsset.getFileName(), "]  imageDirPath=[", this.a, ']'));
                this.b.LJI();
            }
        }
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile;
    }

    public C1141030fgo(String str, LottiePendant lottiePendant) {
        this.a = str;
        this.b = lottiePendant;
    }
}
