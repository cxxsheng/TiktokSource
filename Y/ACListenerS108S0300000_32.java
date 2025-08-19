package Y;

import X.C1636950sag;
import X.C1645770sou;
import android.content.DialogInterface;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftConfirmService;
import com.bytedance.android.livesdk.rank.setting.participate.ParticipateSettingDialog;
import io.reactivex.ObservableEmitter;
import kotlin.jvm.functions.Function1;

/* loaded from: classes27.dex */
public class ACListenerS108S0300000_32 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
            case 2:
                onClick$2(this, dialogInterface, i);
                break;
        }
    }

    public static final void onClick$1(ACListenerS108S0300000_32 aCListenerS108S0300000_32, DialogInterface dialogInterface, int i) {
        ((Function1) aCListenerS108S0300000_32.l0).invoke(Boolean.TRUE);
        ((ParticipateSettingDialog) aCListenerS108S0300000_32.l1).getLogger().LIZIZ((C1636950sag) aCListenerS108S0300000_32.l2, false);
        dialogInterface.dismiss();
    }

    public static final void onClick$2(ACListenerS108S0300000_32 aCListenerS108S0300000_32, DialogInterface dialogInterface, int i) {
        ((Function1) aCListenerS108S0300000_32.l0).invoke(Boolean.FALSE);
        ((ParticipateSettingDialog) aCListenerS108S0300000_32.l1).getLogger().LIZIZ((C1636950sag) aCListenerS108S0300000_32.l2, true);
        dialogInterface.dismiss();
    }

    public static final void onClick$0(ACListenerS108S0300000_32 aCListenerS108S0300000_32, DialogInterface dialogInterface, int i) {
        ((C1645770sou) aCListenerS108S0300000_32.l0).LJJJJIZL(2, ((IGift) aCListenerS108S0300000_32.l1).getBizType(), ((IGift) aCListenerS108S0300000_32.l1).getId(), "cancel");
        dialogInterface.dismiss();
        ((ObservableEmitter) aCListenerS108S0300000_32.l2).onNext(GiftConfirmService.ConfirmResult.CANCEL);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ACListenerS108S0300000_32(Object obj, C1645770sou c1645770sou, IGift iGift, ObservableEmitter<GiftConfirmService.ConfirmResult> observableEmitter) {
        this.$t = observableEmitter;
        this.l0 = obj;
        this.l1 = c1645770sou;
        this.l2 = iGift;
    }
}
