package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.027q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5795027q {
    public static final /* synthetic */ int LIZ = 0;

    public static Map LIZIZ(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            for (String key : uri.getQueryParameterNames()) {
                Intrinsics.checkNotNullExpressionValue(key, "key");
                linkedHashMap.put(key, uri.getQueryParameter(key));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.l.uti.UrlParseUtils", "uriqtma", "java/lang/Exception", ProfileManager.VERSION);
        }
        return linkedHashMap;
    }

    public static Uri LIZ(Uri uri, List keys) {
        Set<String> queryParameterNames;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(keys, "keys");
        if (keys.isEmpty() || (queryParameterNames = uri.getQueryParameterNames()) == null) {
            return uri;
        }
        Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
        ArrayList arrayList = new ArrayList();
        for (Object obj : queryParameterNames) {
            if (!keys.contains(obj)) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            builderClearQuery.appendQueryParameter(str, uri.getQueryParameter(str));
        }
        Uri uriBuild = builderClearQuery.build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "newUri.build()");
        return uriBuild;
    }
}
