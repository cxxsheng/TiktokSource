package X;

import android.net.Uri;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Y1, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07Y1 {
    public final Uri LIZ;
    public final Map<String, Object> LIZIZ;

    public final String toString() {
        String string = LIZJ().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final Uri LIZJ() {
        String string;
        Uri.Builder builderClearQuery = this.LIZ.buildUpon().clearQuery();
        for (Map.Entry entry : ((LinkedHashMap) this.LIZIZ).entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (value instanceof C07Y1) {
                string = ((C07Y1) value).LIZJ().toString();
            } else {
                string = value.toString();
            }
            Intrinsics.checkNotNull(string);
            builderClearQuery.appendQueryParameter(str, string);
        }
        Uri uriBuild = builderClearQuery.build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
        return uriBuild;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C07Y1(String baseUriString) {
        Intrinsics.checkNotNullParameter(baseUriString, "baseUriString");
        Uri uri = Uri.parse(baseUriString);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        this(uri);
    }

    public C07Y1(Uri baseUri) {
        Intrinsics.checkNotNullParameter(baseUri, "baseUri");
        this.LIZ = baseUri;
        this.LIZIZ = new LinkedHashMap();
        if (baseUri.isHierarchical()) {
            Set<String> queryParameterNames = baseUri.getQueryParameterNames();
            Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
            for (String str : queryParameterNames) {
                String queryParameter = this.LIZ.getQueryParameter(str);
                Intrinsics.checkNotNull(queryParameter);
                this.LIZIZ.put(str, queryParameter);
            }
        }
    }

    public final String LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Object obj = ((LinkedHashMap) this.LIZIZ).get(key);
        if (obj instanceof C07Y1) {
            return ((C07Y1) obj).LIZJ().toString();
        }
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public final C07Y1 LIZLLL(String key) {
        C07Y1 c07y1;
        Intrinsics.checkNotNullParameter(key, "key");
        Object obj = ((LinkedHashMap) this.LIZIZ).get(key);
        if (obj instanceof C07Y1) {
            return (C07Y1) obj;
        }
        if (obj instanceof String) {
            Uri uri = Uri.parse((String) obj);
            if (uri.isHierarchical()) {
                Intrinsics.checkNotNull(uri);
                c07y1 = new C07Y1(uri);
            } else {
                Uri EMPTY = Uri.EMPTY;
                Intrinsics.checkNotNullExpressionValue(EMPTY, "EMPTY");
                c07y1 = new C07Y1(EMPTY);
            }
        } else {
            Uri EMPTY2 = Uri.EMPTY;
            Intrinsics.checkNotNullExpressionValue(EMPTY2, "EMPTY");
            c07y1 = new C07Y1(EMPTY2);
        }
        this.LIZIZ.put(key, c07y1);
        return c07y1;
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
