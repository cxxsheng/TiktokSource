package X;

import android.content.Context;
import android.os.Build;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.reflect.Field;
import java.util.ArrayList;
import t.TimonTransmit;

/* renamed from: X.0VKj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C800180VKj {
    public ArrayList LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;

    public final void LIZ(Context context) {
        if (Build.VERSION.SDK_INT <= 23 && !this.LIZIZ) {
            ArrayList arrayList = this.LIZ;
            if (arrayList != null && arrayList.size() > 0) {
                CollectionUtils.clear(this.LIZ);
                return;
            }
            if (this.LIZJ || this.LIZ != null) {
                return;
            }
            TimonTransmit.android_view_View_post(new TextView(context), new Runnable() { // from class: X.0VKk
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                }
            });
            try {
                Thread threadCurrentThread = ThreadMethodProxy.currentThread();
                Field declaredField = Thread.class.getDeclaredField("localValues");
                declaredField.setAccessible(true);
                Object obj = declaredField.get(threadCurrentThread);
                Field declaredField2 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("java.lang.ThreadLocal$Values").getDeclaredField("table");
                declaredField2.setAccessible(true);
                for (Object obj2 : (Object[]) declaredField2.get(obj)) {
                    if (obj2 != null && obj2.getClass().getName().equals("android.view.ViewRootImpl$RunQueue")) {
                        Field declaredField3 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.ViewRootImpl$RunQueue").getDeclaredField("mActions");
                        declaredField3.setAccessible(true);
                        CollectionUtils.clear(declaredField3.get(obj2));
                        this.LIZ = (ArrayList) declaredField3.get(obj2);
                        this.LIZJ = true;
                        return;
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.thr12", "cleruquact5", "java/lang/Exception", ProfileManager.VERSION);
                this.LIZIZ = true;
            }
        }
    }
}
