package X;

import androidx.fragment.app.Fragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feedliveshare.api.model.FsMonitorScene;
import com.ss.android.ugc.aweme.feedliveshare.impl.FeedLiveShareServiceImpl;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.147T, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C147T {
    public FsMonitorScene LIZ = FsMonitorScene.LIVE;
    public String LIZIZ;
    public JSONObject LIZJ;
    public JSONObject LIZLLL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FsMonitorParam(scene=");
        sb.append(this.LIZ);
        sb.append(", serviceName=");
        sb.append(this.LIZIZ);
        sb.append(", category=");
        sb.append((Object) null);
        sb.append(", extraLog=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void LIZIZ(Fragment frgt) {
        FsMonitorScene scene;
        Intrinsics.checkNotNullParameter(frgt, "frgt");
        if (FeedLiveShareServiceImpl.LJIIL().LJII().LLLILZ(frgt)) {
            scene = FsMonitorScene.VOIP;
        } else {
            scene = FsMonitorScene.LIVE;
        }
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = scene;
    }

    public final void LIZJ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ.getPrefix());
        sb.append(str);
        this.LIZIZ = StringBuilderCache.release(sb);
    }

    public final void LIZ(Object obj, String str) throws JSONException {
        if (this.LIZJ == null) {
            this.LIZJ = new JSONObject();
            JSONObject jSONObject = new JSONObject();
            this.LIZLLL = jSONObject;
            JSONObject jSONObject2 = this.LIZJ;
            if (jSONObject2 != null) {
                jSONObject2.put(MiPushMessage.KEY_EXTRA, jSONObject);
            }
            if (this.LIZ == FsMonitorScene.LIVE) {
                JSONObject jSONObject3 = this.LIZLLL;
                if (jSONObject3 != null) {
                    jSONObject3.put("status_code", 0);
                }
                JSONObject jSONObject4 = this.LIZLLL;
                if (jSONObject4 != null) {
                    jSONObject4.put("status_msg", "");
                }
            }
        }
        JSONObject jSONObject5 = this.LIZLLL;
        if (obj != null && jSONObject5 != null) {
            jSONObject5.put(str, String.valueOf(obj));
        }
    }
}
