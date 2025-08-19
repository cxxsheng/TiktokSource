package Y;

import X.InterfaceC20696715s2;
import android.app.Activity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.miniapp_api.listener.OnMicroShareEventListener;
import com.ss.android.ugc.aweme.miniapp_api.model.GlobalMicroAppParams;
import com.ss.android.ugc.aweme.miniapp_impl.dependImpl.RouterImpl;
import com.ss.android.ugc.aweme.miniapp_impl.dependImpl.share.MiniAppQrShareDialog;
import java.util.concurrent.Callable;

/* loaded from: classes38.dex */
public class ACallableS33S0400000_42 implements Callable {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS33S0400000_42 aCallableS33S0400000_42) {
        RouterImpl routerImpl = (RouterImpl) aCallableS33S0400000_42.l0;
        Activity activity = (Activity) aCallableS33S0400000_42.l1;
        GlobalMicroAppParams.MicroShareInfo microShareInfo = (GlobalMicroAppParams.MicroShareInfo) aCallableS33S0400000_42.l2;
        OnMicroShareEventListener onMicroShareEventListener = (OnMicroShareEventListener) aCallableS33S0400000_42.l3;
        routerImpl.getClass();
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new MiniAppQrShareDialog(activity, RouterImpl.LIZ(microShareInfo), onMicroShareEventListener, (InterfaceC20696715s2) null));
        return null;
    }

    public static final Object call$1(ACallableS33S0400000_42 aCallableS33S0400000_42) {
        com.ss.android.ugc.aweme.minigame_impl.merge.dependImpl.RouterImpl routerImpl = (com.ss.android.ugc.aweme.minigame_impl.merge.dependImpl.RouterImpl) aCallableS33S0400000_42.l0;
        Activity activity = (Activity) aCallableS33S0400000_42.l1;
        GlobalMicroAppParams.MicroShareInfo microShareInfo = (GlobalMicroAppParams.MicroShareInfo) aCallableS33S0400000_42.l2;
        OnMicroShareEventListener onMicroShareEventListener = (OnMicroShareEventListener) aCallableS33S0400000_42.l3;
        routerImpl.getClass();
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new MiniAppQrShareDialog(activity, com.ss.android.ugc.aweme.minigame_impl.merge.dependImpl.RouterImpl.LIZ(microShareInfo, activity), onMicroShareEventListener, (InterfaceC20696715s2) null));
        return null;
    }

    public ACallableS33S0400000_42(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
        this.l3 = obj4;
    }
}
