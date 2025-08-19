package Y;

import X.C1002310c54;
import X.C1267950izW;
import X.C532070Kn4;
import android.content.Context;
import android.webkit.URLUtil;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.monitor.SharkMobHelper;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment.MPFHomePageControllerComponent;
import java.io.File;
import java.util.concurrent.Callable;
import kotlin.Unit;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public class ACallableS11S1100000_20 implements Callable {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            default:
                return null;
        }
    }

    public static final Object call$1(ACallableS11S1100000_20 aCallableS11S1100000_20) throws Throwable {
        ((MPFHomePageControllerComponent) aCallableS11S1100000_20.l1).LLII(aCallableS11S1100000_20.s0);
        return Unit.INSTANCE;
    }

    public static final Object call$0(ACallableS11S1100000_20 aCallableS11S1100000_20) {
        String str = aCallableS11S1100000_20.s0;
        JSONObject jSONObject = (JSONObject) aCallableS11S1100000_20.l1;
        JSONObject jSONObject2 = SharkMobHelper.LIZJ;
        if (jSONObject == null) {
            jSONObject = jSONObject2;
        }
        C1002310c54.LIZLLL(str, jSONObject);
        return Unit.INSTANCE;
    }

    public static final Object call$2(ACallableS11S1100000_20 aCallableS11S1100000_20) {
        Context context = (Context) aCallableS11S1100000_20.l1;
        String str = aCallableS11S1100000_20.s0;
        boolean zLIZ = false;
        if (context != null) {
            try {
                String string = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context).toString();
                String strGuessFileName = URLUtil.guessFileName(str, null, null);
                String absolutePath = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(context), strGuessFileName).getAbsolutePath();
                zLIZ = C1267950izW.LIZ(context.getApplicationContext(), str, string, string, strGuessFileName);
                if (zLIZ) {
                    zLIZ = C532070Kn4.LIZ(context, absolutePath, strGuessFileName, "image");
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.new3.ui.we.SSWebSettings$1$1", "lambda$saveImage$1", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return Boolean.valueOf(zLIZ);
    }

    public ACallableS11S1100000_20(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }
}
