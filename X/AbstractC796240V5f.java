package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0V5f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public abstract class AbstractC796240V5f extends C0V73 {
    public final JSONObject LIZIZ;

    public abstract void LJFF(FragmentActivity fragmentActivity, int i, String str);

    @Override // X.C0V73
    public final boolean LIZ() {
        Integer numLIZ;
        String strOptString;
        String strOptString2;
        FragmentActivity activity = this.LIZ.getActivity();
        if (activity == null || this.LIZIZ == null) {
            return true;
        }
        C0V5M c0v5m = (C0V5M) ViewModelProviders.of(activity).get(C0V5M.class);
        try {
            Gson gson = new Gson();
            String strOptString3 = this.LIZIZ.optString("bizErrData");
            String str = "";
            if (strOptString3 == null) {
                strOptString3 = "";
            }
            C796270V5i c796270V5i = (C796270V5i) gson.fromJson(strOptString3, C796270V5i.class);
            if (c796270V5i != null && (numLIZ = c796270V5i.LIZ()) != null) {
                int iIntValue = numLIZ.intValue();
                String strLIZIZ = c796270V5i.LIZIZ();
                if (strLIZIZ == null) {
                    strLIZIZ = "";
                }
                JSONObject jSONObject = new JSONObject(strLIZIZ);
                if (iIntValue == 1) {
                    strOptString = jSONObject.optString("block_title");
                    if (strOptString == null) {
                        strOptString = "";
                    }
                    strOptString2 = jSONObject.optString("block_content");
                    if (strOptString2 == null) {
                        strOptString2 = "";
                    }
                } else {
                    String strOptString4 = jSONObject.optString("auth_ticket");
                    if (strOptString4 == null) {
                        strOptString4 = "";
                    }
                    String strOptString5 = jSONObject.optString("country_code");
                    if (strOptString5 == null) {
                        strOptString5 = "";
                    }
                    String strOptString6 = jSONObject.optString("mobile");
                    if (strOptString6 == null) {
                        strOptString6 = "";
                    }
                    c0v5m.d.setValue("+" + strOptString5 + ' ' + strOptString6);
                    strOptString = "";
                    strOptString2 = "";
                    if (iIntValue != 1) {
                        MediatorLiveData<String> mediatorLiveData = c0v5m.a;
                        String strOptString7 = this.LIZIZ.optString("verify_ticket");
                        if (strOptString7 != null) {
                            str = strOptString7;
                        }
                        mediatorLiveData.setValue(str);
                        LJFF(activity, iIntValue, strOptString4);
                    }
                }
                C0V7I.LIZ(activity, strOptString, strOptString2);
                return true;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.n.err.abs90", "h", "java/lang/Exception", ProfileManager.VERSION);
            return true;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC796240V5f(BaseAccountFlowFragment fragment, JSONObject jSONObject) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZIZ = jSONObject;
    }
}
