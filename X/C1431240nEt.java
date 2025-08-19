package X;

import android.net.Uri;
import com.bytedance.android.live.broadcastgame.api.openplatform.PluginType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Locale;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0nEt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1431240nEt {
    public static PluginType LIZIZ(Integer num) {
        if (num == null) {
            return null;
        }
        for (PluginType pluginType : PluginType.values()) {
            if (pluginType.getValue() == num.intValue()) {
                return pluginType;
            }
        }
        return null;
    }

    public static String LIZJ(PluginType pluginType) {
        Intrinsics.checkNotNullParameter(pluginType, "<this>");
        String strName = pluginType.name();
        Locale ROOT = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
        String lowerCase = strName.toLowerCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    public static PluginType LIZ(String schema) {
        Object objCreateFailure;
        Object objCreateFailure2;
        Intrinsics.checkNotNullParameter(schema, "schema");
        Object obj = null;
        try {
            String queryParameter = Uri.parse(schema).getQueryParameter("tech_type");
            if (queryParameter != null) {
                objCreateFailure = Integer.valueOf(Integer.parseInt(queryParameter));
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.bro2.api.o.plu14", "gbsch", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Integer num = (Integer) objCreateFailure;
        try {
            objCreateFailure2 = Uri.parse(schema).getHost();
            Result.m1866constructorimpl(objCreateFailure2);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.l.bro2.api.o.plu14", "gbsch", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure2 = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure2);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure2)) {
            obj = objCreateFailure2;
        }
        String str = (String) obj;
        PluginType pluginTypeLIZIZ = LIZIZ(num);
        if (pluginTypeLIZIZ == null) {
            if (StringsKt__StringsJVMKt.equals("microapp", str, true)) {
                return PluginType.MINI_APP;
            }
            if (C1431250nEu.LIZ(schema)) {
                return PluginType.LYNX;
            }
        }
        return pluginTypeLIZIZ;
    }
}
