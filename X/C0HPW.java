package X;

import android.net.Uri;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HPW, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HPW {
    public final Uri LIZ;
    public final Map<String, Object> LIZIZ;

    public final String toString() {
        String string = LIZJ().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toUri().toString()");
        return string;
    }

    public final Uri LIZJ() {
        String string;
        Uri.Builder builderClearQuery = this.LIZ.buildUpon().clearQuery();
        for (Map.Entry entry : ((LinkedHashMap) this.LIZIZ).entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (value instanceof C0HPW) {
                string = ((C0HPW) value).LIZJ().toString();
            } else {
                string = value.toString();
            }
            Intrinsics.checkNotNullExpressionValue(string, "if (v is UriQueryView) {….toString()\n            }");
            builderClearQuery.appendQueryParameter(str, string);
        }
        Uri uriBuild = builderClearQuery.build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "builder.build()");
        return uriBuild;
    }

    public final String LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Object obj = ((LinkedHashMap) this.LIZIZ).get(key);
        if (obj instanceof C0HPW) {
            return ((C0HPW) obj).LIZJ().toString();
        }
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public C0HPW(Uri baseUri) {
        Intrinsics.checkNotNullParameter(baseUri, "baseUri");
        this.LIZ = baseUri;
        this.LIZIZ = new LinkedHashMap();
        if (baseUri.isHierarchical()) {
            Set<String> queryParameterNames = baseUri.getQueryParameterNames();
            Intrinsics.checkNotNullExpressionValue(queryParameterNames, "baseUri.queryParameterNames");
            for (String it : queryParameterNames) {
                String queryParameter = this.LIZ.getQueryParameter(it);
                Intrinsics.checkNotNull(queryParameter);
                Map<String, Object> map = this.LIZIZ;
                Intrinsics.checkNotNullExpressionValue(it, "it");
                map.put(it, queryParameter);
            }
        }
    }

    public final C0HPW LIZLLL(String key) {
        C0HPW c0hpw;
        Intrinsics.checkNotNullParameter(key, "key");
        Object obj = ((LinkedHashMap) this.LIZIZ).get(key);
        if (obj instanceof C0HPW) {
            return (C0HPW) obj;
        }
        if (obj instanceof String) {
            Uri uri = Uri.parse((String) obj);
            if (uri.isHierarchical()) {
                c0hpw = new C0HPW(uri);
            } else {
                Uri EMPTY = Uri.EMPTY;
                Intrinsics.checkNotNullExpressionValue(EMPTY, "EMPTY");
                c0hpw = new C0HPW(EMPTY);
            }
        } else {
            Uri EMPTY2 = Uri.EMPTY;
            Intrinsics.checkNotNullExpressionValue(EMPTY2, "EMPTY");
            c0hpw = new C0HPW(EMPTY2);
        }
        this.LIZIZ.put(key, c0hpw);
        return c0hpw;
    }

    public final void LIZIZ(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (str != null) {
            this.LIZIZ.put(key, str);
        } else {
            this.LIZIZ.remove(key);
        }
    }
}
