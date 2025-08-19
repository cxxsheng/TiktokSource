package Y;

import X.C063M;
import X.C1450730nkK;
import X.C304780BqL;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.dialog.LiveTrialCountViewDialog;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import io.reactivex.functions.Consumer;

/* loaded from: classes34.dex */
public class AConsumerS70S0101000_3 implements Consumer {
    public final int $t;
    public int i1;
    public Object l0;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                accept$1(this, obj);
                break;
            case 2:
                accept$2(this, obj);
                break;
        }
    }

    public static final void accept$0(AConsumerS70S0101000_3 aConsumerS70S0101000_3, Object obj) {
        C1450730nkK c1450730nkK = (C1450730nkK) aConsumerS70S0101000_3.l0;
        int i = aConsumerS70S0101000_3.i1;
        c1450730nkK.N.visibilityRange = i;
        RoomContext.vo1().Bo1().setValue(Integer.valueOf(i));
        LiveTrialCountViewDialog liveTrialCountViewDialog = new LiveTrialCountViewDialog(c1450730nkK.getContext());
        liveTrialCountViewDialog.setCanceledOnTouchOutside(false);
        liveTrialCountViewDialog.setCancelable(false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(liveTrialCountViewDialog);
    }

    public static final void accept$1(AConsumerS70S0101000_3 aConsumerS70S0101000_3, Object obj) {
        C304780BqL c304780BqL = (C304780BqL) aConsumerS70S0101000_3.l0;
        int i = aConsumerS70S0101000_3.i1;
        c304780BqL.f1424t.visibilityRange = i;
        RoomContext.vo1().Bo1().setValue(Integer.valueOf(i));
        LiveTrialCountViewDialog liveTrialCountViewDialog = new LiveTrialCountViewDialog(c304780BqL.getContext());
        liveTrialCountViewDialog.setCanceledOnTouchOutside(false);
        liveTrialCountViewDialog.setCancelable(false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(liveTrialCountViewDialog);
    }

    public static final void accept$2(AConsumerS70S0101000_3 aConsumerS70S0101000_3, Object obj) {
        C063M c063m = (C063M) aConsumerS70S0101000_3.l0;
        int i = aConsumerS70S0101000_3.i1;
        if (i == 0) {
            c063m.f.setVisibility(0);
            c063m.b.setVisibility(4);
        } else {
            c063m.f.setVisibility(4);
            c063m.b.setVisibility(0);
            c063m.b.setImageLevel(i);
        }
    }

    public AConsumerS70S0101000_3(Object obj, int i, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.i1 = i;
    }
}
