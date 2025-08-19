package X;

import android.text.TextUtils;
import com.bytedance.common.push.BaseJson;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0HXZ, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HXZ extends BaseJson {
    public int a = -1;
    public int b = -1;
    public int c = -1;
    public int d = -1;
    public List<C0HYP> e = new ArrayList();
    public C0HXY f;

    public final Map<String, String> LJJI() {
        HashMap map = new HashMap();
        map.put("health_control_status", String.valueOf(this.a));
        map.put("time_lock_status", String.valueOf(this.b));
        map.put("jump_dialog_status", String.valueOf(this.c));
        map.put("device_app_lock_status", String.valueOf(this.d));
        C0HXY c0hxy = this.f;
        if (c0hxy != null) {
            map.put("device_transparent_dialog_status", String.valueOf(c0hxy.a));
            map.put("device_time_lock_dialog_status", String.valueOf(this.f.c));
        }
        return map;
    }

    public final void LJJ(String str, JSONObject jSONObject) throws JSONException {
        C0HXY c0hxy = this.f;
        if (c0hxy != null) {
            Integer num = (Integer) ((HashMap) c0hxy.b).get(str);
            if (num == null) {
                num = -1;
            }
            add(jSONObject, "app_transparent_dialog_status", num.intValue());
            Integer num2 = (Integer) ((HashMap) this.f.d).get(str);
            if (num2 == null) {
                num2 = -1;
            }
            add(jSONObject, "app_time_lock_dialog_status", num2.intValue());
        }
        Iterator it = ((ArrayList) this.e).iterator();
        while (it.hasNext()) {
            if (TextUtils.equals(((C0HYP) it.next()).b, str)) {
                add(jSONObject, "app_lock_status", r1.a);
                return;
            }
        }
    }
}
