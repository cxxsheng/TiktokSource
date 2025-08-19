package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Process;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.ss.android.ugc.aweme.main.IMainActivity;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Vj9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C809920Vj9 {
    public static final void LIZ(Context curContext) {
        Activity activity;
        Intrinsics.checkNotNullParameter(curContext, "curContext");
        Activity[] activityArrLIZ = AhaUtil.Companion.activity().LIZ();
        Class<?> cls = null;
        if (activityArrLIZ != null) {
            for (Activity activity2 : activityArrLIZ) {
                if (activity2 != null && (activity2 instanceof IMainActivity)) {
                    cls = activity2.getClass();
                    if (activity2 instanceof AppCompatActivity) {
                        ((C783820Ui9) ViewModelProviders.of((FragmentActivity) activity2).get(C783820Ui9.class)).a.postValue(Boolean.TRUE);
                    }
                }
            }
            if (cls != null) {
                if ((curContext instanceof Activity) && (activity = (Activity) curContext) != null) {
                    Intent intent = new Intent(activity, cls);
                    intent.addFlags(268468224);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
                    activity.finish();
                } else {
                    return;
                }
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProcessLancet_killProcess(Process.myPid());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProcessLancet_exit(10);
        throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
    }
}
