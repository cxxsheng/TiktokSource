package Y;

import X.C18Y0;
import X.C21331618Tf;
import X.C21380918f6;
import X.C565940M1l;
import X.InterfaceC21381318fA;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.TimingHandler;
import com.ss.android.ad.splash.core.event.SplashMonitorEventManager;
import com.ss.android.excitingvideo.model.VideoAd;
import com.ss.android.excitingvideo.monitor.ExcitingSdkMonitorUtils;
import java.io.File;
import kotlin.Lazy;
import kotlin.io.FilesKt__FileReadWriteKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes40.dex */
public class ARunnableS17S2100000_44 implements Runnable {
    public final int $t;
    public Object l2;
    public String s0;
    public String s1;

    public static final void run$1(ARunnableS17S2100000_44 aRunnableS17S2100000_44) throws JSONException {
        ExcitingSdkMonitorUtils.monitorUserIndicator((VideoAd) aRunnableS17S2100000_44.l2, aRunnableS17S2100000_44.s0, aRunnableS17S2100000_44.s1);
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$0(ARunnableS17S2100000_44 aRunnableS17S2100000_44) {
        C18Y0 it = (C18Y0) aRunnableS17S2100000_44.l2;
        String str = aRunnableS17S2100000_44.s0;
        String str2 = aRunnableS17S2100000_44.s1;
        Intrinsics.checkNotNullParameter(it, "$it");
        it.storeString(str, str2);
    }

    public static final void run$2(ARunnableS17S2100000_44 aRunnableS17S2100000_44) {
        byte[] bytes;
        C21380918f6 this$0 = (C21380918f6) aRunnableS17S2100000_44.l2;
        String str = aRunnableS17S2100000_44.s0;
        String templateUrl = aRunnableS17S2100000_44.s1;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(templateUrl, "$templateUrl");
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            TimingHandler.ExtraTimingInfo extraTimingInfo = this$0.LIZIZ;
            if (extraTimingInfo != null) {
                extraTimingInfo.mPrepareTemplateStart = jCurrentTimeMillis;
            }
            File file = new File(str);
            if (file.exists() && (bytes = FilesKt__FileReadWriteKt.readBytes(file)) != null) {
                Lazy<SplashMonitorEventManager> lazy = SplashMonitorEventManager.LJ;
                C21331618Tf.LIZ().getClass();
                SplashMonitorEventManager.LIZJ(0, jCurrentTimeMillis);
                TimingHandler.ExtraTimingInfo extraTimingInfo2 = this$0.LIZIZ;
                if (extraTimingInfo2 != null) {
                    extraTimingInfo2.mPrepareTemplateEnd = System.currentTimeMillis();
                }
                C565940M1l.LIZIZ(new ARunnableS44S1200000_44(this$0, bytes, templateUrl, 3));
                return;
            }
            InterfaceC21381318fA interfaceC21381318fA = this$0.LJ;
            if (interfaceC21381318fA != null) {
                interfaceC21381318fA.onFail("preload failed, templateFile not exists");
            }
            Lazy<SplashMonitorEventManager> lazy2 = SplashMonitorEventManager.LJ;
            C21331618Tf.LIZ().getClass();
            SplashMonitorEventManager.LIZJ(1, 0L);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.co.inn27.SplashLynxManager", "preloadTemplateResource$lambda$4", "java/lang/Exception", ProfileManager.VERSION);
            InterfaceC21381318fA interfaceC21381318fA2 = this$0.LJ;
            if (interfaceC21381318fA2 != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("preload failed, ");
                sb.append(e);
                interfaceC21381318fA2.onFail(StringBuilderCache.release(sb));
            }
            Lazy<SplashMonitorEventManager> lazy3 = SplashMonitorEventManager.LJ;
            C21331618Tf.LIZ().getClass();
            SplashMonitorEventManager.LIZJ(2, 0L);
        }
    }

    public ARunnableS17S2100000_44(Object obj, String str, String str2, int i) {
        this.$t = i;
        this.l2 = obj;
        this.s0 = str;
        this.s1 = str2;
    }
}
