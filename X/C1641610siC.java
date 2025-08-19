package X;

import android.net.Uri;
import com.bytedance.revenue.platform.api.core.Uris;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0siC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1641610siC {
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
            if (value instanceof C1641610siC) {
                string = ((C1641610siC) value).LIZJ().toString();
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

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1641610siC(String baseUriString) {
        this(Uris.INSTANCE.parse(baseUriString));
        Intrinsics.checkNotNullParameter(baseUriString, "baseUriString");
    }

    public C1641610siC(Uri baseUri) {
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
        if (obj instanceof C1641610siC) {
            return ((C1641610siC) obj).LIZJ().toString();
        }
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public final C1641610siC LIZLLL(String key) {
        C1641610siC c1641610siC;
        Intrinsics.checkNotNullParameter(key, "key");
        Object obj = ((LinkedHashMap) this.LIZIZ).get(key);
        if (obj instanceof C1641610siC) {
            return (C1641610siC) obj;
        }
        if (obj instanceof String) {
            Uri uri = Uris.INSTANCE.parse((String) obj);
            if (uri.isHierarchical()) {
                c1641610siC = new C1641610siC(uri);
            } else {
                Uri EMPTY = Uri.EMPTY;
                Intrinsics.checkNotNullExpressionValue(EMPTY, "EMPTY");
                c1641610siC = new C1641610siC(EMPTY);
            }
        } else {
            Uris.INSTANCE.getClass();
            Uri EMPTY2 = Uri.EMPTY;
            Intrinsics.checkNotNullExpressionValue(EMPTY2, "EMPTY");
            c1641610siC = new C1641610siC(EMPTY2);
        }
        this.LIZIZ.put(key, c1641610siC);
        return c1641610siC;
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
