package Y;

import X.C0C58;
import android.content.Context;
import android.widget.EditText;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.InputMethodUtil;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.interact.audience.dialog.InteractAudienceGuestAppliedDialogV2;
import com.bytedance.android.live.liveinteract.interact.audience.dialog.fragment.AudienceEditReasonFragment;
import com.bytedance.android.live.liveinteract.interact.audience.dialog.fragment.AudienceInputReasonFragment;
import com.bytedance.android.live.liveinteract.widget.widget.ChatRoomGuestAppliedDialog;
import com.bytedance.android.livesdk.chatroom.LivePlayFragment;
import com.ss.android.ugc.aweme.R;
import io.reactivex.functions.Consumer;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public class AConsumerS69S0101000_2 implements Consumer {
    public final int $t;
    public int i1;
    public Object l0;

    public static final void accept$2(AConsumerS69S0101000_2 aConsumerS69S0101000_2, Object obj) {
        ((LivePlayFragment) aConsumerS69S0101000_2.l0).lambda$tryShowLoading$72(aConsumerS69S0101000_2.i1, (Long) obj);
    }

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

    public static final void accept$0(AConsumerS69S0101000_2 aConsumerS69S0101000_2, Object obj) {
        ((AudienceEditReasonFragment) aConsumerS69S0101000_2.l0).dismiss();
        ToastUtil.centerToast(R.string.__res_0x7f119ca3);
        C0C58.LJIIL().LJJIIZI = "";
        if (aConsumerS69S0101000_2.i1 == 4) {
            Context context = ((AudienceEditReasonFragment) aConsumerS69S0101000_2.l0).getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new InteractAudienceGuestAppliedDialogV2(context, ((AudienceEditReasonFragment) aConsumerS69S0101000_2.l0).getDataCenter()));
        } else {
            Context context2 = ((AudienceEditReasonFragment) aConsumerS69S0101000_2.l0).getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new ChatRoomGuestAppliedDialog(context2, ((AudienceEditReasonFragment) aConsumerS69S0101000_2.l0).getDataCenter(), null));
        }
    }

    public static final void accept$1(AConsumerS69S0101000_2 aConsumerS69S0101000_2, Object obj) {
        InputMethodUtil.hideImm((EditText) ((AudienceInputReasonFragment) aConsumerS69S0101000_2.l0).findViewById(R.id.f_1_res_0x7f0a2c86));
        ToastUtil.centerToast(((AudienceInputReasonFragment) aConsumerS69S0101000_2.l0).getToast());
        ((AudienceInputReasonFragment) aConsumerS69S0101000_2.l0).dismiss();
        if (aConsumerS69S0101000_2.i1 == 4) {
            Context context = ((AudienceInputReasonFragment) aConsumerS69S0101000_2.l0).getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new InteractAudienceGuestAppliedDialogV2(context, ((AudienceInputReasonFragment) aConsumerS69S0101000_2.l0).getDataCenter()));
        } else {
            Context context2 = ((AudienceInputReasonFragment) aConsumerS69S0101000_2.l0).getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new ChatRoomGuestAppliedDialog(context2, ((AudienceInputReasonFragment) aConsumerS69S0101000_2.l0).getDataCenter(), null));
        }
    }

    public AConsumerS69S0101000_2(Object obj, int i, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.i1 = i;
    }
}
