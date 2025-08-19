package X;

import com.GlobalProxyLancet;
import com.bytedance.android.monitorV2.util.JsonUtils;
import com.lynx.tasm.EventEmitter;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.event.LynxDetailEvent;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1GZC, reason: invalid class name */
/* loaded from: classes48.dex */
public class C1GZC {
    public final String LIZ;
    public final int LIZIZ;
    public String LIZJ;
    public final WeakReference<LynxContext> LIZLLL;

    public final void LIZIZ(JSONObject category) {
        EventEmitter eventEmitter;
        Intrinsics.checkNotNullParameter(category, "category");
        LynxContext lynxContext = this.LIZLLL.get();
        if (lynxContext != null && (eventEmitter = lynxContext.getEventEmitter()) != null) {
            LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(this.LIZIZ, "errorReport");
            lynxDetailEvent.addDetail("category", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(category));
            eventEmitter.sendCustomEvent(lynxDetailEvent);
        }
    }

    public C1GZC(LynxContext lynxContext, int i) {
        Intrinsics.checkNotNullParameter(lynxContext, "lynxContext");
        this.LIZ = "x_audio_error";
        this.LIZIZ = i;
        this.LIZLLL = new WeakReference<>(lynxContext);
    }

    public static void LIZ(JSONObject jsonOb, String key, String str) {
        Intrinsics.checkNotNullParameter(jsonOb, "jsonOb");
        Intrinsics.checkNotNullParameter(key, "key");
        JsonUtils.safePut(jsonOb, key, str);
    }
}
