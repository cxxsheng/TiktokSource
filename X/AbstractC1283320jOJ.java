package X;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.bytedance.apm.ApmContext;
import com.bytedance.apm.core.ActivityLifeObserver;
import com.bytedance.apm.data.type.PerfData;
import com.bytedance.apm.logging.Logger;
import com.bytedance.apm.thread.AsyncEventManager;
import com.bytedance.apm.util.ListUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.news.common.service.manager.ServiceManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.services.apm.api.IActivityLifeObserver;
import com.bytedance.services.slardar.config.IConfigListener;
import com.bytedance.services.slardar.config.IConfigManager;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0jOJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public abstract class AbstractC1283320jOJ implements IActivityLifeObserver, IConfigListener, AsyncEventManager.IMonitorTimeTask {
    public boolean a;
    public boolean b;
    public boolean c;
    public boolean d;
    public String e;
    public boolean f;
    public long g;

    public void LIZ(JSONObject jSONObject) {
    }

    public abstract boolean LIZJ();

    public void LIZLLL() {
    }

    public void LJ() {
    }

    public void LJFF() {
    }

    public abstract long LJIIIIZZ();

    @Override // com.bytedance.services.apm.api.IActivityLifeObserver
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // com.bytedance.services.apm.api.IActivityLifeObserver
    public final void onActivityPause(Activity activity) {
    }

    @Override // com.bytedance.services.apm.api.IActivityLifeObserver
    public final void onActivityResume(Activity activity) {
    }

    @Override // com.bytedance.services.apm.api.IActivityLifeObserver
    public final void onActivityStarted(Activity activity) {
    }

    @Override // com.bytedance.services.apm.api.IActivityLifeObserver
    public final void onChange(Activity activity, Fragment fragment) {
    }

    public void onReady() {
        this.a = true;
        LJII();
    }

    public final void LJII() {
        if (!this.d) {
            this.d = true;
            if (LIZJ()) {
                AsyncEventManager.getInstance().addTimeTask(this);
            }
        }
        LJ();
        this.g = System.currentTimeMillis();
    }

    public final void LIZIZ() {
        if (this.c) {
            return;
        }
        if (!TextUtils.isEmpty(this.e)) {
            this.c = true;
            ActivityLifeObserver.getInstance().register(this);
            this.b = !ActivityLifeObserver.getInstance().isForeground();
            LIZLLL();
            ((IConfigManager) ServiceManager.getService(IConfigManager.class)).registerConfigListener(this);
            if (ApmContext.isDebugMode()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("perf init: ");
                sb.append(this.e);
                Logger.d("AbstractPerfCollector", StringBuilderCache.release(sb));
                return;
            }
            return;
        }
        throw new IllegalStateException("Must set collector Setting key, before init");
    }

    @Override // com.bytedance.services.apm.api.IActivityLifeObserver
    public void onFront(Activity activity) {
        this.b = false;
        if (ApmContext.isStopWhenBackground() && this.a) {
            LJII();
        }
    }

    @Override // com.bytedance.apm.thread.AsyncEventManager.IMonitorTimeTask
    public final void onTimeEvent(long j) {
        long jLJIIIIZZ = LJIIIIZZ();
        if (jLJIIIIZZ > 0 && j - this.g > jLJIIIIZZ && this.a) {
            LJ();
            this.g = System.currentTimeMillis();
        }
    }

    @Override // com.bytedance.services.apm.api.IActivityLifeObserver
    public void onBackground(Activity activity) {
        this.b = true;
        if (ApmContext.isStopWhenBackground()) {
            if (this.d) {
                this.d = false;
                if (LIZJ()) {
                    AsyncEventManager.getInstance().removeTimeTask(this);
                }
            }
            LJFF();
        }
    }

    public final void LJI(PerfData perfData) throws JSONException {
        String strArrayToString = ListUtils.arrayToString(C0HT8.LIZ().LIZ.toArray(), "#");
        if (TextUtils.isEmpty(strArrayToString)) {
            strArrayToString = ActivityLifeObserver.getInstance().getTopActivityClassName();
        }
        JSONObject jSONObject = perfData.LIZJ;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            if (TextUtils.isEmpty(strArrayToString)) {
                strArrayToString = ActivityLifeObserver.getInstance().getTopActivityClassName();
            }
            jSONObject.put(Scene.SCENE_SERVICE, strArrayToString);
            jSONObject.put("process_name", ApmContext.getCurrentProcessName());
            jSONObject.put("is_main_process", ApmContext.isMainProcess());
            if (jSONObject.isNull("is_front")) {
                jSONObject.put("is_front", ActivityLifeObserver.getInstance().isForeground());
            }
            perfData.LIZJ = jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.per1.CommonDataAssembly", "wrapPerfStatus", "org/json/JSONException", ProfileManager.VERSION);
        }
        perfData.LIZLLL = C0HT8.LIZ().LIZIZ(TextUtils.equals(perfData.serviceName, "memory"));
        C1284700jQX.LJI().LIZIZ(perfData);
    }

    @Override // com.bytedance.services.slardar.config.IConfigListener
    public final void onRefresh(JSONObject jSONObject, boolean z) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("performance_modules");
        if (jSONObjectOptJSONObject2 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject(this.e)) == null) {
            return;
        }
        boolean z2 = false;
        if (jSONObjectOptJSONObject.optInt("enable_upload", 0) == 1) {
            z2 = true;
        }
        this.f = z2;
        LIZ(jSONObjectOptJSONObject);
    }
}
