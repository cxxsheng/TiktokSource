package Y;

import X.C1435620nLx;
import X.InterfaceC1432320nGd;
import android.content.DialogInterface;
import com.bytedance.android.live.broadcast.preview.container.PreviewVisibilityContainerDialog;
import com.bytedance.android.live.broadcast.preview.container.PreviewVisibilityContainerItemView;
import com.bytedance.android.live.effect.beauty.LiveBeautyTemplateDetailFragment;
import com.bytedance.android.live.effect.utils.LiveBeautyLogger;

/* loaded from: classes25.dex */
public class ACListenerS55S0201000_30 implements DialogInterface.OnClickListener {
    public final int $t;
    public int i2;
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

    public static final void onClick$0(ACListenerS55S0201000_30 aCListenerS55S0201000_30, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        ((PreviewVisibilityContainerDialog) aCListenerS55S0201000_30.l0).itemClickEvent(aCListenerS55S0201000_30.i2, (PreviewVisibilityContainerItemView) aCListenerS55S0201000_30.l1);
    }

    public static final void onClick$1(ACListenerS55S0201000_30 aCListenerS55S0201000_30, DialogInterface dialogInterface, int i) {
        InterfaceC1432320nGd.LJII.LIZJ(((LiveBeautyTemplateDetailFragment) aCListenerS55S0201000_30.l0).g, Boolean.TRUE);
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
        String str = ((LiveBeautyTemplateDetailFragment) aCListenerS55S0201000_30.l0).h;
        C1435620nLx c1435620nLx = (C1435620nLx) aCListenerS55S0201000_30.l1;
        LiveBeautyLogger.LIZ(str, c1435620nLx.LIZIZ, c1435620nLx.LIZLLL, "apply");
        ((LiveBeautyTemplateDetailFragment) aCListenerS55S0201000_30.l0).wV(aCListenerS55S0201000_30.i2);
    }

    public ACListenerS55S0201000_30(Object obj, int i, Object obj2, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.i2 = i;
        this.l1 = obj2;
    }
}
