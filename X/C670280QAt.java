package X;

import android.graphics.RectF;
import com.bytedance.android.livesdk.LIVE_PLAYER_VIEW_LAYOUT_CONFIG;
import com.bytedance.android.livesdk.config.ContentFrame;
import com.bytedance.android.livesdk.config.InteractPlayViewConfig;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0QAt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C670280QAt {
    public static final RectF LIZ = new RectF(0.0f, 0.0f, 1.0f, 1.0f);
    public static final List<Integer> LIZIZ = new ArrayList();

    public static RectF LIZ(int i, JSONObject jSONObject) {
        int length;
        double dOptDouble;
        double dOptDouble2;
        ContentFrame contentFrame;
        if (i != 2 && i != 6) {
            InteractPlayViewConfig interactPlayViewConfig = LIVE_PLAYER_VIEW_LAYOUT_CONFIG.INSTANCE.getValue().get(Integer.valueOf(i));
            if (interactPlayViewConfig != null && (contentFrame = interactPlayViewConfig.getContentFrame()) != null) {
                return new RectF(contentFrame.getX(), contentFrame.getY(), contentFrame.getX() + contentFrame.getW(), contentFrame.getY() + contentFrame.getH());
            }
        } else if (jSONObject.has("grids")) {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("grids");
            if (jSONArrayOptJSONArray != null) {
                length = jSONArrayOptJSONArray.length();
            } else {
                length = 0;
            }
            double dMin = 1.0d;
            double dMax = 0.0d;
            for (int i2 = 0; i2 < length; i2++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i2);
                if (jSONObjectOptJSONObject != null) {
                    dOptDouble = jSONObjectOptJSONObject.optDouble("y", 0.0d);
                    dOptDouble2 = jSONObjectOptJSONObject.optDouble("h", 0.0d);
                } else {
                    dOptDouble = 0.0d;
                    dOptDouble2 = 0.0d;
                }
                dMin = Math.min(dMin, dOptDouble);
                dMax = Math.max(dMin, dOptDouble + dOptDouble2);
            }
            return new RectF(0.0f, (float) dMin, 1.0f, (float) dMax);
        }
        return LIZ;
    }
}
