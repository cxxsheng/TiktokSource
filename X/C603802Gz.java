package X;

import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.utils.ExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.02Gz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C603802Gz {
    public String LIZ;
    public final Map<String, String> LIZIZ = new LinkedHashMap();
    public final String LIZJ = "UTF-8";

    public final String toString() {
        return LIZIZ();
    }

    public final String LIZIZ() {
        Map<String, String> map = this.LIZIZ;
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
            arrayList.add(new C2376871HuM((String) entry.getKey(), (String) entry.getValue()));
        }
        if (arrayList.isEmpty()) {
            String str = this.LIZ;
            if (str == null) {
                return "";
            }
            return str;
        }
        String strLIZIZ = C603502Gw.LIZIZ(arrayList, this.LIZJ);
        String str2 = this.LIZ;
        if (str2 != null) {
            Intrinsics.checkNotNull(str2);
            if (str2.length() != 0) {
                String str3 = this.LIZ;
                Intrinsics.checkNotNull(str3);
                if (StringsKt__StringsKt.indexOf$default((CharSequence) str3, '?', 0, false, 6, (Object) null) >= 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(this.LIZ);
                    sb.append('&');
                    sb.append(strLIZIZ);
                    return StringBuilderCache.release(sb);
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(this.LIZ);
                sb2.append('?');
                sb2.append(strLIZIZ);
                return StringBuilderCache.release(sb2);
            }
        }
        Intrinsics.checkNotNull(strLIZIZ);
        return strLIZIZ;
    }

    public C603802Gz(String str) {
        this.LIZ = str;
        String str2 = this.LIZ;
        if (str2 != null) {
            try {
                Uri uri = Uri.parse(str2);
                Set<String> queryParameterNames = uri.getQueryParameterNames();
                Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
                for (String str3 : queryParameterNames) {
                    String queryParameter = uri.getQueryParameter(str3);
                    if (queryParameter != null) {
                        this.LIZIZ.put(str3, queryParameter);
                    }
                }
                Intrinsics.checkNotNull(uri);
                this.LIZ = ExtKt.removeQuery(uri);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.sha.ut.url3", "paur", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public final void LIZ(String name, String value) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZIZ.put(name, value);
    }
}
