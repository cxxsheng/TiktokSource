package X;

import android.content.SharedPreferences;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* renamed from: X.0I57, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0I57 {
    public final ReentrantReadWriteLock LIZ = new ReentrantReadWriteLock();
    public final SharedPreferences LIZIZ;
    public final SharedPreferences.Editor LIZJ;

    public C0I57(C0HQW c0hqw) {
        SharedPreferences sharedPreferences = c0hqw.LJI;
        this.LIZIZ = sharedPreferences;
        this.LIZJ = sharedPreferences.edit();
    }

    public final void LIZ(String str) {
        this.LIZ.writeLock().lock();
        try {
            try {
                this.LIZJ.putString("kite_settings", str).apply();
                C0HQY.LIZ("[cache] ", "key: kite_settings cache success~~");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.kite_device.ca.cac15", "udis3ca", "java/lang/Exception", ProfileManager.VERSION);
                C0HQY.LIZJ("[cache] ", e);
            }
        } finally {
            this.LIZ.writeLock().unlock();
        }
    }
}
