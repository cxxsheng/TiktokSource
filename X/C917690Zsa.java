package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import io.reactivex.functions.Consumer;
import java.util.HashMap;

/* renamed from: X.0Zsa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C917690Zsa implements Consumer<Boolean> {
    public boolean a;
    public long b;
    public String c = "";
    public String d = "";

    @Override // io.reactivex.functions.Consumer
    public final void accept(Boolean bool) {
        Boolean bool2 = bool;
        if (this.a && bool2 != null && bool2.booleanValue()) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.b;
            HashMap map = new HashMap();
            String str = ProfileManager.VERSION;
            map.put(Scene.SCENE_SERVICE, ProfileManager.VERSION);
            map.put("time", String.valueOf(jCurrentTimeMillis));
            String str2 = this.c;
            str2.toString();
            map.put("type", str2);
            map.put("detail", this.d);
            if (jCurrentTimeMillis > 5000) {
                str = "0";
            }
            map.put("result", str);
            map.put("exit", "0");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_use_behavior_recognition", map, "com.ss.android.ugc.aweme.live.feedpage.LogConsumer", "com.ss.android.ugc.aweme.live.feedpage.LogConsumer", "accept", "(Ljava/lang/Boolean;)V", "0");
            this.a = false;
        }
    }
}
