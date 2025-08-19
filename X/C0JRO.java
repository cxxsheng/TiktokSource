package X;

import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.IApiInvokeParam;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.cpapi.impl.intercept.BufferArrayBridgeShareRuntimeProvider;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppBrandLogger;
import java.util.concurrent.Callable;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0JRO, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JRO implements IApiInvokeParam {
    public final String LIZ;
    public JSONObject LIZIZ;
    public final Callable<JSONObject> LIZJ;

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.config.IApiInvokeParam
    public final SandboxJsonObject toJson() {
        LIZ();
        return new SandboxJsonObject(this.LIZIZ);
    }

    public final JSONObject LIZ() {
        if (this.LIZIZ == null) {
            synchronized (this) {
                if (this.LIZIZ == null) {
                    try {
                        if (TextUtils.isEmpty(this.LIZ)) {
                            Callable<JSONObject> callable = this.LIZJ;
                            if (callable != null) {
                                this.LIZIZ = callable.call();
                            } else {
                                this.LIZIZ = new JSONObject();
                            }
                        } else {
                            this.LIZIZ = new JSONObject(this.LIZ);
                        }
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.mi.me.m.ms.min50", "injd", "org/json/JSONException", ProfileManager.VERSION);
                        this.LIZIZ = new JSONObject();
                        AppBrandLogger.e("ApiInvokeParam", "ApiInvokeParam", e);
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.mi.me.m.ms.min50", "injd", "java/lang/Exception", ProfileManager.VERSION);
                        this.LIZIZ = new JSONObject();
                        AppBrandLogger.e("ApiInvokeParam", "ApiInvokeParam", e2);
                    }
                }
            }
        }
        return this.LIZIZ;
    }

    public C0JRO(BufferArrayBridgeShareRuntimeProvider.ByteBufferParam byteBufferParam) {
        this.LIZJ = byteBufferParam;
    }

    public C0JRO(JSONObject jSONObject) {
        this.LIZIZ = jSONObject;
    }

    public C0JRO(String str) {
        this.LIZ = str;
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.config.IApiInvokeParam
    public final Object getParam(String str, Class<?> cls) {
        Object objOpt = LIZ().opt(str);
        if (objOpt == JSONObject.NULL) {
            return null;
        }
        return objOpt;
    }

    public final void LIZIZ(String str, Object obj) throws JSONException {
        try {
            LIZ().put(str, obj);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.ms.min50", "pupar", "org/json/JSONException", ProfileManager.VERSION);
            AppBrandLogger.e("ApiInvokeParam", "Can't put param", str, obj);
        }
    }
}
