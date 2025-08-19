package X;

import android.content.Context;
import android.text.StaticLayout;
import android.text.TextPaint;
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

/* renamed from: X.0e1z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1077280e1z extends AbstractC1506330pC0 {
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
    public C1077280e1z(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "poi_split_text_by_width";
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) throws JSONException {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        JSONObject jSONObject = new JSONObject();
        try {
            int iOptInt = params.optInt("maxWidth");
            String strOptString = params.optString("text");
            int iOptInt2 = params.optInt("fontSize", 0);
            if (iOptInt > 0 && strOptString != null && strOptString.length() != 0 && iOptInt2 > 0) {
                Context currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                if (currentActivity == null) {
                    currentActivity = AppContextManager.INSTANCE.getApplicationContext();
                }
                float fDip2Px = UIUtils.dip2Px(currentActivity, iOptInt);
                int length = strOptString.length();
                TextPaint textPaint = new TextPaint();
                textPaint.setTextSize(UIUtils.sp2px(currentActivity, iOptInt2));
                StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(strOptString, 0, length, textPaint, (int) fDip2Px);
                Intrinsics.checkNotNullExpressionValue(builderObtain, "obtain(...)");
                StaticLayout staticLayoutBuild = builderObtain.build();
                Intrinsics.checkNotNull(staticLayoutBuild);
                if (staticLayoutBuild.getLineCount() > 1) {
                    String strSubstring = strOptString.substring(0, staticLayoutBuild.getLineEnd(0));
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    jSONObject.put("code", 1);
                    jSONObject.put("splitStr", strSubstring);
                } else {
                    jSONObject.put("code", 1);
                    jSONObject.put("splitStr", strOptString);
                }
            } else {
                jSONObject.put("code", 0);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.br.met.poi123", "h", "java/lang/Exception", ProfileManager.VERSION);
            jSONObject.put("code", 0);
        }
        iReturn.onRawSuccess(jSONObject);
    }
}
