package X;

import android.content.Context;
import android.net.Uri;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.0YE0, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YE0 {
    /* JADX WARN: Type inference failed for: r3v0, types: [X.0YE2, java.lang.Object] */
    public static void LIZ(String str, C874960YDz c874960YDz, Context context) {
        String string;
        String string2;
        String string3;
        if (str == null) {
            return;
        }
        ?? r3 = new Object() { // from class: X.0YE2

            @SerializedName("anchor")
            public C874960YDz LIZ;

            public final void LIZ(C874960YDz c874960YDz2) {
                this.LIZ = c874960YDz2;
            }
        };
        r3.LIZ(c874960YDz);
        if (context == null) {
            Lazy lazy = SearchTools.LIZ;
            context = SearchTools.LJIILL();
            if (context == null && (context = AppMonitor.INSTANCE.getCurrentActivity()) == null) {
                context = AppContextManager.INSTANCE.getApplicationContext();
            }
        }
        Uri uri = Uri.parse(str);
        if (CollectionsKt___CollectionsKt.contains(C3292019j.LIZIZ, uri.getAuthority())) {
            Uri.Builder builderBuildUpon = uri.buildUpon();
            String string4 = null;
            if (c874960YDz != null) {
                string = Integer.valueOf(c874960YDz.LIZJ()).toString();
            } else {
                string = null;
            }
            Uri.Builder builderAppendQueryParameter = builderBuildUpon.appendQueryParameter("search_anchor_left", string);
            if (c874960YDz != null) {
                string2 = Integer.valueOf(c874960YDz.LIZLLL()).toString();
            } else {
                string2 = null;
            }
            Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("search_anchor_top", string2);
            if (c874960YDz != null) {
                string3 = Integer.valueOf(c874960YDz.LJ()).toString();
            } else {
                string3 = null;
            }
            Uri.Builder builderAppendQueryParameter3 = builderAppendQueryParameter2.appendQueryParameter("search_anchor_width", string3);
            if (c874960YDz != null) {
                string4 = Integer.valueOf(c874960YDz.LIZIZ()).toString();
            }
            SmartRouter.buildRoute(context, builderAppendQueryParameter3.appendQueryParameter("search_anchor_height", string4).build().toString()).open();
            return;
        }
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, str);
        smartRouteBuildRoute.withParam("SearchExtras", C1742360vKh.LIZJ(r3));
        smartRouteBuildRoute.open();
    }
}
