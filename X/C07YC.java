package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07YC, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07YC {
    public static final Boolean LIZ = new SettingKey<Boolean>() { // from class: X.07YG
        {
            Boolean bool = Boolean.TRUE;
        }
    }.getValue();

    @JvmStatic
    public static final boolean LIZ() {
        Boolean boolLJI;
        C07YE value = C07YD.LIZ.getValue();
        if (value != null && (boolLJI = value.LJI()) != null) {
            return boolLJI.booleanValue();
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZIZ() {
        C07YE value;
        Boolean boolLIZIZ;
        if (!LIZ() || (value = C07YD.LIZ.getValue()) == null || (boolLIZIZ = value.LIZIZ()) == null || !boolLIZIZ.booleanValue()) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LIZJ() {
        C07YE value;
        Boolean boolLIZJ;
        if (!LIZ() || (value = C07YD.LIZ.getValue()) == null || (boolLIZJ = value.LIZJ()) == null || !boolLIZJ.booleanValue()) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LIZLLL() {
        C07YE value;
        Boolean boolLIZLLL;
        if (!LIZ() || (value = C07YD.LIZ.getValue()) == null || (boolLIZLLL = value.LIZLLL()) == null || !boolLIZLLL.booleanValue()) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJ() {
        Boolean boolLJFF;
        C07YE value = C07YD.LIZ.getValue();
        if (value != null && (boolLJFF = value.LJFF()) != null) {
            return boolLJFF.booleanValue();
        }
        return false;
    }

    @JvmStatic
    public static final String LJI(Integer num) {
        boolean z;
        String strSubstring;
        StringBuilder sb = new StringBuilder();
        try {
            Iterator it = ArrayIteratorKt.iterator(ThreadMethodProxy.currentThread().getStackTrace());
            while (it.hasNext()) {
                StackTraceElement stackTraceElement = (StackTraceElement) it.next();
                sb.append(stackTraceElement.getClassName());
                sb.append(".");
                sb.append(stackTraceElement.getMethodName());
                sb.append("(");
                sb.append(stackTraceElement.getFileName());
                sb.append(Constants.COLON_SEPARATOR);
                sb.append(stackTraceElement.getLineNumber());
                sb.append(")\n");
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.r.api.mes3.uti.msg15", "gcur1thsta4i", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("CardTraceParamsBuilder", e);
        }
        if (num != null) {
            if (sb.length() > num.intValue()) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                num = null;
            }
            if (num != null && (strSubstring = sb.substring(0, num.intValue())) != null) {
                return strSubstring;
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @JvmStatic
    public static final String LJFF(InterfaceC1591810rPs interfaceC1591810rPs, DataCenter dataCenter) {
        Map<String, String> mapIb;
        if (interfaceC1591810rPs != null && (mapIb = interfaceC1591810rPs.ib()) != null) {
            Object obj = null;
            if (!mapIb.isEmpty()) {
                StringBuilder sb = new StringBuilder();
                for (Map.Entry<String, String> entry : mapIb.entrySet()) {
                    sb.append(entry.getKey());
                    sb.append("=");
                    sb.append(entry.getValue());
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("is_portrait=");
                if (dataCenter != null) {
                    obj = dataCenter.get("data_is_portrait", (String) Boolean.TRUE);
                }
                sb2.append(obj);
                sb.append(StringBuilderCache.release(sb2));
                String string = sb.toString();
                if (string != null) {
                    return string;
                }
            }
        }
        return "null";
    }
}
