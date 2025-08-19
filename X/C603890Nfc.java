package X;

import android.net.Uri;
import com.bytedance.android.shopping.store.tabkit.router.TabKitRouterParams;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nfc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C603890Nfc {
    public static String LIZ(String url, TabKitRouterParams routerParams, boolean z) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(routerParams, "routerParams");
        try {
            Uri uri = Uri.parse(url);
            Uri.Builder builderBuildUpon = uri.buildUpon();
            ArrayList arrayList = new ArrayList(routerParams.getParamsMap().keySet());
            arrayList.remove("anchor_url");
            arrayList.remove("ssr_url");
            arrayList.remove("na_prefetch_cert");
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (!queryParameterNames.contains(str)) {
                    builderBuildUpon.appendQueryParameter(str, routerParams.getParamsMap().get(str));
                }
            }
            if (!queryParameterNames.contains("disable_final_detect_when_detached")) {
                builderBuildUpon.appendQueryParameter("disable_final_detect_when_detached", ProfileManager.VERSION);
            }
            if (!queryParameterNames.contains("ec_tabkit_container")) {
                builderBuildUpon.appendQueryParameter("ec_tabkit_container", ProfileManager.VERSION);
            }
            if (!queryParameterNames.contains("loader_name")) {
                builderBuildUpon.appendQueryParameter("loader_name", "forest");
            }
            if (!queryParameterNames.contains("na_prefetch_sync_update") && z) {
                builderBuildUpon.appendQueryParameter("na_prefetch_sync_update", ProfileManager.VERSION);
            }
            String string = builderBuildUpon.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.tab1.TabKitViewModel$Companion", "buildBundleUrlWithRouterParams", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return url;
        }
    }
}
