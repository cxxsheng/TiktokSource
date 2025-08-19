package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.SessionScene;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1Ft5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2325121Ft5 {
    public static final Map<SessionScene, String> LIZLLL = new LinkedHashMap();
    public static final Map<SessionScene, Map<String, String>> LJ = new LinkedHashMap();
    public final SessionScene LIZ;
    public final Keva LIZIZ;
    public String LIZJ;

    public final String LIZ() {
        if (this.LIZJ.length() == 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("s_");
            sb.append(UUID.randomUUID());
            String strRelease = StringBuilderCache.release(sb);
            this.LIZJ = strRelease;
            LIZLLL.put(this.LIZ, strRelease);
            Keva keva = this.LIZIZ;
            String sessionId = this.LIZJ;
            Intrinsics.checkNotNullParameter(keva, "keva");
            Intrinsics.checkNotNullParameter(sessionId, "sessionId");
            keva.storeString("commerce_key_session_id", sessionId);
        }
        return this.LIZJ;
    }

    public C2325121Ft5(SessionScene scene, Keva keva) {
        Map<String, String> mapLIZIZ;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(keva, "keva");
        this.LIZ = scene;
        this.LIZIZ = keva;
        this.LIZJ = "";
        String string = keva.getString("commerce_key_session_id", "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        LIZLLL.put(scene, string);
        JSONObject jSONObjectLIZIZ = C20665315my.LIZIZ(keva.getString("commerce_key_pass_through_params", "{}"));
        if (jSONObjectLIZIZ != null && (mapLIZIZ = C03DA.LIZIZ(jSONObjectLIZIZ)) != null) {
            LJ.put(scene, mapLIZIZ);
        }
    }
}
