package X;

import com.bytedance.apm.util.JsonUtils;
import com.bytedance.news.common.service.manager.ServiceManager;
import com.bytedance.services.slardar.config.IConfigListener;
import com.bytedance.services.slardar.config.IConfigManager;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* renamed from: X.0jPc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1284130jPc implements IConfigListener {
    public static volatile C1284130jPc e;
    public static final AtomicBoolean f = new AtomicBoolean(false);
    public boolean a;
    public boolean b = true;
    public JSONObject c;
    public JSONObject d;

    @Override // com.bytedance.services.slardar.config.IConfigListener
    public final void onReady() {
    }

    public static C1284130jPc LIZ() {
        IConfigManager iConfigManager;
        if (e == null) {
            synchronized (C1284130jPc.class) {
                if (e == null) {
                    e = new C1284130jPc();
                }
            }
        }
        AtomicBoolean atomicBoolean = f;
        if (!atomicBoolean.get() && (iConfigManager = (IConfigManager) ServiceManager.getService(IConfigManager.class)) != null) {
            atomicBoolean.set(true);
            iConfigManager.registerConfigListener(e);
        }
        return e;
    }

    @Override // com.bytedance.services.slardar.config.IConfigListener
    public final void onRefresh(JSONObject jSONObject, boolean z) {
        this.b = JsonUtils.optBoolean(jSONObject, "tracing", "enable_open", true);
        if (!this.a) {
            this.c = JsonUtils.optJSONObject(jSONObject, "tracing", "allow_service_list");
            this.d = JsonUtils.optJSONObject(jSONObject, "tracing", "allow_error_list");
            this.a = true;
        }
    }
}
