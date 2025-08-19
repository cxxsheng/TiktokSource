package Y;

import X.C1745606ln;
import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.live.room.api.ILiveShareService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.ss.android.common.util.ToolUtils;

/* loaded from: classes34.dex */
public class ACListenerS67S1100000_3 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l1;
    public String s0;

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

    public ACListenerS67S1100000_3(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }

    public static final void onClick$1(ACListenerS67S1100000_3 aCListenerS67S1100000_3, DialogInterface dialogInterface, int i) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf((Activity) aCListenerS67S1100000_3.l1, new Intent("android.intent.action.VIEW", Uri.parse(aCListenerS67S1100000_3.s0)));
    }

    public static final void onClick$0(ACListenerS67S1100000_3 aCListenerS67S1100000_3, DialogInterface dialogInterface, int i) {
        if (C1745606ln.LIZ.getValue().booleanValue()) {
            ((ILiveShareService) ServiceManager.LJIIJ(ILiveShareService.class)).openInstallApp(((CallContext) aCListenerS67S1100000_3.l1).getContext(), aCListenerS67S1100000_3.s0);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(((CallContext) aCListenerS67S1100000_3.l1).getContext(), ToolUtils.getLaunchIntentForPackage(((CallContext) aCListenerS67S1100000_3.l1).getContext(), aCListenerS67S1100000_3.s0));
        }
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
    }
}
