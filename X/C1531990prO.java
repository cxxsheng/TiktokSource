package X;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.android.base.runtime.depend.IHostContextDepend;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.ToolUtils;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0prO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1531990prO {
    public static final /* synthetic */ int LIZ = 0;

    static {
        ToolUtils.isMiui();
    }

    public static String LIZIZ() {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("snssdk");
        IHostContextDepend iHostContextDepend = C1544500qBZ.LIZLLL;
        if (iHostContextDepend != null) {
            numValueOf = Integer.valueOf(iHostContextDepend.getAppId());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        return StringBuilderCache.release(sb);
    }

    public static boolean LIZJ(String str) {
        if (str == null || StringUtils.isEmpty(str)) {
            return false;
        }
        if (!StringsKt__StringsJVMKt.startsWith(str, "http://", true) && !StringsKt__StringsJVMKt.startsWith(str, "https://", true)) {
            return false;
        }
        return true;
    }

    public static String LIZLLL(String str, String str2) {
        boolean z;
        boolean z2;
        String url = str2;
        boolean z3 = false;
        if (url != null && url.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            if (!Intrinsics.areEqual("sslocal", str) && !Intrinsics.areEqual("localsdk", str)) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2) {
                Intrinsics.checkNotNullParameter(url, "url");
                if (!StringUtils.isEmpty(url)) {
                    try {
                        String scheme = Uri.parse(url).getScheme();
                        String strLIZIZ = LIZIZ();
                        if (Intrinsics.areEqual("sslocal", scheme) || Intrinsics.areEqual("localsdk", scheme)) {
                            z3 = true;
                        }
                        if (z3) {
                            if (scheme == null) {
                                scheme = "";
                            }
                            url = StringsKt__StringsJVMKt.replace$default(url, scheme, strLIZIZ, false, 4, (Object) null);
                            return url;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.sif.ut.SifWebViewUtils", "trcon1sch", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            }
        }
        return url;
    }

    public static JSONObject LIZ(long j, String str, String downloadUrl, String str2, String str3) throws JSONException {
        Intrinsics.checkNotNullParameter(downloadUrl, "downloadUrl");
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject.put("label", "browser");
            jSONObject2.put("pageUrl", downloadUrl);
            if (!TextUtils.isEmpty(str2)) {
                jSONObject2.put("referer_url", str2);
            }
            if (!TextUtils.isEmpty(str2) && !Intrinsics.areEqual(str2, str3)) {
                jSONObject2.put("init_url", str3);
            }
            jSONObject2.put("ad_id", j);
            if (!TextUtils.isEmpty(str)) {
                jSONObject2.put("log_extra", str);
            }
            if (j <= 0) {
                jSONObject2.put("in_white_list", 1);
            }
            jSONObject.put("ext_json", jSONObject2);
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sif.ut.SifWebViewUtils", "gewevdowed", "java/lang/Exception", ProfileManager.VERSION);
            return jSONObject;
        }
    }
}
