package X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16ZC, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16ZC {
    public final String LIZIZ;
    public String LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public Integer LJI;
    public Integer LJII;
    public Context LIZ = AppMonitor.INSTANCE.getCurrentActivity();
    public final Bundle LJFF = new Bundle();

    public final void LIZ() {
        String string;
        Context context = this.LIZ;
        String string2 = this.LIZIZ;
        Bundle bundle = this.LJFF;
        boolean z = this.LIZLLL;
        String str = this.LIZJ;
        boolean z2 = this.LJ;
        C16ZV c16zv = new C16ZV(context, string2, bundle, z, str, z2, this.LJI, this.LJII);
        if (context != null && C1020270cY2.LIZ(string2)) {
            Uri.parse(string2).getScheme();
            Bundle bundle2 = new Bundle();
            if (z) {
                bundle2.putString("client_time", String.valueOf(System.currentTimeMillis()));
            }
            if (C931360aEd.LIZLLL(str)) {
                bundle2.putString("source_scene", str);
            }
            if (bundle != null && bundle.size() > 0) {
                bundle2.putAll(bundle);
            }
            if (z2) {
                if (string2 != null && string2.length() != 0) {
                    Uri uri = Uri.parse(string2);
                    Uri.Builder builderClearQuery = Uri.parse(string2).buildUpon().clearQuery();
                    Set<String> queryParameterNames = uri.getQueryParameterNames();
                    Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
                    for (String str2 : queryParameterNames) {
                        String queryParameter = uri.getQueryParameter(str2);
                        if (Intrinsics.areEqual(str2, "url")) {
                            if (queryParameter != null) {
                                builderClearQuery.appendQueryParameter("url", C1020270cY2.LIZIZ(bundle2, queryParameter));
                            }
                        } else if (Intrinsics.areEqual(str2, "rn_schema")) {
                            if (queryParameter != null) {
                                builderClearQuery.appendQueryParameter("rn_schema", C1020270cY2.LIZIZ(bundle2, queryParameter));
                            }
                        } else {
                            builderClearQuery.appendQueryParameter(str2, queryParameter);
                        }
                    }
                    string = builderClearQuery.build().toString();
                } else {
                    string = "";
                }
                if (!C1020270cY2.LIZ(string)) {
                    string = c16zv.LIZIZ;
                }
                Uri.Builder builderBuildUpon = Uri.parse(string).buildUpon();
                for (String str3 : bundle2.keySet()) {
                    builderBuildUpon.appendQueryParameter(str3, bundle2.getString(str3));
                }
                string2 = builderBuildUpon.build().toString();
            }
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(c16zv.LIZ, string2);
            Integer num = c16zv.LIZJ;
            if (num != null) {
                int iIntValue = num.intValue();
                Integer num2 = c16zv.LIZLLL;
                if (num2 != null) {
                    smartRouteBuildRoute.withAnimation(iIntValue, num2.intValue());
                }
            }
            smartRouteBuildRoute.withCallback(c16zv.LJ);
            smartRouteBuildRoute.open();
        }
    }

    public C16ZC(String str) {
        this.LIZIZ = str;
    }
}
