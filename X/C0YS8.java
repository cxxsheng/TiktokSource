package X;

import android.net.Uri;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YS8, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YS8 {
    public final HashMap<String, HashMap<String, String>> LIZ;
    public final Uri.Builder LIZIZ;

    public final Uri LIZIZ() {
        HashMap<String, String> map;
        HashMap<String, String> map2;
        Iterator<String> it = C0YSA.LIZ.iterator();
        while (true) {
            String str = null;
            if (!it.hasNext()) {
                break;
            }
            String next = it.next();
            HashMap<String, String> map3 = this.LIZ.get("root");
            if (map3 != null && map3.containsKey(next)) {
                HashMap<String, String> map4 = this.LIZ.get("root");
                if (map4 != null) {
                    str = map4.get(next);
                }
                Uri.Builder builderClearQuery = Uri.parse(str).buildUpon().clearQuery();
                HashMap<String, String> map5 = this.LIZ.get(next);
                if (!(map5 instanceof HashMap) || (map2 = map5) == null) {
                    map2 = new HashMap<>();
                }
                for (Map.Entry<String, String> entry : map2.entrySet()) {
                    builderClearQuery.appendQueryParameter(entry.getKey(), entry.getValue());
                }
                HashMap<String, String> map6 = this.LIZ.get("root");
                if (map6 != null) {
                    map6.put(next, builderClearQuery.build().toString());
                }
            }
        }
        HashMap<String, String> map7 = this.LIZ.get("root");
        if (!(map7 instanceof HashMap) || (map = map7) == null) {
            map = new HashMap<>();
        }
        for (Map.Entry<String, String> entry2 : map.entrySet()) {
            this.LIZIZ.appendQueryParameter(entry2.getKey(), entry2.getValue());
        }
        Uri uriBuild = this.LIZIZ.build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
        return uriBuild;
    }

    public C0YS8(Uri.Builder uriBuilder, HashMap paramMaps) {
        Intrinsics.checkNotNullParameter(paramMaps, "paramMaps");
        Intrinsics.checkNotNullParameter(uriBuilder, "uriBuilder");
        this.LIZ = paramMaps;
        this.LIZIZ = uriBuilder;
    }

    public final void LIZ(String paramKey, String value) {
        Intrinsics.checkNotNullParameter(paramKey, "paramKey");
        Intrinsics.checkNotNullParameter(value, "value");
        Iterator<String> it = this.LIZ.keySet().iterator();
        while (it.hasNext()) {
            HashMap<String, String> map = this.LIZ.get(it.next());
            if (map != null) {
                map.put(paramKey, value);
            }
        }
    }
}
