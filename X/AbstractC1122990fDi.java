package X;

import android.app.Activity;
import android.content.Context;
import com.bytedance.sdk.bridge.model.IBridgeContext;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS1011S0100000_25;
import org.json.JSONObject;

/* renamed from: X.0fDi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public abstract class AbstractC1122990fDi extends AbstractC1106090emS {
    public abstract void LIZIZ(Context context, JSONObject jSONObject, Function3<? super Integer, ? super String, ? super JSONObject, Unit> function3);

    public final boolean LIZ(IBridgeContext iBridgeContext, JSONObject jSONObject) {
        Activity activity;
        if (iBridgeContext != null) {
            activity = iBridgeContext.getActivity();
        } else {
            activity = null;
        }
        LIZIZ(activity, jSONObject, new ALambdaS1011S0100000_25(iBridgeContext, 2));
        return false;
    }
}
