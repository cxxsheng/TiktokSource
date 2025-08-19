package Y;

import X.C07HT;
import X.ViewOnClickListenerC1960807fP;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.livesdk.chatroom.broadcast.interact.AnchorPortraitInteractionFragment;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.V3Utils$TYPE;
import com.bytedance.android.uicomponent.DebouncingOnClickListener;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes34.dex */
public class ARunnableS145S0000000_3 implements Runnable {
    public final int $t;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                AnchorPortraitInteractionFragment.lambda$holdCommonWidgetStyle$19();
                break;
            case 2:
                C07HT.b = true;
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
            case 5:
                DebouncingOnClickListener.b = true;
                break;
            case 6:
                ToastUtil.centerToast(R.string.__res_0x7f11ab50);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public ARunnableS145S0000000_3(int i) {
        this.$t = i;
    }

    public static final void run$3(ARunnableS145S0000000_3 aRunnableS145S0000000_3) {
        ViewOnClickListenerC1960807fP.th(V3Utils$TYPE.SHOW, null);
    }

    public static final void run$4(ARunnableS145S0000000_3 aRunnableS145S0000000_3) {
        ViewOnClickListenerC1960807fP.th(V3Utils$TYPE.CLICK, "confirm");
    }

    public static final void run$0(ARunnableS145S0000000_3 aRunnableS145S0000000_3) {
        RxBus.LIZJ().LIZ(new Object() { // from class: X.07BU
        });
    }
}
