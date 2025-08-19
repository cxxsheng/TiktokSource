package X;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Intent;
import androidx.fragment.app.Fragment;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.Disposable;
import org.json.JSONObject;

/* renamed from: X.0nuh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1457160nuh extends BaseStatefulMethod<JSONObject, C1457190nuk> {
    public Disposable a;
    public Fragment b;
    public ProgressDialog c;
    public CallContext d;
    public TokenCert e = TokenCert.with("bpea-live_uploadVideo_jsb_upload_video_method");

    public final void LJIIIIZZ() {
        ProgressDialog progressDialog = this.c;
        if (progressDialog != null) {
            progressDialog.dismiss();
            this.c = null;
        }
        finishWithFailure();
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
        Disposable disposable = this.a;
        if (disposable != null) {
            disposable.dispose();
        }
        this.b = null;
        this.d = null;
    }

    public C1457160nuh(Fragment fragment) {
        this.b = fragment;
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(JSONObject jSONObject, final CallContext callContext) {
        final JSONObject jSONObject2 = jSONObject;
        this.d = callContext;
        int iOptInt = jSONObject2.optInt("action_type", 0);
        String strOptString = jSONObject2.optString("token", "");
        if (strOptString != null && !strOptString.isEmpty()) {
            this.e = TokenCert.with(strOptString);
        }
        if (iOptInt == 0) {
            Activity activity = (Activity) callContext.getContext();
            SettingKey<Boolean> settingKey = C0WW3.LIZ;
            new C21244117y8(activity).LIZIZ(new InterfaceC1774330wAG() { // from class: X.0nuj
                @Override // X.InterfaceC1774330wAG
                public final void LIZ(String... strArr) {
                    UIUtils.displayToastWithIcon(callContext.getContext(), R.drawable.__res_0x7f08667c, R.string.__res_0x7f119482);
                    this.LIZJ.finishWithFailure();
                }

                @Override // X.InterfaceC1774330wAG
                public final void LIZJ(String... strArr) {
                    int iOptInt2 = jSONObject2.optInt("duration_limit", 10);
                    Intent intent = new Intent("android.media.action.VIDEO_CAPTURE");
                    intent.putExtra("android.intent.extra.durationLimit", iOptInt2);
                    intent.putExtra("android.intent.extra.videoQuality", 1);
                    Fragment fragment = this.LIZJ.b;
                    if (fragment != null) {
                        if (fragment.getActivity() == null) {
                            this.LIZJ.finishWithFailure();
                        } else {
                            this.LIZJ.b.startActivityForResult(intent, 9001);
                        }
                    }
                }
            }, null, this.e, "android.permission.CAMERA");
        } else {
            if (iOptInt != 1) {
                return;
            }
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("video/*");
            Fragment fragment = this.b;
            if (fragment == null) {
                return;
            }
            if (fragment.getActivity() == null) {
                finishWithFailure();
            } else {
                this.b.startActivityForResult(intent, 9002);
            }
        }
    }
}
