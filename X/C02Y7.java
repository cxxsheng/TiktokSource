package X;

import android.net.Uri;
import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.02Y7, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02Y7 {
    public final Uri LIZ;
    public final boolean LIZIZ;
    public final Map<String, String> LIZJ;

    public final String LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (this.LIZIZ && (!this.LIZJ.isEmpty())) {
            return this.LIZJ.get(key);
        }
        return this.LIZ.getQueryParameter(key);
    }

    public C02Y7(Uri uri) {
        Object value;
        HashMap linkedHashMap;
        Object value2;
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.LIZ = uri;
        Object hostSettings = 0;
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            hostSettings = OptSettingManager.getHostSettings("window_opt_uri_parse", (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("window_opt_uri_parse", hostSettings, true)) == null) ? hostSettings : value2, hostSettings);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("window_opt_uri_parse", hostSettings, true)) != null) {
                hostSettings = value;
            }
        }
        boolean z = ((Number) hostSettings).intValue() == 1;
        this.LIZIZ = z;
        if (z) {
            try {
                String encodedQuery = uri.getEncodedQuery();
                if (encodedQuery == null) {
                    linkedHashMap = new HashMap();
                } else {
                    linkedHashMap = new LinkedHashMap();
                    for (String str : (String[]) StringsKt__StringsKt.split$default((CharSequence) encodedQuery, new String[]{"&"}, false, 0, 6, (Object) null).toArray(new String[0])) {
                        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str, "=", 0, false, 6, (Object) null);
                        String strSubstring = str.substring(0, iIndexOf$default);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        String strDecode = Uri.decode(strSubstring);
                        String strSubstring2 = str.substring(iIndexOf$default + 1);
                        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                        linkedHashMap.put(strDecode, Uri.decode(strSubstring2));
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ut.SchemaUtilsKt", "quigqma", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e.toString());
                linkedHashMap = new HashMap();
            }
        } else {
            linkedHashMap = new LinkedHashMap();
        }
        this.LIZJ = linkedHashMap;
    }
}
