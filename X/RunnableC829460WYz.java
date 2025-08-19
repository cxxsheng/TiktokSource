package X;

import android.content.Intent;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil;
import com.ss.android.ugc.aweme.hamlet.impl.world.WorldActivity;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0WYz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class RunnableC829460WYz implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ WorldActivity a;

    public RunnableC829460WYz(WorldActivity worldActivity) {
        this.a = worldActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.isFinishing()) {
            LogUtil.LJI("WorldActivity", "clearAbovePage abort, activity is finishing");
        } else {
            LogUtil.LIZ("WorldActivity", "clearAbovePage");
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this.a, new Intent(this.a, (Class<?>) WorldActivity.class));
        }
    }
}
