package X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.appjump.AppJumpEntry;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.commercialize.utils.adrouter.AdRouterHandlerDepend;
import java.util.LinkedHashMap;

/* renamed from: X.0qXy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1558390qXy {
    public static long LIZ;

    public static final void LIZ(Context context, Intent intent) {
        String string;
        String string2;
        if (context != null && intent != null) {
            AdRouterHandlerDepend adRouterHandlerDepend = AdRouterHandlerDepend.INSTANCE;
            Uri data = intent.getData();
            String str = "";
            if (data == null || (string = data.toString()) == null) {
                string = "";
            }
            if (!adRouterHandlerDepend.LJJIJIL(string) && System.currentTimeMillis() - LIZ >= 5000) {
                Uri data2 = intent.getData();
                if (data2 != null && (string2 = data2.toString()) != null) {
                    str = string2;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("url", str);
                EnsureManager.ensureNotReachHere("ad auto jump", linkedHashMap);
            }
            AppJumpEntry.startActivity(context, intent, TokenCert.Companion.with("bpea-ad_open_appjump"));
        }
    }
}
