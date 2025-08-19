package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.deeplink.IZlinkDepend;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.154Z, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C154Z {
    public static boolean LIZ(String str) {
        List<String> schemeList;
        try {
            IZlinkDepend iZlinkDependLIZ = C21721219st.LIZ();
            Object obj = null;
            if (iZlinkDependLIZ == null || (schemeList = iZlinkDependLIZ.getSchemeList()) == null) {
                return false;
            }
            Iterator<T> it = schemeList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                Uri uri = Uri.parse(str);
                Intrinsics.checkExpressionValueIsNotNull(uri, "Uri.parse(url)");
                if (Intrinsics.areEqual((String) next, uri.getScheme())) {
                    obj = next;
                    break;
                }
            }
            if (((String) obj) == null) {
                return false;
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.dee.ut.uri1", "isSelfScheme", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return false;
        }
    }

    public static Uri LIZIZ(Uri uri) {
        if (!uri.isHierarchical()) {
            return uri;
        }
        Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
        Intrinsics.checkExpressionValueIsNotNull(builderClearQuery, "this.buildUpon().clearQuery()");
        for (String str : uri.getQueryParameterNames()) {
            if (!Intrinsics.areEqual(str, "scheme")) {
                Iterator<String> it = uri.getQueryParameters(str).iterator();
                while (it.hasNext()) {
                    builderClearQuery.appendQueryParameter(str, it.next());
                }
            }
        }
        Uri uriBuild = builderClearQuery.build();
        Intrinsics.checkExpressionValueIsNotNull(uriBuild, "builder.build()");
        return uriBuild;
    }
}
