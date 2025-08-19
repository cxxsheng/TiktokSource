package X;

import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.134k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C199931134k implements InterfaceC19936012sd {
    public static final /* synthetic */ int g = 0;
    public boolean a;
    public boolean b;
    public long c = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
    public boolean d;
    public long e;
    public long f;

    public final void LIZ(int i) throws JSONException {
        this.e = C199926134f.LIZLLL("tracker_app_start_time");
        this.f = C199926134f.LIZLLL("tracker_app_end_time");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(Scene.SCENE_SERVICE, "app_use_time_tracker");
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("start_time", this.e);
        jSONObject2.put("end_time", this.f);
        jSONObject2.put("exit_type", i);
        jSONObject.put("predict", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ml_track_data_rpt", jSONObject, "com.ss.android.ugc.aweme.ml.feature.track.AppUseTimeTrackerImpl", "com.ss.android.ugc.aweme.ml.feature.track.AppUseTimeTrackerImpl", "onAppRestart", "(I)V", "0");
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.e = jCurrentTimeMillis;
        this.f = jCurrentTimeMillis;
        C199926134f.LJIIL("tracker_app_start_time", jCurrentTimeMillis);
        C199926134f.LJIIL("tracker_app_end_time", this.f);
    }

    @Override // X.InterfaceC19936012sd
    public void onSmartCommonEvent(String type, C19948512ue c19948512ue) throws JSONException {
        String aid;
        Aweme awemeLIZ;
        User author;
        Aweme awemeLIZ2;
        Intrinsics.checkNotNullParameter(type, "type");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onEvent type:");
        sb.append(type);
        sb.append(" aweme:");
        String nickname = null;
        if (c19948512ue != null && (awemeLIZ2 = C19947612uV.LIZ(c19948512ue)) != null) {
            aid = awemeLIZ2.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append('-');
        if (c19948512ue != null && (awemeLIZ = C19947612uV.LIZ(c19948512ue)) != null && (author = awemeLIZ.getAuthor()) != null) {
            nickname = author.getNickname();
        }
        sb.append(nickname);
        StringBuilderCache.release(sb);
        if (Intrinsics.areEqual(type, "app_back_quit")) {
            this.d = true;
            return;
        }
        if (!Intrinsics.areEqual(type, "app_background")) {
            return;
        }
        AppMonitor appMonitor = AppMonitor.INSTANCE;
        if (!appMonitor.isAppBackground()) {
            if (this.d) {
                LIZ(3);
            } else {
                long lastTimeEnterBackground = appMonitor.getLastTimeEnterBackground();
                if (lastTimeEnterBackground > 0 && System.currentTimeMillis() - lastTimeEnterBackground > this.c) {
                    LIZ(2);
                }
            }
            this.d = false;
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f = jCurrentTimeMillis;
        C199926134f.LJIIL("tracker_app_end_time", jCurrentTimeMillis);
    }
}
