package X;

import android.net.Uri;
import com.bytedance.android.live.openplatform.api.utils.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0oEu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1469690oEu {
    public final LinkedHashMap<String, String> LIZ;
    public String LIZIZ;
    public final SchemaInfo.Host LIZJ;
    public JSONObject LIZLLL;

    public C1469690oEu() {
        this.LIZ = new LinkedHashMap<>();
        this.LIZIZ = "sslocal";
        this.LIZJ = SchemaInfo.Host.MICROAPP;
        this.LIZLLL = null;
    }

    public final SchemaInfo LIZJ() {
        try {
            return LIZLLL();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.o.api.ut.sch26", "bu", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x01de  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.android.live.openplatform.api.utils.SchemaInfo LIZLLL() throws java.security.NoSuchAlgorithmException {
        /*
            Method dump skipped, instructions count: 562
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1469690oEu.LIZLLL():com.bytedance.android.live.openplatform.api.utils.SchemaInfo");
    }

    public final void LIZ(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        this.LIZ.put(Constants.APP_ID, appId);
    }

    @Deprecated(message = "startPageAndQuery代替，保证query的key/value都会encode")
    public final void LJI(String startPage) {
        Intrinsics.checkNotNullParameter(startPage, "startPage");
        this.LIZ.put("start_page", startPage);
    }

    public final void LJFF(SchemaInfo.LaunchMode launchMode) {
        Intrinsics.checkNotNullParameter(launchMode, "launchMode");
        this.LIZ.put("launch_mode", launchMode.getMode());
    }

    public C1469690oEu(String str) {
        String authority;
        String scheme;
        String encodedQuery;
        Uri uri = Uri.parse(str == null ? "" : str);
        JSONObject jSONObject = SchemaInfo.LJIILL;
        LinkedHashMap<String, String> linkedHashMap = (uri == null || (encodedQuery = uri.getEncodedQuery()) == null || (linkedHashMap = C1469740oEz.LIZLLL(encodedQuery)) == null) ? new LinkedHashMap<>() : linkedHashMap;
        this.LIZ = linkedHashMap;
        this.LIZIZ = (uri == null || (scheme = uri.getScheme()) == null) ? "sslocal" : scheme;
        C1469700oEv c1469700oEv = SchemaInfo.Host.Companion;
        if (uri != null) {
            authority = uri.getAuthority();
        } else {
            authority = null;
        }
        c1469700oEv.getClass();
        SchemaInfo.Host hostLIZ = C1469700oEv.LIZ(authority);
        this.LIZJ = hostLIZ == null ? SchemaInfo.Host.MICROAPP : hostLIZ;
        String str2 = linkedHashMap.get("bdp_log");
        this.LIZLLL = str2 != null ? C1469740oEz.LIZIZ(str2) : null;
    }

    public C1469690oEu(SchemaInfo schemaInfo) {
        String authority;
        String scheme;
        String encodedQuery;
        Intrinsics.checkNotNullParameter(schemaInfo, "schemaInfo");
        Uri uri = schemaInfo.LIZ;
        JSONObject jSONObject = SchemaInfo.LJIILL;
        LinkedHashMap<String, String> linkedHashMap = (uri == null || (encodedQuery = uri.getEncodedQuery()) == null || (linkedHashMap = C1469740oEz.LIZLLL(encodedQuery)) == null) ? new LinkedHashMap<>() : linkedHashMap;
        this.LIZ = linkedHashMap;
        this.LIZIZ = (uri == null || (scheme = uri.getScheme()) == null) ? "sslocal" : scheme;
        C1469700oEv c1469700oEv = SchemaInfo.Host.Companion;
        if (uri != null) {
            authority = uri.getAuthority();
        } else {
            authority = null;
        }
        c1469700oEv.getClass();
        SchemaInfo.Host hostLIZ = C1469700oEv.LIZ(authority);
        this.LIZJ = hostLIZ == null ? SchemaInfo.Host.MICROAPP : hostLIZ;
        String str = linkedHashMap.get("bdp_log");
        this.LIZLLL = str != null ? C1469740oEz.LIZIZ(str) : null;
    }

    public final void LJ(String key, String rawValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(rawValue, "rawValue");
        this.LIZ.put(key, rawValue);
    }

    public final void LIZIZ(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        JSONObject jSONObject = this.LIZLLL;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        jSONObject.put(key, value);
        this.LIZLLL = jSONObject;
    }

    public final void LJII(String startPagePath, Map startPageQuery) {
        Intrinsics.checkNotNullParameter(startPagePath, "startPagePath");
        Intrinsics.checkNotNullParameter(startPageQuery, "startPageQuery");
        StringBuilder sb = new StringBuilder(startPagePath);
        int i = 0;
        for (Object obj : startPageQuery.entrySet()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            Map.Entry entry = (Map.Entry) obj;
            if (i == 0 && !StringsKt__StringsKt.contains$default((CharSequence) sb, (CharSequence) "?", false, 2, (Object) null)) {
                sb.append("?");
            } else {
                sb.append("&");
            }
            sb.append(Uri.encode((String) entry.getKey()));
            sb.append("=");
            sb.append(Uri.encode((String) entry.getValue()));
            i = i2;
        }
        this.LIZ.put("start_page", sb.toString());
    }
}
