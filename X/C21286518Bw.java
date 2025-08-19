package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18Bw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21286518Bw {
    public static final /* synthetic */ int LIZIZ = 0;
    public Uri LIZ;

    public final String LIZ() {
        Uri uri = this.LIZ;
        if (uri != null) {
            return uri.getHost();
        }
        return null;
    }

    public final String LIZLLL() {
        String string;
        Uri uri = this.LIZ;
        if (uri != null) {
            string = uri.toString();
        } else {
            string = null;
        }
        Intrinsics.checkNotNull(string);
        return string;
    }

    public final Map<String, String> LIZJ() throws IOException {
        boolean z;
        String queryParameter;
        try {
            Uri uri = this.LIZ;
            if (uri != null && uri.isHierarchical()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Uri uri2 = this.LIZ;
                Intrinsics.checkNotNull(uri2);
                Set<String> queryParameterNames = uri2.getQueryParameterNames();
                if (queryParameterNames != null && (r2 = queryParameterNames.iterator()) != null) {
                    for (String str : queryParameterNames) {
                        Uri uri3 = this.LIZ;
                        if (uri3 != null) {
                            queryParameter = uri3.getQueryParameter(str);
                        } else {
                            queryParameter = null;
                        }
                        if (queryParameter != null) {
                            linkedHashMap.put(str, queryParameter);
                        }
                    }
                }
                return linkedHashMap;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sal1.bdfoundation.SLUri", "getQueryParameters", "java/lang/Throwable", ProfileManager.VERSION);
            C950880ak7.LIZIZ(th);
        }
        return new LinkedHashMap();
    }

    public C21286518Bw(String s) {
        Intrinsics.checkNotNullParameter(s, "s");
        Uri uri = Uri.parse(s);
        Intrinsics.checkNotNull(uri);
        this.LIZ = uri;
    }

    public final String LIZIZ(String key) throws IOException {
        Intrinsics.checkNotNullParameter(key, "key");
        String queryParameter = null;
        try {
            Uri uri = this.LIZ;
            if (uri == null) {
                return null;
            }
            queryParameter = uri.getQueryParameter(key);
            return queryParameter;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sal1.bdfoundation.SLUri", "gqpar1", "java/lang/Throwable", ProfileManager.VERSION);
            C950880ak7.LIZIZ(th);
            return queryParameter;
        }
    }

    public final void LJ(String k, String v) {
        Uri.Builder builderBuildUpon;
        Uri.Builder builderAppendQueryParameter;
        String queryParameter;
        Set<String> queryParameterNames;
        String queryParameter2;
        Uri.Builder builderBuildUpon2;
        Intrinsics.checkNotNullParameter(k, "k");
        Intrinsics.checkNotNullParameter(v, "v");
        Uri uri = this.LIZ;
        Uri uriBuild = null;
        builderClearQuery = null;
        Uri.Builder builderClearQuery = null;
        uriBuild = null;
        uriBuild = null;
        if (uri != null && (queryParameter = uri.getQueryParameter(k)) != null) {
            if (Intrinsics.areEqual(queryParameter, v)) {
                return;
            }
            Uri uri2 = this.LIZ;
            if (uri2 != null) {
                queryParameterNames = uri2.getQueryParameterNames();
            } else {
                queryParameterNames = null;
            }
            Uri uri3 = this.LIZ;
            if (uri3 != null && (builderBuildUpon2 = uri3.buildUpon()) != null) {
                builderClearQuery = builderBuildUpon2.clearQuery();
            }
            if (queryParameterNames != null && builderClearQuery != null && (r2 = queryParameterNames.iterator()) != null) {
                for (String str : queryParameterNames) {
                    if (Intrinsics.areEqual(str, k)) {
                        builderClearQuery.appendQueryParameter(k, v);
                    } else {
                        Uri uri4 = this.LIZ;
                        if (uri4 != null && (queryParameter2 = uri4.getQueryParameter(str)) != null) {
                            builderClearQuery.appendQueryParameter(str, queryParameter2);
                        }
                    }
                }
            }
            Intrinsics.checkNotNull(builderClearQuery);
            this.LIZ = builderClearQuery.build();
            return;
        }
        Uri uri5 = this.LIZ;
        if (uri5 != null && (builderBuildUpon = uri5.buildUpon()) != null && (builderAppendQueryParameter = builderBuildUpon.appendQueryParameter(k, v)) != null) {
            uriBuild = builderAppendQueryParameter.build();
        }
        this.LIZ = uriBuild;
    }
}
