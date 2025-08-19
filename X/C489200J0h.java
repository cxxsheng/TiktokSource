package X;

import com.bytedance.bdp.bdpbase.util.CharacterUtils;
import org.json.JSONObject;

/* renamed from: X.0J0h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C489200J0h {
    public final boolean LIZ;

    public C489200J0h(JSONObject jSONObject) {
        String strEmpty = CharacterUtils.empty();
        String strEmpty2 = CharacterUtils.empty();
        String strEmpty3 = CharacterUtils.empty();
        if (jSONObject == null) {
            return;
        }
        this.LIZ = jSONObject.optInt("state", 0) != 0;
        jSONObject.optString("name", strEmpty);
        jSONObject.optInt("pos", -1);
        jSONObject.optLong("id", -1L);
        jSONObject.optInt("plagiarize_type", 321);
        jSONObject.optInt("infringement_type", 314);
        jSONObject.optString("plagiarize_original_link_img", strEmpty2);
        jSONObject.optString("infringement_todo_tip_img", strEmpty3);
    }
}
