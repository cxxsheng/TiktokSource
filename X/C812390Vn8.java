package X;

import Y.AObjectS191S0200000_19;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.login.PushLoginActivity;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import java.util.ArrayList;

/* renamed from: X.0Vn8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public class C812390Vn8 implements AccountProxyService.OnLoginCallback {
    public final /* synthetic */ Bundle a;
    public final /* synthetic */ String b;
    public final /* synthetic */ Intent c;
    public final /* synthetic */ Intent d;
    public final /* synthetic */ Intent e;
    public final /* synthetic */ ArrayList f;
    public final /* synthetic */ RecordConfig g;
    public final /* synthetic */ Creation h;
    public final /* synthetic */ PushLoginActivity i;

    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
    public final void onResultOK() {
        if (this.a != null && !TextUtils.isEmpty(this.b)) {
            if (TextUtils.equals(this.b, AccountProxyService.userService().getCurUserId())) {
                this.a.putBoolean("login_jump", true);
                this.a.putParcelable("push_intent", this.c);
                C809930VjA.LIZJ(this.a);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this.i, this.d);
            }
            this.i.finish();
            return;
        }
        boolean booleanExtra = this.i.getIntent().getBooleanExtra("is_build_from_smart_router", false);
        if (booleanExtra && (TextUtils.isEmpty(this.b) || this.b.equals(AccountProxyService.userService().getCurUserId()))) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("is SmartIntent: ");
            sb.append(booleanExtra);
            AccountLog.LIZIZ(StringBuilderCache.release(sb));
            Intent intent = this.e;
            if (intent != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this.i, intent);
            } else {
                ArrayList arrayList = this.f;
                if (arrayList != null && arrayList.size() > 1) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("intentList size: ");
                    sb2.append(this.f.size());
                    AccountLog.LIZIZ(StringBuilderCache.release(sb2));
                    PushLoginActivity pushLoginActivity = this.i;
                    ArrayList arrayList2 = this.f;
                    pushLoginActivity.startActivities((Intent[]) arrayList2.toArray(new Intent[arrayList2.size()]));
                }
            }
        }
        if (this.g != null) {
            AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi();
            asyncServiceAsyncSpi.withDialog(this.i);
            asyncServiceAsyncSpi.execute(new AObjectS191S0200000_19(this.g, this, 6));
        } else if (this.h != null) {
            AsyncService<IExternalService> asyncServiceAsyncSpi2 = IExternalService.Companion.asyncSpi();
            asyncServiceAsyncSpi2.withDialog(this.i);
            asyncServiceAsyncSpi2.execute(new AObjectS191S0200000_19(this.h, this, 7));
        }
        this.i.finish();
    }

    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
    public final void onResultCancelled(Bundle bundle) {
        this.i.finish();
    }

    public C812390Vn8(PushLoginActivity pushLoginActivity, Bundle bundle, String str, Intent intent, Intent intent2, Intent intent3, ArrayList arrayList, RecordConfig recordConfig, Creation creation) {
        this.i = pushLoginActivity;
        this.a = bundle;
        this.b = str;
        this.c = intent;
        this.d = intent2;
        this.e = intent3;
        this.f = arrayList;
        this.g = recordConfig;
        this.h = creation;
    }
}
