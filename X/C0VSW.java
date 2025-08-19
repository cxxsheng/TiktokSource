package X;

import Y.AContinuationS267S0000000_19;
import Y.AObjectS113S0000000_19;
import android.text.TextUtils;
import bolts.Task;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.sdk.account.api.call.AbsApiCall;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.accountmanager.AccountManagerActivity;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;

/* renamed from: X.0VSW, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VSW extends AbsApiCall<BaseApiResponse> {
    public final /* synthetic */ CommonItemView c;
    public final /* synthetic */ String d;
    public final /* synthetic */ AccountManagerActivity e;

    @Override // com.bytedance.sdk.account.api.call.AbsApiCall
    public final void onResponse(BaseApiResponse baseApiResponse) {
        if (!this.e.isViewValid()) {
            return;
        }
        String strLIZ = C802260VSj.LIZ(this.c);
        if (baseApiResponse.success) {
            AccountManagerActivity accountManagerActivity = this.e;
            String str = this.d;
            CommonItemView commonItemView = this.c;
            commonItemView.setRightText(accountManagerActivity.getString(R.string.__res_0x7f1162fc));
            commonItemView.setTag("");
            if (TextUtils.equals(accountManagerActivity.getString(R.string.__res_0x7f1172b7), str) && ((Boolean) AwemePaasTargetUtilsKt.call(new AObjectS113S0000000_19(4))).booleanValue()) {
                commonItemView.setVisibility(8);
            }
            DmtToast.makePositiveToast(accountManagerActivity.getBaseContext(), R.string.__res_0x7f11b4c0).show();
            String strLIZ2 = C802260VSj.LIZ(commonItemView);
            if (TextUtils.equals(str, accountManagerActivity.getString(R.string.__res_0x7f118d07))) {
                accountManagerActivity.x.LIZLLL(accountManagerActivity.z);
                if (accountManagerActivity.g.getVisibility() == 0 && accountManagerActivity.g.LJIIIZ()) {
                    accountManagerActivity.w.LIZLLL(accountManagerActivity.y);
                }
            }
            C0VQW[] c0vqwArr = C0VQV.LIZLLL.LIZIZ;
            if (c0vqwArr != null) {
                String strLIZIZ = accountManagerActivity.s.LIZIZ(str, accountManagerActivity.f8380t);
                int length = c0vqwArr.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        break;
                    }
                    C0VQW c0vqw = c0vqwArr[i];
                    if (TextUtils.equals(c0vqw.LIZ, strLIZIZ)) {
                        c0vqw.LIZIZ = false;
                        accountManagerActivity.f8380t = false;
                        break;
                    }
                    i++;
                }
            }
            C800420VLh.LIZIZ().continueWithTask(new AContinuationS267S0000000_19(1), Task.UI_THREAD_EXECUTOR);
            C0VHQ.LIZLLL(0, 0, str, "");
            C802260VSj.LIZJ(strLIZ2, null, false, null, "success");
            return;
        }
        C0VHQ.LIZLLL(1, baseApiResponse.mDetailErrorCode, this.d, baseApiResponse.errorMsg);
        C802260VSj.LIZJ(strLIZ, baseApiResponse.errorMsg, false, Integer.valueOf(baseApiResponse.mDetailErrorCode), "fail");
        if (C0H79.LIZ(baseApiResponse.result, this.e, 0)) {
            return;
        }
        DmtToast.makeNegativeToast(this.e.getBaseContext(), R.string.__res_0x7f11b4bb).show();
    }

    public C0VSW(AccountManagerActivity accountManagerActivity, CommonItemView commonItemView, String str) {
        this.e = accountManagerActivity;
        this.c = commonItemView;
        this.d = str;
    }
}
