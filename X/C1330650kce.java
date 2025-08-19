package X;

import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.challenge.ui.CommerceChallengeFragment;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0kce, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1330650kce extends ViewPager.SimpleOnPageChangeListener {
    public int a;
    public final /* synthetic */ C1330610kca b;

    public C1330650kce(C1330610kca c1330610kca) {
        this.b = c1330610kca;
    }

    @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) throws JSONException {
        String strLLLLIL;
        Fragment item = this.b.LIZ().getItem(i);
        String strLLLLIL2 = null;
        if ((item instanceof CommerceChallengeFragment) && item != null) {
            final CommerceChallengeFragment commerceChallengeFragment = (CommerceChallengeFragment) item;
            TransmitHandler transmitHandler = new TransmitHandler();
            QmiHandler.setName2(transmitHandler, "CommerceChallengeFragment_brandSelect");
            transmitHandler.postDelayed(new Runnable() { // from class: X.0kct
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    commerceChallengeFragment.vV();
                }
            }, 100L);
        }
        Fragment item2 = this.b.LIZ().getItem(this.a);
        if ((item2 instanceof CommerceChallengeFragment) && item2 != null) {
            CommerceChallengeFragment commerceChallengeFragment2 = (CommerceChallengeFragment) item2;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("eventName", "brand_room_left");
                C1332610kfo c1332610kfo = commerceChallengeFragment2.g;
                if (c1332610kfo != null) {
                    strLLLLIL = c1332610kfo.LLLLIL();
                } else {
                    strLLLLIL = null;
                }
                jSONObject.put("reactId", strLLLLIL);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cha2.ui.com68", "bralef", "org/json/JSONException", ProfileManager.VERSION);
            }
            commerceChallengeFragment2.sendEventToFe("notification", jSONObject);
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("eventName", "challengeWebViewInvisible");
                C1332610kfo c1332610kfo2 = commerceChallengeFragment2.g;
                if (c1332610kfo2 != null) {
                    strLLLLIL2 = c1332610kfo2.LLLLIL();
                }
                jSONObject2.put("reactId", strLLLLIL2);
            } catch (JSONException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.cha2.ui.com68", "bralef", "org/json/JSONException", ProfileManager.VERSION);
            }
            commerceChallengeFragment2.sendEventToFe("notification", jSONObject2);
        }
        this.a = i;
    }
}
