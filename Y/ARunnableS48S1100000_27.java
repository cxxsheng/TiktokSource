package Y;

import X.C1241680iJ9;
import X.C1259950imc;
import X.C1269870j2c;
import X.C1269970j2m;
import X.C997103oM;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.libcore.datastore.RecordFileRes;
import com.bytedance.libcore.network.IFileApi;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Request;

/* loaded from: classes21.dex */
public class ARunnableS48S1100000_27 implements Runnable {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$0(ARunnableS48S1100000_27 aRunnableS48S1100000_27) {
        String str = aRunnableS48S1100000_27.s0;
        File traceFile = (File) aRunnableS48S1100000_27.l1;
        Intrinsics.checkNotNullParameter(traceFile, "$traceFile");
        IFileApi.LIZ.getClass();
        RecordFileRes recordFileResLIZIZ = IFileApi.Companion.LIZIZ(8, str, "", false);
        if (recordFileResLIZIZ != null && recordFileResLIZIZ.getCode() == 200) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(traceFile);
        }
    }

    public static final void run$1(ARunnableS48S1100000_27 aRunnableS48S1100000_27) {
        String str = aRunnableS48S1100000_27.s0;
        Context context = (Context) aRunnableS48S1100000_27.l1;
        if (C1241680iJ9.LIZIZ) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            C1259950imc c1259950imc = C997103oM.LIZ;
            c1259950imc.LJ(jCurrentTimeMillis - c1259950imc.LJIIIIZZ, "feed_boot_to_ok_pre_connection");
            c1259950imc.LIZLLL("feed_ok_pre_connection_duration", false);
            ApmContext.setContext(context);
            Request.Builder builder = new Request.Builder();
            builder.url(str);
            try {
                C1269970j2m.LIZIZ(context).newCall(builder.build()).execute();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ne.ok.pre52.con74", "lam96", "java/lang/Throwable", ProfileManager.VERSION);
            }
            Object obj = C1269870j2c.LIZJ;
            synchronized (obj) {
                C1269870j2c.LIZ = true;
                obj.notifyAll();
            }
            C997103oM.LIZ.LJI("feed_ok_pre_connection_duration", false);
        }
    }

    public ARunnableS48S1100000_27(String str, Object obj, int i) {
        this.$t = i;
        this.s0 = str;
        this.l1 = obj;
    }
}
