package X;

import android.app.Application;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.RouteIntent;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.xiaomi.mipush.sdk.Constants;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0Krn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C535000Krn {
    public static final boolean LIZ(RouteIntent routeIntent, boolean z) {
        boolean z2;
        Intrinsics.checkNotNullParameter(routeIntent, "routeIntent");
        try {
            Uri uri = Uri.parse(routeIntent.getUrl());
            Application applicationLIZIZ = C2268221DjV.LIZIZ();
            if (z) {
                String queryParameter = uri.getQueryParameter("dynamic_activity_id");
                if (queryParameter != null && queryParameter.length() != 0) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z2) {
                    CreativeStyleToastFactory.LIZJ(applicationLIZIZ, applicationLIZIZ.getString(R.string.__res_0x7f112700) + '\n' + queryParameter);
                    return false;
                }
                String queryParameter2 = uri.getQueryParameter("schema_mode_id");
                if (queryParameter2 == null || queryParameter2.length() == 0) {
                    CreativeStyleToastFactory.LIZJ(applicationLIZIZ, applicationLIZIZ.getString(R.string.__res_0x7f112701) + '\n' + queryParameter2);
                    return false;
                }
            }
            String queryParameter3 = uri.getQueryParameter("version_check");
            if (queryParameter3 != null) {
                JSONObject jSONObject = new JSONObject(URLDecoder.decode(queryParameter3));
                String string = JSONObjectProtectorUtils.getString(jSONObject, Constants.EXTRA_KEY_APP_VERSION);
                String string2 = JSONObjectProtectorUtils.getString(jSONObject, "toast");
                Intrinsics.checkNotNull(string);
                String strLIZIZ = ((C20786516Fo) C2268221DjV.LIZ().getApplicationService()).LIZIZ();
                Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getAppVersion(...)");
                if (!LIZIZ(string, strLIZIZ)) {
                    CreativeStyleToastFactory.LIZJ(applicationLIZIZ, string2);
                    return false;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.dy.ro.uti.sch27", "chisleg", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return true;
    }

    public static final boolean LIZIZ(String str, String str2) {
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new char[]{'.'}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default, 10));
        Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(Integer.parseInt((String) it.next())));
        }
        List listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) str2, new char[]{'.'}, false, 0, 6, (Object) null);
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default2, 10));
        Iterator it2 = listSplit$default2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(Integer.valueOf(Integer.parseInt((String) it2.next())));
        }
        if (arrayList.size() != arrayList2.size()) {
            return false;
        }
        int i = 0;
        while (i < arrayList.size() && ((Number) arrayList.get(i)).intValue() == ((Number) arrayList2.get(i)).intValue()) {
            i++;
        }
        if (i >= arrayList.size() || ((Number) arrayList.get(i)).intValue() < ((Number) arrayList2.get(i)).intValue()) {
            return true;
        }
        return false;
    }
}
