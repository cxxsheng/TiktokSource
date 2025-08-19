package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.schema.utils.SchemaUtilsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.net.URLDecoder;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.028P, reason: invalid class name */
/* loaded from: classes.dex */
public final class C028P {
    public static final /* synthetic */ int LIZ = 0;

    public static Uri LIZIZ(Uri uri, Map value) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(value, "value");
        if (LIZ(uri, "life_extra_info", null)) {
            try {
                Object objLIZ = C021T.LIZ(uri.getQueryParameter("life_extra_info"), Map.class);
                Intrinsics.checkNotNullExpressionValue(objLIZ, "fromJson(...)");
                Map mutableMap = MapsKt__MapsKt.toMutableMap((Map) objLIZ);
                mutableMap.putAll(value);
                Uri uriBuild = SchemaUtilsKt.removeQueryParameterSafely(uri, "life_extra_info").buildUpon().appendQueryParameter("life_extra_info", C021T.LIZJ(mutableMap)).build();
                Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
                return uriBuild;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bas1.ut.uri1", "mergeOnAppendQueryParameter", "java/lang/Exception", ProfileManager.VERSION);
                return uri;
            }
        }
        Uri uriBuild2 = uri.buildUpon().appendQueryParameter("life_extra_info", C021T.LIZJ(value)).build();
        Intrinsics.checkNotNullExpressionValue(uriBuild2, "build(...)");
        return uriBuild2;
    }

    public static boolean LIZ(Uri uri, String key, Function0 function0) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            String query = uri.getQuery();
            if (query != null) {
                Iterator it = StringsKt__StringsKt.split$default((CharSequence) query, new String[]{"&"}, false, 0, 6, (Object) null).iterator();
                while (it.hasNext()) {
                    Integer numValueOf = null;
                    List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) it.next(), new String[]{"="}, false, 0, 6, (Object) null);
                    String str = null;
                    if (listSplit$default != null) {
                        numValueOf = Integer.valueOf(listSplit$default.size());
                    }
                    if (C547560LSt.LIZIZ(0, numValueOf) >= 1) {
                        if (listSplit$default != null) {
                            str = (String) listSplit$default.get(0);
                        }
                        if (str == null) {
                            str = "";
                        }
                        if (Intrinsics.areEqual(key, URLDecoder.decode(str, "UTF-8"))) {
                            return true;
                        }
                    }
                }
            }
            if (function0 != null) {
                function0.invoke();
            }
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bas1.ut.uri1", "con11", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }
}
