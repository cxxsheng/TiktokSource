package X;

import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0V6P, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0V6P extends C0V73 {
    public final int LIZIZ;
    public final String LIZJ;
    public final JSONObject LIZLLL;

    @Override // X.C0V73
    public final boolean LIZ() {
        boolean z;
        if (this.LIZ.EV() != Step.PHONE_SMS_THIRD_LOGIN_FORCE_BIND && this.LIZ.EV() != Step.ONE_KEY_THIRD_LOGIN_FORCE_BIND) {
            z = false;
        } else {
            z = true;
        }
        LJFF(z);
        return true;
    }

    public final void LJFF(boolean z) {
        String strOptString;
        String strOptString2;
        FragmentActivity activity = this.LIZ.getActivity();
        if (activity != null) {
            JSONObject jSONObject = this.LIZLLL;
            String strOptString3 = null;
            if (jSONObject != null) {
                strOptString = jSONObject.optString("sec_info");
            } else {
                strOptString = null;
            }
            JSONObject jSONObject2 = this.LIZLLL;
            if (jSONObject2 != null) {
                strOptString2 = jSONObject2.optString("verify_ticket");
            } else {
                strOptString2 = null;
            }
            JSONObject jSONObject3 = this.LIZLLL;
            if (jSONObject3 != null) {
                strOptString3 = jSONObject3.optString("platform");
            }
            String strLIZ = C0VHK.LIZ(strOptString3);
            String str = "phone";
            if (TextUtils.isEmpty(strOptString) && TextUtils.isEmpty(strOptString2)) {
                if (z) {
                    Integer numValueOf = Integer.valueOf(this.LIZIZ);
                    String str2 = (String) this.LIZ.h.getValue();
                    String enterMethod = this.LIZ.getEnterMethod();
                    if (strLIZ.length() != 0) {
                        str = strLIZ;
                    }
                    C0VMF.LIZ(activity, strOptString2, strOptString, numValueOf, str2, enterMethod, str);
                    this.LIZ.GV();
                    return;
                }
                ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0V6Q
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C0V6P c0v6p = this.a;
                        c0v6p.LIZ.showErrorToast(c0v6p.LIZJ);
                        this.a.LIZ.GV();
                    }
                });
                return;
            }
            Integer numValueOf2 = Integer.valueOf(this.LIZIZ);
            String str3 = (String) this.LIZ.h.getValue();
            String enterMethod2 = this.LIZ.getEnterMethod();
            if (strLIZ.length() != 0) {
                str = strLIZ;
            }
            C0VMF.LIZ(activity, strOptString2, strOptString, numValueOf2, str3, enterMethod2, str);
            this.LIZ.GV();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0V6P(BaseAccountFlowFragment fragment, int i, String errorMsg, JSONObject jSONObject) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        this.LIZIZ = i;
        this.LIZJ = errorMsg;
        this.LIZLLL = jSONObject;
    }

    @Override // X.C0V73
    public final boolean LIZIZ(int i, String errorMsg, Scene scene, Step step, JSONObject jSONObject) {
        JSONObject jSONObject2 = jSONObject;
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(step, "step");
        if (CollectionsKt__CollectionsKt.listOf((Object[]) new Step[]{Step.ONE_KEY_VALIDATE_LOGIN, Step.ONE_KEY_SIM_SERIAL_LOGIN}).contains(step)) {
            LJFF(true);
            return true;
        }
        BaseAccountFlowFragment baseAccountFlowFragment = this.LIZ;
        if (jSONObject2 == null) {
            jSONObject2 = new JSONObject();
        }
        return baseAccountFlowFragment.onInterceptError(i, errorMsg, scene, step, jSONObject2);
    }
}
