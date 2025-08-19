package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapphost.AppbrandHostConstants;
import java.io.File;
import java.net.URI;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.19uo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21733119uo {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(JSONArray jSONArray, File file, URI uri) throws JSONException {
        File[] fileArrListFiles;
        JSONObject jSONObject = new JSONObject();
        StringBuilder sb = StringBuilderCache.get();
        sb.append('/');
        sb.append(uri.relativize(file.toURI()).getPath());
        jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, StringBuilderCache.release(sb));
        jSONObject.put("stat", C2177041A1z.LIZ(file.getAbsolutePath()).LIZIZ());
        jSONArray.put(jSONObject);
        if (file.isDirectory()) {
            String[] list = file.list();
            if (list != null && list.length != 0 && (fileArrListFiles = file.listFiles()) != null) {
                for (File it : fileArrListFiles) {
                    Intrinsics.checkNotNullExpressionValue(it, "it");
                    LIZ(jSONArray, it, uri);
                }
            }
        }
    }
}
