package X;

import com.bytedance.android.annie.bridge.JSBridgeManager;
import com.bytedance.android.annie.bridge.method.audio.AsrStateChangeEvent;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONException;

/* renamed from: X.1E4T, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1E4T implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C1E4V a;
    public final /* synthetic */ AsrStateChangeEvent.Type b;
    public final /* synthetic */ String c;
    public final /* synthetic */ Boolean d;

    public C1E4T(C1E4V c1e4v, AsrStateChangeEvent.Type type, String str, Boolean bool) {
        this.a = c1e4v;
        this.b = type;
        this.c = str;
        this.d = bool;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        JSBridgeManager jSBridgeManager = this.a.a;
        if (jSBridgeManager != null) {
            AsrStateChangeEvent asrStateChangeEvent = new AsrStateChangeEvent();
            AsrStateChangeEvent.Type type = this.b;
            String str = this.c;
            Boolean bool = this.d;
            asrStateChangeEvent.LIZJ(type);
            asrStateChangeEvent.LIZIZ(str);
            asrStateChangeEvent.LIZ(bool);
            jSBridgeManager.sendJSEvent("asrStateChange", asrStateChangeEvent.LIZLLL());
        }
    }
}
