package X;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckydog.api.callback.IDialogCallback;
import com.bytedance.ug.sdk.luckydog.api.window.LuckyDialogConstants;
import com.bytedance.ug.sdk.tools.lifecycle.LifecycleSDK;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONException;

/* renamed from: X.1536, reason: invalid class name */
/* loaded from: classes37.dex */
public class AnonymousClass1536 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C204988152x a;
    public final /* synthetic */ IDialogCallback b;

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        String className;
        Activity activityLIZJ = AnonymousClass1534.LIZJ();
        if (LifecycleSDK.isAppVisible() && activityLIZJ != null && !activityLIZJ.isFinishing()) {
            Intent intent = new Intent(activityLIZJ, this.a.LIZ);
            Bundle bundle = this.a.LIZJ;
            if (bundle != null) {
                intent.putExtras(bundle);
                if (activityLIZJ.getComponentName() != null) {
                    className = activityLIZJ.getComponentName().getClassName();
                } else {
                    className = "";
                }
                intent.putExtra("dialog_show_top_activity_name", className);
            }
            if (this.a.LIZLLL() != 1) {
                this.a.LJFF >>= 25;
                this.a.LJIIIZ(25);
                AnonymousClass1535.LIZIZ("", this.a.LIZIZ(), this.a.LJFF(), this.a.LIZ(), this.a.LIZJ(), true, this.a.LJFF, this.a.LJI());
                C204938150z.LJIIJ(this.a.LIZIZ(), LuckyDialogConstants.PopupStatus.DEQUEUE.getStatus());
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activityLIZJ, intent);
            AnonymousClass1518.LJFF(this.a.LIZIZ());
            C204989152y.LJII.postDelayed(new Runnable() { // from class: X.153H
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C204989152y.LIZIZ = false;
                    if (!AbstractActivityC205003153m.X3()) {
                        C204989152y.LJIIIIZZ(this.a.b);
                    }
                }
            }, 2000L);
            return;
        }
        C204989152y.LIZIZ = false;
        long jLIZIZ = this.a.LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reEnqueue: ");
        sb.append(this.a.LIZ.getName());
        C151E.LJFF(jLIZIZ, "", "background", StringBuilderCache.release(sb), false);
        C204989152y.LJI.offer(this.a);
        C204989152y.LJIIIIZZ(this.b);
        this.a.LJIIIIZZ("background");
    }

    public AnonymousClass1536(C204988152x c204988152x, IDialogCallback iDialogCallback) {
        this.a = c204988152x;
        this.b = iDialogCallback;
    }
}
