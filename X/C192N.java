package X;

import android.app.Activity;
import com.ss.android.excitingvideo.model.LiveAd;
import org.json.JSONObject;

/* renamed from: X.192N, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C192N implements C192L {
    public C192L LIZ;

    @Override // com.ss.android.excitingvideo.IOpenLiveListener
    public final boolean isLivePluginEnable() {
        C192L c192l = this.LIZ;
        if (c192l != null) {
            return c192l.isLivePluginEnable();
        }
        return false;
    }

    @Override // com.ss.android.excitingvideo.IOpenLiveListener
    public final void openLive(Activity activity, LiveAd liveAd, JSONObject jSONObject) {
        C192L c192l = this.LIZ;
        if (c192l != null) {
            c192l.openLive(activity, liveAd, jSONObject);
        }
    }
}
