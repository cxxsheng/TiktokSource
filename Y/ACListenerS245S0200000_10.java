package Y;

import X.C439810H6i;
import android.app.Activity;
import android.content.DialogInterface;
import com.GlobalProxyLancet;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public class ACListenerS245S0200000_10 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
        }
    }

    public ACListenerS245S0200000_10(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }

    public static final void onClick$0(ACListenerS245S0200000_10 aCListenerS245S0200000_10, DialogInterface dialogInterface, int i) {
        Runnable runnable = (Runnable) aCListenerS245S0200000_10.l0;
        AtomicBoolean atomicBoolean = (AtomicBoolean) aCListenerS245S0200000_10.l1;
        if (runnable != null && i == -1) {
            atomicBoolean.set(true);
            runnable.run();
        }
        dialogInterface.dismiss();
    }

    public static final void onClick$1(ACListenerS245S0200000_10 aCListenerS245S0200000_10, DialogInterface dialogInterface, int i) {
        C439810H6i c439810H6i = C439810H6i.LIZ;
        Activity context = (Activity) aCListenerS245S0200000_10.l0;
        c439810H6i.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, C439810H6i.LIZ().LIZ(context));
        DialogInterface.OnClickListener onClickListener = (DialogInterface.OnClickListener) aCListenerS245S0200000_10.l1;
        if (onClickListener != null) {
            onClickListener.onClick(dialogInterface, i);
        }
    }
}
