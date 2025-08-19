package X;

import android.text.TextUtils;
import org.json.JSONObject;

/* renamed from: X.13XV, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13XV {
    public static final C13XO LIZ = new C13XW() { // from class: X.13XO
        @Override // X.C13XW
        public void onEvent(String str, String str2, JSONObject jSONObject) {
            if (!TextUtils.isEmpty(str) && "video_playq".equals(str)) {
                C13UG.LIZ().reportEngineOnePlay(str2, jSONObject);
            }
        }
    };
    public static boolean LIZIZ = false;
}
