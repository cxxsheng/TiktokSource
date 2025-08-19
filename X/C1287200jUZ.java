package X;

import android.app.Application;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.0jUZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1287200jUZ {
    public static final StringBuilder LJI = new StringBuilder();
    public final Set<Integer> LIZ = LIZ();
    public final Set<Integer> LIZIZ = LIZ();
    public final Set<Integer> LIZJ = new HashSet();
    public final int LIZLLL = 30;
    public final int LJ = 450;
    public final TransmitHandler LJFF;

    public C1287200jUZ() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "MethodKeyStorageUtils_<init>_handler");
        this.LJFF = transmitHandler;
    }

    public static Set LIZ() {
        String string;
        HashSet hashSet = new HashSet();
        Application application = C1284350jPy.LIZIZ;
        if (application == null) {
            string = "";
        } else {
            C1287240jUd.LIZ(application);
            string = C1287240jUd.LIZ.getString("evil_method_SPUtils_key", null);
        }
        if (string == null) {
            return hashSet;
        }
        String[] strArrSplit = string.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
        try {
            for (String str : strArrSplit) {
                hashSet.add(Integer.valueOf(str));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.blo.tra2.MethodKeyStorageUtils", "getMethodKeysFromSP", "java/lang/Exception", ProfileManager.VERSION);
        }
        return hashSet;
    }
}
