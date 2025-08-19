package X;

import android.net.Uri;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07xz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2076007xz {
    public static final String LIZIZ(String str, List<Pair<String, String>> entries) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(entries, "entries");
        if (entries.isEmpty()) {
            return null;
        }
        Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
        Iterator it = ((ArrayList) entries).iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            builderBuildUpon.appendQueryParameter((String) pair.getFirst(), (String) pair.getSecond());
        }
        return builderBuildUpon.build().toString();
    }

    public static final void LIZJ(Object obj, String key, Map map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (obj != null) {
            map.put(key, obj);
        }
    }

    public static final String LIZ(String str, String str2, List<Pair<String, String>> entries) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(entries, "entries");
        if (entries.isEmpty()) {
            return str2;
        }
        Uri.Builder builderBuildUpon = Uri.parse(str2).buildUpon();
        for (Pair<String, String> pair : entries) {
            builderBuildUpon.appendQueryParameter(pair.getFirst(), pair.getSecond());
        }
        return builderBuildUpon.build().toString();
    }
}
