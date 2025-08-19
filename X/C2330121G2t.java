package X;

import Y.AObjectS337S0100000_50;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.bytedance.ies.web.jsbridge.JsMsg;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.profile.model.SelectedLocationViewModel;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1G2t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2330121G2t implements IJavaMethod {
    public final C2330131G2u a;
    public final IESJsBridge b;
    public String c;

    /* JADX WARN: Type inference failed for: r0v0, types: [X.1G2u] */
    public C2330121G2t(final WeakReference<Context> weakReference, IESJsBridge iESJsBridge) {
        this.b = iESJsBridge;
        this.a = new AbstractC2330141G2v(weakReference) { // from class: X.1G2u
            @Override // X.AbstractC2330141G2v
            public final void LIZIZ(Object obj) throws JSONException {
                C2330121G2t c2330121G2t = this.LIZJ;
                c2330121G2t.getClass();
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("code", 1);
                    jSONObject.put("data", obj);
                    c2330121G2t.b.invokeJsCallback(c2330121G2t.c, jSONObject);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fe.met.h5s", "osu", "org/json/JSONException", ProfileManager.VERSION);
                    c2330121G2t.b.invokeJsCallback(c2330121G2t.c, null);
                }
            }

            @Override // X.AbstractC2330141G2v
            public final void LIZ(int i, String str) throws JSONException {
                C2330121G2t c2330121G2t = this.LIZJ;
                c2330121G2t.getClass();
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("code", i);
                    jSONObject.put("errorMsg", str);
                    c2330121G2t.b.invokeJsCallback(c2330121G2t.c, jSONObject);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fe.met.h5s", "ofai", "org/json/JSONException", ProfileManager.VERSION);
                    c2330121G2t.b.invokeJsCallback(c2330121G2t.c, null);
                }
            }
        };
    }

    @Override // com.bytedance.ies.web.jsbridge.IJavaMethod
    public final void call(JsMsg jsMsg, JSONObject jSONObject) {
        boolean z = false;
        jsMsg.needCallback = false;
        this.c = jsMsg.callback_id;
        C2330131G2u c2330131G2u = this.a;
        JSONObject jSONObject2 = jsMsg.params;
        Activity activityLIZ = C537890KwS.LIZ(c2330131G2u.LIZ);
        if (activityLIZ == null) {
            c2330131G2u.LIZ(-1, "handleJsInvoke's activity is null");
            return;
        }
        if (activityLIZ instanceof FragmentActivity) {
            FragmentActivity fragmentActivity = (FragmentActivity) activityLIZ;
            c2330131G2u.LIZIZ = (SelectedLocationViewModel) ViewModelProviders.of(fragmentActivity).get(SelectedLocationViewModel.class);
            DialogFragment dialogFragmentNewProfileEditLocationFragmentInstance = C19512111Fk.LIZIZ.newProfileEditLocationFragmentInstance("", fragmentActivity.getString(R.string.__res_0x7f117a88), new AObjectS337S0100000_50(c2330131G2u, 0));
            Bundle arguments = dialogFragmentNewProfileEditLocationFragmentInstance.getArguments();
            try {
                z = JSONObjectProtectorUtils.getBoolean(jSONObject2, "canChooseEmpty");
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fe.met.sel13", "hjsinv1", "org/json/JSONException", ProfileManager.VERSION);
            }
            arguments.putBoolean("hide_dont_set_location_item", !z);
            arguments.putBoolean("hide_cur_location_item_if_none", true);
            dialogFragmentNewProfileEditLocationFragmentInstance.setArguments(arguments);
            dialogFragmentNewProfileEditLocationFragmentInstance.setUserVisibleHint(true);
            dialogFragmentNewProfileEditLocationFragmentInstance.show(fragmentActivity.getSupportFragmentManager(), "ProfileEditLocation");
            return;
        }
        c2330131G2u.LIZ(-2, "activity is not instance of FragmentActivity");
    }
}
