package X;

import android.graphics.Point;
import android.graphics.Rect;
import android.view.WindowManager;
import com.bytedance.common.push.ActivityLifecycleObserver;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Observable;
import java.util.Observer;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0HeF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C450160HeF extends AbstractC450020He1 implements Observer {
    @Override // X.AbstractC450020He1
    public final String LJJ() {
        return "app_position";
    }

    public final void LJJIIJ() throws JSONException {
        Rect launchSourceBounds = ActivityLifecycleObserver.getIns().getLaunchSourceBounds();
        if (launchSourceBounds != null) {
            WindowManager windowManager = (WindowManager) C0HAY.LIZ.getSystemService("window");
            Point point = new Point();
            windowManager.getDefaultDisplay().getRealSize(point);
            int i = point.x;
            int i2 = point.y;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[reportAppPositionSignal]deviceWidth:");
            sb.append(i);
            sb.append(" deviceHeight:");
            sb.append(i2);
            sb.append(" icon_widget:");
            sb.append(launchSourceBounds.width());
            sb.append(" icon_height:");
            sb.append(launchSourceBounds.height());
            C0HZA.LIZIZ("AppPositionReporter", StringBuilderCache.release(sb));
            JSONObject jSONObject = new JSONObject();
            add(jSONObject, "icon_left", launchSourceBounds.left);
            add(jSONObject, "icon_top", launchSourceBounds.top);
            add(jSONObject, "icon_right", launchSourceBounds.right);
            add(jSONObject, "icon_bottom", launchSourceBounds.bottom);
            add(jSONObject, "icon_width", launchSourceBounds.width());
            add(jSONObject, "icon_height", launchSourceBounds.height());
            add(jSONObject, "device_width", i);
            add(jSONObject, "device_height", i2);
            ((C449950Hdu) C0HZ3.LJIJJLI.LJIILL().getISignalReporter()).LJJ(this.a, "app_position", this.b, jSONObject);
        }
    }

    @Override // X.AbstractC450020He1
    public final void LJJII(String str, C450090He8 c450090He8) throws JSONException {
        super.LJJII(str, c450090He8);
        if (C0HBG.LIZ().c) {
            LJJIIJ();
        } else {
            C0HBG.LIZ().addObserver(this);
        }
    }

    @Override // java.util.Observer
    public final void update(Observable observable, Object obj) throws JSONException {
        if (!((Boolean) obj).booleanValue()) {
            C0HBG.LIZ().deleteObserver(this);
            LJJIIJ();
        }
    }
}
