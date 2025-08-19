package Y;

import X.C441930HEm;
import android.app.Activity;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.awemepushlib.interaction.PushInitializer;
import io.reactivex.functions.Consumer;

/* loaded from: classes3.dex */
public class AConsumerS178S0000000_10 implements Consumer {
    public final int $t;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                accept$1(this, obj);
                break;
            case 2:
                accept$2(this, obj);
                break;
        }
    }

    public AConsumerS178S0000000_10(int i) {
        this.$t = i;
    }

    public static final void accept$1(AConsumerS178S0000000_10 aConsumerS178S0000000_10, Object obj) {
        PushInitializer.LJI(new ARunnableS346S0100000_10((Activity) obj, 14));
    }

    public static final void accept$2(AConsumerS178S0000000_10 aConsumerS178S0000000_10, Object obj) {
        PushInitializer.LJI(new ARunnableS346S0100000_10((Activity) obj, 10));
    }

    public static final void accept$0(AConsumerS178S0000000_10 aConsumerS178S0000000_10, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            C441930HEm c441930HEm = C441930HEm.LIZ;
            if (c441930HEm != null && C441930HEm.LIZIZ) {
                try {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(applicationContext, c441930HEm);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.sd.ac.pla.onekey.DefaultDataSubscriptionReceiver", "unr1", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            C441930HEm.LIZIZ = false;
            return;
        }
        C441930HEm.LIZ(AppContextManager.INSTANCE.getApplicationContext());
    }
}
