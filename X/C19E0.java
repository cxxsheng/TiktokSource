package X;

import android.app.Activity;
import com.ss.android.excitingvideo.model.LiveAd;
import org.json.JSONObject;

/* renamed from: X.19E0, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19E0 implements C192K {
    public static final C19E1 LIZIZ = new C19E1();
    public C192K LIZ;

    @Override // com.ss.android.excitingvideo.IOpenLiveListener
    public final boolean isLivePluginEnable() {
        C192K c192k = this.LIZ;
        if (c192k != null) {
            return c192k.isLivePluginEnable();
        }
        return false;
    }

    @Override // com.ss.android.excitingvideo.IOpenLiveListener
    public final void openLive(Activity activity, LiveAd liveAd, JSONObject jSONObject) {
        C192K c192k = this.LIZ;
        if (c192k != null) {
            c192k.openLive(activity, liveAd, jSONObject);
        }
    }
}
