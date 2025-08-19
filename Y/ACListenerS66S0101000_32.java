package Y;

import android.content.DialogInterface;
import com.bytedance.android.livesdk.gift.guide.GiftGuideDialog;
import com.bytedance.android.livesdk.gift.model.ILiteGiftProtocol;
import com.bytedance.android.livesdk.gift.platform.core.preview.view.UgcGiftSaleAdapter;

/* loaded from: classes27.dex */
public class ACListenerS66S0101000_32 implements DialogInterface.OnClickListener {
    public final int $t;
    public int i1;
    public Object l0;

    public static final void onClick$1(ACListenerS66S0101000_32 aCListenerS66S0101000_32, DialogInterface dialogInterface, int i) {
        GiftGuideDialog.lambda$onSendGiftViewClick$4((ILiteGiftProtocol) aCListenerS66S0101000_32.l0, aCListenerS66S0101000_32.i1, dialogInterface, i);
    }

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

    public ACListenerS66S0101000_32(Object obj, int i, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.i1 = i;
    }

    public static final void onClick$0(ACListenerS66S0101000_32 aCListenerS66S0101000_32, DialogInterface dialogInterface, int i) {
        ((UgcGiftSaleAdapter) aCListenerS66S0101000_32.l0).LLLLLILLIL(aCListenerS66S0101000_32.i1);
        dialogInterface.dismiss();
    }
}
