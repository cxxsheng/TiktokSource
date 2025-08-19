package Y;

import X.C18WR;
import X.C18WZ;
import android.R;
import android.content.res.TypedArray;
import android.view.ContextThemeWrapper;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ad.splash.utils.SplashAdLogger;
import com.ss.android.ugc.aweme.main.MainActivity;
import kotlin.jvm.internal.AFLambdaS403S0000000_44;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public class ARunnableS166S0000000_44 implements Runnable {
    public final int $t;

    public static final void run$3(ARunnableS166S0000000_44 aRunnableS166S0000000_44) {
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                AFLambdaS403S0000000_44.lambda$semisugar$invoke$lambda$1$0$0();
                break;
            case 1:
                MainActivity.lambda$logColdStartForJingxuan$10();
                break;
            case 2:
                MainActivity.lambda$logColdStartForJingxuan$11();
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
            case 5:
                run$5(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public ARunnableS166S0000000_44(int i) {
        this.$t = i;
    }

    public static final void run$5(ARunnableS166S0000000_44 aRunnableS166S0000000_44) {
        try {
            if (C18WZ.LJIIIZ != 0) {
                TypedArray typedArrayObtainStyledAttributes = new ContextThemeWrapper(C18WZ.LJII, C18WZ.LJIIIZ).getTheme().obtainStyledAttributes(new int[]{R.attr.windowBackground});
                C18WZ.LJJIJ = typedArrayObtainStyledAttributes.getDrawable(0);
                typedArrayObtainStyledAttributes.recycle();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.ad.spl.co.spl6", "lam25spthe5", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static final void run$4(ARunnableS166S0000000_44 aRunnableS166S0000000_44) {
        try {
            SplashAdLogger.DEFAULT.aLogW("SplashAdManagerImpl", "清理了广告数据", 0L);
            JSONArray jSONArray = new JSONArray();
            C18WR c18wrLJII = C18WR.LJII();
            c18wrLJII.LJIILLIIL(jSONArray.toString());
            c18wrLJII.LIZ.storeString("splash_ad_first_show_data", jSONArray.toString());
            c18wrLJII.LIZIZ = new JSONObject();
            c18wrLJII.LJIJ(null);
            c18wrLJII.LJIJ(null);
            c18wrLJII.LIZ.storeString("splash_ad_extra_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(c18wrLJII.LIZIZ));
            c18wrLJII.LIZJ();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.ad.spl.co.spl6", "lam19spaddat8", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            SplashAdLogger.DEFAULT.aLogW("SplashAdManagerImpl", "崩溃兜底中出现了二次崩溃", 0L);
        }
    }
}
