package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.openplatform.api.utils.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.net.URLDecoder;
import java.util.LinkedHashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0oEz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1469740oEz {
    public static JSONObject LIZIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            Intrinsics.checkNotNull(str);
            return new JSONObject(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.o.api.ut.sch9", "pajob", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static String LIZJ(JSONObject jSONObject) {
        if (jSONObject == null) {
            return "";
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return StringsKt__StringsJVMKt.replace$default(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "\\/", "/", false, 4, (Object) null);
    }

    @JvmStatic
    public static SchemaInfo LIZ(String str) {
        if (str != null && str.length() != 0) {
            C651402Zh<String, SchemaInfo> c651402Zh = SchemaInfo.LJIIZILJ;
            SchemaInfo schemaInfoLIZJ = c651402Zh.get(str);
            if (schemaInfoLIZJ == null) {
                synchronized (c651402Zh) {
                    schemaInfoLIZJ = c651402Zh.get(str);
                    if (schemaInfoLIZJ != null || (schemaInfoLIZJ = new C1469690oEu(str).LIZJ()) != null) {
                        c651402Zh.put(str, schemaInfoLIZJ);
                    }
                }
            }
            return schemaInfoLIZJ;
        }
        return null;
    }

    public static LinkedHashMap LIZLLL(String str) {
        boolean z;
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return null;
        }
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (String str2 : new Regex("&").split(str, 0)) {
                Intrinsics.checkNotNullExpressionValue(str2, "next(...)");
                String str3 = str2;
                int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str3, "=", 0, false, 6, (Object) null);
                if (iIndexOf$default >= 0) {
                    String strSubstring = str3.substring(0, iIndexOf$default);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    String strDecode = URLDecoder.decode(strSubstring, "UTF-8");
                    String strSubstring2 = str3.substring(iIndexOf$default + 1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                    linkedHashMap.put(strDecode, URLDecoder.decode(strSubstring2, "UTF-8"));
                } else {
                    linkedHashMap.put(URLDecoder.decode(str3, "UTF-8"), "");
                }
            }
            return linkedHashMap;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.o.api.ut.sch9", "tparma", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }
}
