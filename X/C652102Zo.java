package X;

import O.O;
import android.net.Uri;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02Zo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C652102Zo {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(String schema, String pageFrom) {
        Uri uriBuild;
        String queryParameter;
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(pageFrom, "pageFrom");
        Uri uri = Uri.parse(schema);
        Uri.Builder builderBuildUpon = uri.buildUpon();
        try {
            try {
                Set<String> queryParameterNames = uri.getQueryParameterNames();
                Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
                for (String str : queryParameterNames) {
                    if (Intrinsics.areEqual(str, "url")) {
                        String queryParameter2 = uri.getQueryParameter(str);
                        if (queryParameter2 != null) {
                            queryParameter = LIZIZ(queryParameter2, "page_from", pageFrom);
                        } else {
                            queryParameter = null;
                        }
                    } else {
                        queryParameter = uri.getQueryParameter(str);
                    }
                    builderClearQuery.appendQueryParameter(str, queryParameter);
                }
                uriBuild = builderClearQuery.build();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.api.cha71.ut.ChatChannelSchemaUtils", "getCreateChannelSchema", "java/lang/Exception", ProfileManager.VERSION);
                new StringBuilder();
                SafetyGuard.ensureNotReachHere(e, O.C("origin schema is ", schema));
                uriBuild = builderBuildUpon.build();
                return uriBuild.toString();
            }
        } catch (Throwable unused) {
            uriBuild = builderBuildUpon.build();
            return uriBuild.toString();
        }
        return uriBuild.toString();
    }

    public static String LIZIZ(String str, String str2, String str3) {
        Uri uriBuild;
        String queryParameter;
        Uri uri = Uri.parse(str);
        Uri.Builder builderBuildUpon = uri.buildUpon();
        try {
            try {
                Set<String> queryParameterNames = uri.getQueryParameterNames();
                Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
                for (String str4 : queryParameterNames) {
                    if (Intrinsics.areEqual(str4, str2)) {
                        queryParameter = str3;
                    } else {
                        queryParameter = uri.getQueryParameter(str4);
                    }
                    builderClearQuery.appendQueryParameter(str4, queryParameter);
                }
                if (!queryParameterNames.contains(str2)) {
                    builderClearQuery.appendQueryParameter(str2, str3);
                }
                uriBuild = builderClearQuery.build();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.api.cha71.ut.ChatChannelSchemaUtils", "grea1ur", "java/lang/Exception", ProfileManager.VERSION);
                new StringBuilder();
                SafetyGuard.ensureNotReachHere(e, O.C("real schema is ", str));
                uriBuild = builderBuildUpon.build();
                String string = uriBuild.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                return string;
            }
        } catch (Throwable unused) {
            uriBuild = builderBuildUpon.build();
            String string2 = uriBuild.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            return string2;
        }
        String string22 = uriBuild.toString();
        Intrinsics.checkNotNullExpressionValue(string22, "toString(...)");
        return string22;
    }
}
