package X;

import android.content.Context;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.jarvis.core.scene.SceneMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.io.File;
import java.util.Collections;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ikf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1258740ikf extends SceneMonitor {
    public static final C1258740ikf j = new C1258740ikf();
    public volatile long g;
    public volatile long h;
    public volatile long i;

    @Override // com.bytedance.jarvis.core.scene.SceneMonitor
    public final int LIZLLL() {
        return CameraPositionSearchWaitTime.DEFAULT;
    }

    @Override // com.bytedance.jarvis.core.scene.SceneMonitor
    public final int LJ() {
        return 5000;
    }

    @Override // com.bytedance.jarvis.core.scene.SceneMonitor
    public final void LJIIIIZZ() {
    }

    @Override // com.bytedance.jarvis.core.scene.SceneMonitor
    public final void LJIIJJI(long j2, String str) {
    }

    @Override // com.bytedance.jarvis.core.scene.SceneMonitor
    public final List<String> LIZIZ() {
        return Collections.singletonList("cprf_jarvis_sampling");
    }

    @Override // com.bytedance.jarvis.core.scene.SceneMonitor
    public final boolean LJIIL() {
        if (Build.VERSION.SDK_INT < 24) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.jarvis.core.scene.SceneMonitor
    public final String LIZJ() {
        Context contextLIZ = C1260390inK.LIZ();
        if (contextLIZ == null) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(contextLIZ).getAbsolutePath());
        sb.append("/jarvis/anr/");
        sb.append(this.g);
        String strRelease = StringBuilderCache.release(sb);
        File file = new File(strRelease);
        if (!file.exists()) {
            file.mkdirs();
        }
        return strRelease;
    }

    @Override // com.bytedance.jarvis.core.scene.SceneMonitor
    public final JSONObject LJIIJ(int i, long j2, String str) throws JSONException {
        try {
            JSONObject jSONObjectLIZ = C1260330inE.LIZ(i, j2, str);
            if ("cprf_jarvis_sampling".equals(str)) {
                jSONObjectLIZ.put("anrUtcTimeMs", this.h);
                jSONObjectLIZ.put("anrUptimeMs", this.i);
                jSONObjectLIZ.put("version", 4);
            }
            return jSONObjectLIZ;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ja.co.sce.mon.ANRMonitor", "onFlushExtra", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }
}
