package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.minigame.merge.views.AppbrandLiveWindow;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0lT7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final /* synthetic */ class C1363180lT7 implements InterfaceC1370680lfD {
    public final /* synthetic */ AppbrandLiveWindow LIZ;
    public final /* synthetic */ String LIZIZ;

    public /* synthetic */ C1363180lT7(AppbrandLiveWindow appbrandLiveWindow, String str) {
        this.LIZ = appbrandLiveWindow;
        this.LIZIZ = str;
    }

    @Override // X.InterfaceC1370680lfD
    public final void onEvent(JSONObject jSONObject) throws JSONException {
        AppbrandLiveWindow appbrandLiveWindow = this.LIZ;
        String str = this.LIZIZ;
        appbrandLiveWindow.getClass();
        try {
            jSONObject.put("click_type", str);
            jSONObject.put("duration", String.valueOf(System.currentTimeMillis() - appbrandLiveWindow.LJJ));
            jSONObject.put("window_status", appbrandLiveWindow.LJJIIZI);
            AppbrandLiveWindow.LJI(jSONObject);
            C485620IuL.LJII("mp_game_live_window_click", jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mi.me.vie3.app25", "lambda$reportWindowClickEvent$6", "org/json/JSONException", ProfileManager.VERSION);
        }
    }
}
