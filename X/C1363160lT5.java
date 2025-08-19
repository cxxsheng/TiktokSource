package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.minigame.merge.views.AppbrandLiveWindow;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0lT5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final /* synthetic */ class C1363160lT5 implements InterfaceC1370680lfD {
    public final /* synthetic */ AppbrandLiveWindow LIZ;

    public /* synthetic */ C1363160lT5(AppbrandLiveWindow appbrandLiveWindow) {
        this.LIZ = appbrandLiveWindow;
    }

    @Override // X.InterfaceC1370680lfD
    public final void onEvent(JSONObject jSONObject) throws JSONException {
        AppbrandLiveWindow appbrandLiveWindow = this.LIZ;
        appbrandLiveWindow.getClass();
        try {
            jSONObject.put("window_status", appbrandLiveWindow.LJJIIZI);
            C485620IuL.LJII("mp_game_live_window_show", jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mi.me.vie3.app25", "lambda$reportWindowShowEvent$7", "org/json/JSONException", ProfileManager.VERSION);
        }
    }
}
