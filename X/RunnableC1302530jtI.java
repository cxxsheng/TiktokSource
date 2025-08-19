package X;

import O.O;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.net.URLEncoder;

/* renamed from: X.0jtI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public class RunnableC1302530jtI implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Context a;
    public final /* synthetic */ String b;
    public final /* synthetic */ C1572750qv8 c;

    @Override // java.lang.Runnable
    public final void run() {
        final boolean zLIZIZ = C1279010jHM.LIZIZ(this.a);
        Worker.postMain(new Runnable() { // from class: X.0jtH
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (zLIZIZ) {
                    Intent intent = new Intent("android.intent.action.VIEW");
                    intent.setData(Uri.parse(O.C("alipays://platformapi/startapp?appId=20000067&url=", URLEncoder.encode(this.b.b))));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this.b.a, intent);
                    EventBusWrapper.register(this.b.c);
                    AppMonitor.INSTANCE.getCurrentActivity();
                    return;
                }
                RunnableC1302530jtI runnableC1302530jtI = this.b;
                Context context = runnableC1302530jtI.a;
                DmtToast.makeNeutralToast(context, context.getString(runnableC1302530jtI.c.LIZIZ())).show();
            }
        });
    }

    public RunnableC1302530jtI(C1572750qv8 c1572750qv8, Context context, String str) {
        this.c = c1572750qv8;
        this.a = context;
        this.b = str;
    }
}
