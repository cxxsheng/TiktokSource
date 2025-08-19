package X;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.account.business.updatepassword.DYUpdatePasswordActivity;
import com.ss.android.ugc.aweme.account.service.IAccountService;

/* renamed from: X.0VLo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C800490VLo implements InterfaceC800500VLp, ByteXGenericLifecycleObserver {
    public LifecycleOwner a;
    public IAccountService.OnLoginAndLogoutResult b;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        LifecycleOwner lifecycleOwner = this.a;
        if (lifecycleOwner != null) {
            lifecycleOwner.getLifecycle().removeObserver(this);
        }
        this.b = null;
        this.a = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ(Activity activity, Bundle bundle, IAccountService.OnLoginAndLogoutResult onLoginAndLogoutResult) {
        this.b = onLoginAndLogoutResult;
        if (activity instanceof LifecycleOwner) {
            LifecycleOwner lifecycleOwner = (LifecycleOwner) activity;
            this.a = lifecycleOwner;
            lifecycleOwner.getLifecycle().addObserver(this);
        }
        Intent intent = new Intent(activity, (Class<?>) DYUpdatePasswordActivity.class);
        intent.putExtras(bundle);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
    }
}
