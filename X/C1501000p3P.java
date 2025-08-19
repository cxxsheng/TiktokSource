package X;

import com.GlobalProxyLancet;
import com.ss.android.agilelogger.ALog;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0p3P, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1501000p3P {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZLLL(String str) {
        StringBuilder sb = new StringBuilder("HybridLogger");
        if (!StringsKt__StringsKt.isBlank(str)) {
            sb.append("_");
            sb.append(str);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "builder.toString()");
        return string;
    }

    public static String LIZJ(String str, Map map) {
        if (map != null && !map.isEmpty()) {
            StringBuffer stringBuffer = new StringBuffer(str);
            if (map != null && !map.isEmpty()) {
                stringBuffer.append("|xParam:");
                stringBuffer.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(map)));
            }
            String string = stringBuffer.toString();
            Intrinsics.checkNotNullExpressionValue(string, "builder.toString()");
            return string;
        }
        return str;
    }

    public static void LIZ(String moduleTag, String msg, Map map) {
        Intrinsics.checkNotNullParameter(moduleTag, "moduleTag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALog.d(LIZLLL(moduleTag), LIZJ(msg, map));
    }

    public static void LIZIZ(String moduleTag, String msg, Map map) {
        Intrinsics.checkNotNullParameter(moduleTag, "moduleTag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALog.e(LIZLLL(moduleTag), LIZJ(msg, map));
    }

    public static void LJ(String moduleTag, String msg, Map map) {
        Intrinsics.checkNotNullParameter(moduleTag, "moduleTag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALog.i(LIZLLL(moduleTag), LIZJ(msg, map));
    }

    public static void LJFF(String moduleTag, String msg, Map map) {
        Intrinsics.checkNotNullParameter(moduleTag, "moduleTag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALog.w(LIZLLL(moduleTag), LIZJ(msg, map));
    }
}
