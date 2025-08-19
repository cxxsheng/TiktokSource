package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.minigame.merge.views.AppbrandLiveWindow;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Inu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final /* synthetic */ class C481630Inu implements InterfaceC1370680lfD {
    public final /* synthetic */ AppbrandLiveWindow LIZ;
    public final /* synthetic */ boolean LIZIZ;

    public /* synthetic */ C481630Inu(AppbrandLiveWindow appbrandLiveWindow, boolean z) {
        this.LIZ = appbrandLiveWindow;
        this.LIZIZ = z;
    }

    @Override // X.InterfaceC1370680lfD
    public final void onEvent(JSONObject jSONObject) throws JSONException {
        String str;
        AppbrandLiveWindow appbrandLiveWindow = this.LIZ;
        boolean z = this.LIZIZ;
        appbrandLiveWindow.getClass();
        try {
            C481640Inv c481640Inv = appbrandLiveWindow.LJI;
            if (c481640Inv != null) {
                jSONObject.put("lottery_id", c481640Inv.LIZ);
            }
            if (z) {
                appbrandLiveWindow.LJJIIZ = System.currentTimeMillis();
                str = "mp_lottery_task_participate_start";
            } else {
                jSONObject.put("duration", System.currentTimeMillis() - appbrandLiveWindow.LJJIIZ);
                str = "mp_lottery_task_participate_end";
            }
            C485620IuL.LJII(str, jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mi.me.vie3.app25", "lambda$reportParticipateEvent$8", "org/json/JSONException", ProfileManager.VERSION);
        }
    }
}
