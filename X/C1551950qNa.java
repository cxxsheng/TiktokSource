package X;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.uikit.base.AbsActivity;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod;
import com.ss.android.ugc.aweme.update.SettingHelper;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qNa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1551950qNa extends BaseCommonJavaMethod {
    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public C1551950qNa(IESJsBridge iESJsBridge) {
        super(iESJsBridge);
    }

    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
    public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) throws JSONException {
        AbsActivity absActivity;
        boolean z;
        Context context = this.mContextRef.get();
        if (context instanceof AbsActivity) {
            absActivity = (AbsActivity) context;
        } else {
            absActivity = null;
        }
        int i = 1;
        if (absActivity != null) {
            new SettingHelper(absActivity, absActivity).LIZ();
            z = true;
        } else {
            z = false;
        }
        if (iReturn != null) {
            JSONObject jSONObject2 = new JSONObject();
            if (!z) {
                i = -1;
            }
            jSONObject2.put("code", i);
            iReturn.onRawSuccess(jSONObject2);
        }
    }
}
