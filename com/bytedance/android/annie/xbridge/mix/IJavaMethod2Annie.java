package com.bytedance.android.annie.xbridge.mix;

import X.InterfaceC1217260hfl;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.utils.KitType;
import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.bytedance.ies.web.jsbridge.JsMsg;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public abstract class IJavaMethod2Annie extends BaseBridgeMethod {
    public IJavaMethod a;
    public boolean b;

    public abstract IJavaMethod createIJavaMethod(ContextProviderFactory contextProviderFactory);

    @Override // com.bytedance.android.annie.xbridge.mix.BaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final IJavaMethod getMethod() {
        return this.a;
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public boolean getNeedCallback() {
        return this.b;
    }

    public final void setMethod(IJavaMethod iJavaMethod) {
        this.a = iJavaMethod;
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod
    public void setNeedCallback(boolean z) {
        this.b = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IJavaMethod2Annie(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.b = true;
    }

    @Override // com.bytedance.android.annie.xbridge.mix.BaseBridgeMethod
    public void handle(JSONObject params, InterfaceC1217260hfl iReturn) throws JSONException {
        KitType kitType;
        IKitViewService kitView;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        JSONObject jSONObject = new JSONObject();
        JsMsg jsMsg = new JsMsg();
        jsMsg.params = params;
        jsMsg.func = getName();
        if (this.a == null) {
            this.a = createIJavaMethod(getContextProviderFactory());
        }
        try {
            IJavaMethod iJavaMethod = this.a;
            Intrinsics.checkNotNull(iJavaMethod);
            iJavaMethod.call(jsMsg, jSONObject);
            setNeedCallback(jsMsg.needCallback);
            IBulletContainer iBulletContainer = (IBulletContainer) getContextProviderFactory().provideInstance(IBulletContainer.class);
            if (iBulletContainer != null && (kitView = iBulletContainer.getKitView()) != null) {
                kitType = kitView.getKitType();
            } else {
                kitType = null;
            }
            if (kitType == KitType.LYNX) {
                Object objRemove = jSONObject.remove("code");
                jSONObject.remove("__data");
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("data", jSONObject);
                jSONObject2.put("__msg_type", "callback");
                String strOptString = jSONObject.optString("__callback_id", "0");
                Intrinsics.checkNotNullExpressionValue(strOptString, "res.optString(\"__callback_id\", \"0\")");
                jSONObject2.put("eventId", Long.parseLong(strOptString));
                jSONObject2.put("__callback_id", "0");
                jSONObject2.put("code", objRemove);
                iReturn.onRawSuccess(jSONObject2);
                return;
            }
            iReturn.onRawSuccess(jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ann.xb.mix1.ij", "h", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[IJavaMethod2Annie]： ");
            sb.append(e.getMessage());
            iReturn.onFailed(StringBuilderCache.release(sb));
        }
    }
}
