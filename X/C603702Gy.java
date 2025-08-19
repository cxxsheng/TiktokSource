package X;

import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.utils.ExtKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.02Gy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C603702Gy {
    public String LIZ;
    public final Map<String, String> LIZIZ = new LinkedHashMap();
    public final String LIZJ = "UTF-8";

    public final String LIZ() {
        Object objCreateFailure;
        boolean z;
        int iIndexOf$default;
        Map<String, String> map = this.LIZIZ;
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
            arrayList.add(new C2376871HuM((String) entry.getKey(), (String) entry.getValue()));
        }
        String str = "";
        if (arrayList.isEmpty()) {
            String str2 = this.LIZ;
            if (str2 == null) {
                return "";
            }
            return str2;
        }
        try {
            objCreateFailure = C603502Gw.LIZIZ(arrayList, this.LIZJ);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.markanchor.ut.url3", "bu", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        String str3 = (String) objCreateFailure;
        if (str3 != null) {
            str = str3;
        }
        String str4 = this.LIZ;
        if (str4 != null && str4.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return str;
        }
        String str5 = this.LIZ;
        if (str5 != null) {
            iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str5, '?', 0, false, 6, (Object) null);
        } else {
            iIndexOf$default = -1;
        }
        if (iIndexOf$default >= 0) {
            return this.LIZ + '&' + str;
        }
        return this.LIZ + '?' + str;
    }

    public C603702Gy(String str) {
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
                this.LIZ = ExtKt.removeQuery(uri);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.markanchor.ut.url3", "paur", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }
}
