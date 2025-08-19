package X;

import android.text.TextUtils;
import com.bytedance.common.utility.Logger;
import com.bytedance.frameworks.baselib.network.http.exception.DroppedByThrottleControlException;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.ttnet.priority.TTHttpCallPriorityControl;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.1A55, reason: invalid class name */
/* loaded from: classes41.dex */
public final class C1A55 {
    public final Set<String> LIZ = new CopyOnWriteArraySet();

    public final void LIZIZ(Request request) {
        if (!TTHttpCallPriorityControl.LIZLLL(request.getPath(), this.LIZ)) {
            return;
        }
        Logger.debug();
        throw new DroppedByThrottleControlException();
    }

    public final void LIZ(JSONObject jSONObject) {
        ((CopyOnWriteArraySet) this.LIZ).clear();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("dl");
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                String strOptString = jSONArrayOptJSONArray.optString(i);
                if (!TextUtils.isEmpty(strOptString)) {
                    ((CopyOnWriteArraySet) this.LIZ).add(strOptString);
                }
            }
        }
    }
}
