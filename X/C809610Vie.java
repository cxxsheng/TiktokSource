package X;

import android.content.Context;
import android.graphics.Paint;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Vie, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C809610Vie extends AbstractC1506330pC0 {
    public final String a;

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C809610Vie(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "poi_get_text_width";
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) throws JSONException {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        JSONObject jSONObject = new JSONObject();
        try {
            String strOptString = params.optString("text");
            int iOptInt = params.optInt("fontSize", 0);
            if (strOptString != null && strOptString.length() != 0 && iOptInt > 0) {
                Context currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                if (currentActivity == null) {
                    currentActivity = AppContextManager.INSTANCE.getApplicationContext();
                }
                Paint paint = new Paint();
                paint.setTextSize(UIUtils.sp2px(currentActivity, iOptInt) + 0.5f);
                int iPx2dip = UIUtils.px2dip(currentActivity, paint.measureText(strOptString));
                jSONObject.put("code", 1);
                jSONObject.put("width", iPx2dip);
            } else {
                jSONObject.put("code", 0);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.br.met.poi130", "h", "java/lang/Exception", ProfileManager.VERSION);
            jSONObject.put("code", 0);
        }
        iReturn.onRawSuccess(jSONObject);
    }
}
