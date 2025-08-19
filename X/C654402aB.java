package X;

import android.content.pm.ServiceInfo;
import android.os.IBinder;
import android.os.Message;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.camera.sdk.BuildConfig;
import java.lang.reflect.Field;

/* renamed from: X.02aB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C654402aB {
    public static Field LJFF;
    public static Field LJI;
    public static Field LJII;
    public static Field LJIIIIZZ;
    public static Field LJIIIZ;
    public static Field LJIIJ;
    public final String LIZ;
    public final int LIZIZ;
    public final long LIZJ;
    public final String LIZLLL;
    public final String LJ = ThreadMethodProxy.currentThread().getName();

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ServiceFollowBean{mServiceName='");
        sb.append(this.LIZ);
        sb.append('\'');
        sb.append(", mWhat=");
        sb.append(this.LIZIZ);
        sb.append(", mTimeStamp=");
        sb.append(this.LIZJ);
        sb.append(", mToken='");
        sb.append(this.LIZLLL);
        sb.append('\'');
        sb.append(", mThreadName='");
        sb.append(this.LJ);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public static C654402aB LIZ(Message message) {
        String str;
        try {
            switch (message.what) {
                case 114:
                    if (LJFF == null) {
                        LJFF = C625102Pe.LIZ(message.obj.getClass(), "info");
                    }
                    if (LJI == null) {
                        LJI = C625102Pe.LIZ(message.obj.getClass(), "token");
                    }
                    ServiceInfo serviceInfo = (ServiceInfo) LJFF.get(message.obj);
                    if (serviceInfo != null) {
                        str = serviceInfo.name;
                    } else {
                        str = null;
                    }
                    return new C654402aB(str, message.what, System.currentTimeMillis(), LJI.get(message.obj).toString());
                case 115:
                    if (LJII == null) {
                        LJII = C625102Pe.LIZ(message.obj.getClass(), "token");
                    }
                    IBinder iBinder = (IBinder) LJII.get(message.obj);
                    if (iBinder != null) {
                        return new C654402aB(C653002Zx.b.LIZ(iBinder), message.what, System.currentTimeMillis(), iBinder.toString());
                    }
                    break;
                case 116:
                    return new C654402aB(C653002Zx.b.LIZ((IBinder) message.obj), message.what, System.currentTimeMillis(), message.obj.toString());
                case 117:
                case 118:
                case 119:
                case 120:
                default:
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("message.what = ");
                    sb.append(message.what);
                    sb.append(" is not excepted!");
                    throw new IllegalArgumentException(StringBuilderCache.release(sb));
                case BuildConfig.VERSION_CODE /* 121 */:
                    if (LJIIIIZZ == null) {
                        LJIIIIZZ = C625102Pe.LIZ(message.obj.getClass(), "token");
                    }
                    IBinder iBinder2 = (IBinder) LJIIIIZZ.get(message.obj);
                    if (iBinder2 != null) {
                        return new C654402aB(C653002Zx.b.LIZ(iBinder2), message.what, System.currentTimeMillis(), iBinder2.toString());
                    }
                    break;
                case 122:
                    if (LJIIIZ == null) {
                        LJIIIZ = C625102Pe.LIZ(message.obj.getClass(), "token");
                    }
                    IBinder iBinder3 = (IBinder) LJIIIZ.get(message.obj);
                    if (iBinder3 != null) {
                        return new C654402aB(C653002Zx.b.LIZ(iBinder3), message.what, System.currentTimeMillis(), iBinder3.toString());
                    }
                    break;
                case 123:
                    if (LJIIJ == null) {
                        LJIIJ = C625102Pe.LIZ(message.obj.getClass(), "token");
                    }
                    IBinder iBinder4 = (IBinder) LJIIJ.get(message.obj);
                    if (iBinder4 != null) {
                        return new C654402aB(C653002Zx.b.LIZ(iBinder4), message.what, System.currentTimeMillis(), iBinder4.toString());
                    }
                    break;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.mon.collector.se.ServiceFollowBean", "fetchServiceName", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return new C654402aB("unknow", message.what, System.currentTimeMillis(), "unknow");
    }

    public C654402aB(String str, int i, long j, String str2) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = j;
        this.LIZLLL = str2;
    }
}
