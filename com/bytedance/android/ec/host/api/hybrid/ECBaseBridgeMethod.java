package com.bytedance.android.ec.host.api.hybrid;

import android.content.Context;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ec.base.log.ECBaseExceptionMonitor;
import com.bytedance.android.ec.model.hybrid.IECBridgeMethod;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public abstract class ECBaseBridgeMethod implements IECBridgeMethod, ByteXGenericLifecycleObserver {
    public IECBridgeMethod.Access access = IECBridgeMethod.Access.PRIVATE;
    public WeakReference<CallContext> mCallContext;
    public WeakReference<Context> mContextRef;
    public IECBridgeMethod.IEventSender mEventSender;

    /* loaded from: classes53.dex */
    public interface IReturn {
        void onFailed(int i, String str);

        void onRawSuccess(JSONObject jSONObject);

        void onSuccess(Object obj);

        void onSuccess(Object obj, int i, String str);
    }

    public abstract void handle(JSONObject jSONObject, IReturn iReturn);

    public void handleWithCallContext(JSONObject params, IReturn iReturn, CallContext callContext) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
    }

    public final void onActivityResult() {
    }

    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
    public void release() {
    }

    @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
    public IECBridgeMethod.Access getAccess() {
        return this.access;
    }

    public final Context getContext() {
        WeakReference<Context> weakReference = this.mContextRef;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public final ECBaseBridgeExtra getECBaseBridgeExtraParams() {
        View hybridView;
        CallContext callContext;
        WeakReference<CallContext> weakReference = this.mCallContext;
        if (weakReference != null && (callContext = weakReference.get()) != null) {
            hybridView = callContext.getHybridView();
        } else {
            hybridView = null;
        }
        return new ECBaseBridgeExtra(hybridView);
    }

    public void setAccess(IECBridgeMethod.Access access) {
        Intrinsics.checkNotNullParameter(access, "<set-?>");
        this.access = access;
    }

    public final void sendEvent(String name, JSONObject params) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(params, "params");
        IECBridgeMethod.IEventSender iEventSender = this.mEventSender;
        if (iEventSender != null) {
            iEventSender.sendEvent(name, params);
        }
    }

    @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
    public void handle(Context context, JSONObject params, final IECBridgeMethod.ICallback callback, IECBridgeMethod.IEventSender eventSender, Object obj) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(eventSender, "eventSender");
        if (context != null) {
            this.mContextRef = new WeakReference<>(context);
        }
        boolean z = obj instanceof CallContext;
        if (z && obj != null) {
            this.mCallContext = new WeakReference<>(obj);
        }
        this.mEventSender = eventSender;
        IReturn iReturn = new IReturn() { // from class: X.0qHh
            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod.IReturn
            public final void onRawSuccess(JSONObject jSONObject) {
                if (jSONObject != null) {
                    try {
                        callback.onComplete(jSONObject);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.e.hos.api.hy.ECBaseBridgeMethod$handle$iReturn$1", "onRawSuccess", "org/json/JSONException", ProfileManager.VERSION);
                        ECBaseExceptionMonitor.INSTANCE.ensureNotReachHere(e);
                    }
                }
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod.IReturn
            public final void onSuccess(Object obj2) throws JSONException {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("code", 1);
                    jSONObject.put("data", obj2);
                    callback.onComplete(jSONObject);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.e.hos.api.hy.ECBaseBridgeMethod$handle$iReturn$1", "osu", "org/json/JSONException", ProfileManager.VERSION);
                    ECBaseExceptionMonitor.INSTANCE.ensureNotReachHere(e);
                }
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod.IReturn
            public final void onFailed(int i, String str) {
                IECBridgeMethod.ICallback iCallback = callback;
                if (str == null) {
                    str = "";
                }
                iCallback.onError(i, str);
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod.IReturn
            public final void onSuccess(Object obj2, int i, String str) throws JSONException {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("code", i);
                    jSONObject.put("msg", str);
                    jSONObject.put("data", obj2);
                    callback.onComplete(jSONObject);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.e.hos.api.hy.ECBaseBridgeMethod$handle$iReturn$1", "osu", "org/json/JSONException", ProfileManager.VERSION);
                    ECBaseExceptionMonitor.INSTANCE.ensureNotReachHere(e);
                }
            }
        };
        handle(params, iReturn);
        if (z && obj != null) {
            handleWithCallContext(params, iReturn, (CallContext) obj);
        }
    }
}
