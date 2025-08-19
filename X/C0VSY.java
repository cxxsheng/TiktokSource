package X;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.accountmanager.AccountManagerActivity;
import com.ss.android.ugc.aweme.account.business.login.authorize.AuthorizeActivity;
import com.ss.android.ugc.aweme.account.ui.dialog.AwemeLoadingDialog;
import io.reactivex.disposables.CompositeDisposable;

/* renamed from: X.0VSY, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VSY {
    public C0VSZ LIZ;
    public AccountManagerActivity LIZIZ;
    public final CompositeDisposable LIZLLL = new CompositeDisposable();
    public final InterfaceC795370V1w LIZJ = C0VF9.LJII();

    public C0VSY(AccountManagerActivity accountManagerActivity) {
        this.LIZIZ = accountManagerActivity;
    }

    public final void LIZ(int i, String str) {
        AccountManagerActivity accountManagerActivity = this.LIZIZ;
        if (accountManagerActivity == null) {
            return;
        }
        accountManagerActivity.B = AwemeLoadingDialog.show((Context) accountManagerActivity, accountManagerActivity.getString(R.string.__res_0x7f115dd2));
        Intent intent = new Intent(this.LIZIZ, (Class<?>) AuthorizeActivity.class);
        intent.putExtra("platform", str);
        intent.putExtra("is_login", false);
        intent.putExtra("IS_AUTHORIZE_ONLY", false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(this.LIZIZ, intent, i);
    }

    public final String LIZIZ(String str, boolean z) {
        String string;
        String string2;
        String string3;
        AccountManagerActivity accountManagerActivity = this.LIZIZ;
        String string4 = "";
        if (accountManagerActivity == null) {
            string = "";
        } else {
            string = accountManagerActivity.getString(R.string.__res_0x7f11b8a1);
        }
        if (TextUtils.equals(str, string)) {
            return "weixin";
        }
        AccountManagerActivity accountManagerActivity2 = this.LIZIZ;
        if (accountManagerActivity2 == null) {
            string2 = "";
        } else {
            string2 = accountManagerActivity2.getString(R.string.__res_0x7f1172b7);
        }
        if (TextUtils.equals(str, string2)) {
            return "qzone_sns";
        }
        AccountManagerActivity accountManagerActivity3 = this.LIZIZ;
        if (accountManagerActivity3 == null) {
            string3 = "";
        } else {
            string3 = accountManagerActivity3.getString(R.string.__res_0x7f1183eb);
        }
        if (TextUtils.equals(str, string3)) {
            return "sina_weibo";
        }
        AccountManagerActivity accountManagerActivity4 = this.LIZIZ;
        if (accountManagerActivity4 != null) {
            string4 = accountManagerActivity4.getString(R.string.__res_0x7f118d07);
        }
        if (TextUtils.equals(str, string4)) {
            if (z) {
                return "toutiao";
            }
            return "toutiao_v2";
        }
        return null;
    }
}
