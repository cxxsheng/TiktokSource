package X;

import android.content.Intent;
import android.content.pm.ServiceInfo;
import android.os.IBinder;
import android.os.Message;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.platform.horae.common.Logger;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.camera.sdk.BuildConfig;
import java.lang.reflect.Field;

/* renamed from: X.02aA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C654302aA {
    public static Field LJI;
    public static Field LJII;
    public static Field LJIIIIZZ;
    public static Field LJIIIZ;
    public static Field LJIIJ;
    public static Field LJIIJJI;
    public static Field LJIIL;
    public final String LIZ;
    public final int LIZIZ;
    public final long LIZJ;
    public final String LIZLLL;
    public final String LJ = ThreadMethodProxy.currentThread().getName();
    public final int LJFF;

    public final String toString() {
        String strRelease;
        int i = this.LJFF;
        if (i == 0) {
            strRelease = "Not_Followed";
        } else if (i == 9527) {
            strRelease = "System";
        } else if (i == 9528) {
            strRelease = "Schedule";
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Error:");
            sb.append(this.LJFF);
            strRelease = StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("ServiceFollowBean{mServiceName='");
        sb2.append(this.LIZ);
        sb2.append('\'');
        sb2.append(", mWhat=");
        sb2.append(this.LIZIZ);
        sb2.append(", mTimeStamp=");
        sb2.append(this.LIZJ);
        sb2.append(", mToken='");
        sb2.append(this.LIZLLL);
        sb2.append('\'');
        sb2.append(", mThreadName='");
        sb2.append(this.LJ);
        sb2.append('\'');
        sb2.append(", mHandleFlag=");
        sb2.append(strRelease);
        sb2.append('}');
        return StringBuilderCache.release(sb2);
    }

    public static C654302aA LIZ(Message message) {
        String str;
        try {
            switch (message.what) {
                case 113:
                    Object obj = message.obj;
                    if (LJIIL == null) {
                        LJIIL = C02T7.LIZ(obj.getClass(), "intent");
                    }
                    Intent intent = (Intent) LJIIL.get(obj);
                    if (intent != null) {
                        intent.getComponent().getClassName();
                        Logger.LIZ();
                        return new C654302aA(message.what, 0, System.currentTimeMillis(), intent.getComponent().getClassName(), "null");
                    }
                    break;
                case 114:
                    if (LJI == null) {
                        LJI = C02T7.LIZ(message.obj.getClass(), "info");
                    }
                    if (LJII == null) {
                        LJII = C02T7.LIZ(message.obj.getClass(), "token");
                    }
                    ServiceInfo serviceInfo = (ServiceInfo) LJI.get(message.obj);
                    if (serviceInfo != null) {
                        str = serviceInfo.name;
                    } else {
                        str = null;
                    }
                    String string = LJII.get(message.obj).toString();
                    return new C654302aA(message.what, message.arg2, System.currentTimeMillis(), str, string);
                case 115:
                    if (LJIIIIZZ == null) {
                        LJIIIIZZ = C02T7.LIZ(message.obj.getClass(), "token");
                    }
                    IBinder iBinder = (IBinder) LJIIIIZZ.get(message.obj);
                    if (iBinder != null) {
                        String strLIZIZ = C653102Zy.b.LIZIZ(iBinder);
                        return new C654302aA(message.what, message.arg2, System.currentTimeMillis(), strLIZIZ, iBinder.toString());
                    }
                    break;
                case 116:
                    String strLIZIZ2 = C653102Zy.b.LIZIZ((IBinder) message.obj);
                    return new C654302aA(message.what, message.arg2, System.currentTimeMillis(), strLIZIZ2, message.obj.toString());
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
                    if (LJIIIZ == null) {
                        LJIIIZ = C02T7.LIZ(message.obj.getClass(), "token");
                    }
                    IBinder iBinder2 = (IBinder) LJIIIZ.get(message.obj);
                    if (iBinder2 != null) {
                        String strLIZIZ3 = C653102Zy.b.LIZIZ(iBinder2);
                        return new C654302aA(message.what, message.arg2, System.currentTimeMillis(), strLIZIZ3, iBinder2.toString());
                    }
                    break;
                case 122:
                    if (LJIIJ == null) {
                        LJIIJ = C02T7.LIZ(message.obj.getClass(), "token");
                    }
                    IBinder iBinder3 = (IBinder) LJIIJ.get(message.obj);
                    if (iBinder3 != null) {
                        String strLIZIZ4 = C653102Zy.b.LIZIZ(iBinder3);
                        return new C654302aA(message.what, message.arg2, System.currentTimeMillis(), strLIZIZ4, iBinder3.toString());
                    }
                    break;
                case 123:
                    if (LJIIJJI == null) {
                        LJIIJJI = C02T7.LIZ(message.obj.getClass(), "token");
                    }
                    IBinder iBinder4 = (IBinder) LJIIJJI.get(message.obj);
                    if (iBinder4 != null) {
                        String strLIZIZ5 = C653102Zy.b.LIZIZ(iBinder4);
                        return new C654302aA(message.what, message.arg2, System.currentTimeMillis(), strLIZIZ5, iBinder4.toString());
                    }
                    break;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pla.horae.java_impl.ServiceFollowBean", "fetchServiceName", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return new C654302aA(message.what, message.arg2, System.currentTimeMillis(), "unknow", "unknow");
    }

    public C654302aA(int i, int i2, long j, String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = j;
        this.LIZLLL = str2;
        this.LJFF = i2;
    }
}
