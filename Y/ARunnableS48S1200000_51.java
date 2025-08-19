package Y;

import com.bytedance.android.monitorV2.webview.NavigationDataManager;
import com.bytedance.android.monitorV2.webview.WebViewMonitorJsBridge;
import com.bytedance.ies.xelement.alphavideo.LynxAlphaVideo;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public class ARunnableS48S1200000_51 implements Runnable {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    public static final void run$0(ARunnableS48S1200000_51 aRunnableS48S1200000_51) {
        LynxAlphaVideo.m476sendEventAsync$lambda25((LynxAlphaVideo) aRunnableS48S1200000_51.l1, aRunnableS48S1200000_51.s0, (Map) aRunnableS48S1200000_51.l2);
    }

    public static final void run$1(ARunnableS48S1200000_51 aRunnableS48S1200000_51) throws JSONException {
        WebViewMonitorJsBridge.lambda$config$0((NavigationDataManager) aRunnableS48S1200000_51.l1, aRunnableS48S1200000_51.s0, (JSONObject) aRunnableS48S1200000_51.l2);
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public ARunnableS48S1200000_51(Object obj, String str, Object obj2, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
        this.l2 = obj2;
    }
}
