package X;

import android.net.Uri;
import android.view.View;
import com.bytedance.android.anniex.utils.UrlExtKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QF2, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0QF2 {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZIZ(String str, String str2, boolean z) {
        Integer value;
        Uri uri = Uri.parse(str);
        Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
        for (String str3 : uri.getQueryParameterNames()) {
            if (!Intrinsics.areEqual(str3, "url")) {
                String queryParameter = uri.getQueryParameter(str3);
                if (Intrinsics.areEqual(str3, "height") && !z && (value = C637570Osq.LIZ.getValue()) != null && value.intValue() == 2) {
                    builderClearQuery.appendQueryParameter("height_percent", "70");
                } else {
                    builderClearQuery.appendQueryParameter(str3, queryParameter);
                }
            }
        }
        builderClearQuery.appendQueryParameter("url", str2);
        String string = builderClearQuery.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static void LIZ(View v, String str, Map params, boolean z) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(params, "params");
        boolean z2 = false;
        if (str != null && str.length() != 0) {
            if (str.length() == 0) {
                z2 = true;
            }
            String strLIZIZ = "";
            if (!z2) {
                if (str != null) {
                    strLIZIZ = str;
                }
                try {
                    Uri uri = Uri.parse(str);
                    Intrinsics.checkNotNull(uri);
                    Uri.Builder builderBuildUpon = Uri.parse(UrlExtKt.getSubUrl(uri)).buildUpon();
                    for (Map.Entry entry : params.entrySet()) {
                        builderBuildUpon.appendQueryParameter(Uri.encode((String) entry.getKey()), Uri.encode((String) entry.getValue()));
                    }
                    String string = builderBuildUpon.build().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    strLIZIZ = LIZIZ(str, string, z);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.to.int81.int82", "buurwpar2", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            ((IBaseLiveActionHandler) ServiceManager.LJIIJ(ILiveActionHandler.class)).handle(v.getContext(), strLIZIZ);
        }
    }
}
