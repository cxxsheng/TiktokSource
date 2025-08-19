package X;

import android.graphics.RecordingCanvas;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;

/* renamed from: X.04Xs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1156904Xs {
    public static void LIZ(int i) {
        if (Build.VERSION.SDK_INT >= 29) {
            try {
                Field declaredField = RecordingCanvas.class.getDeclaredField("sPool");
                declaredField.setAccessible(true);
                Object obj = declaredField.get(null);
                Field declaredField2 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.util.Pools$SimplePool").getDeclaredField("mPool");
                declaredField2.setAccessible(true);
                Object[] objArr = (Object[]) declaredField2.get(obj);
                if (objArr.length >= i) {
                    ALogger.d("RecordingCanvasOpt", "expandPoolNum return");
                    return;
                }
                Field declaredField3 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.util.Pools$SynchronizedPool").getDeclaredField("mLock");
                declaredField3.setAccessible(true);
                synchronized (declaredField3.get(obj)) {
                    Object[] objArr2 = new Object[i];
                    for (int i2 = 0; i2 < objArr.length; i2++) {
                        objArr2[i2] = objArr[i2];
                    }
                    declaredField2.set(obj, objArr2);
                }
                ALogger.i("RecordingCanvasOpt", "expandPoolNum success " + ((Object[]) declaredField2.get(obj)).length);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ut.rec60", "exp2poonum1", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.i("RecordingCanvasOpt", "fail " + e.getStackTrace());
            }
        }
    }
}
