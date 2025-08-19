package Y;

import android.view.View;
import com.bytedance.android.livesdk.chatroom.replay.toolbar.dailog.ReplayToolbarPortraitMoreDialog;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import kotlin.jvm.functions.Function2;

/* loaded from: classes34.dex */
public class AObjectS732S0100000_3 implements Function2 {
    public final int $t;
    public Object l0;

    public static final Object invoke$0(AObjectS732S0100000_3 aObjectS732S0100000_3, Object obj, Object obj2) {
        return ((ReplayToolbarPortraitMoreDialog) aObjectS732S0100000_3.l0).lambda$initInteractRecyclerView$3((View) obj, (ExtendedToolbarButton) obj2);
    }

    public static final Object invoke$1(AObjectS732S0100000_3 aObjectS732S0100000_3, Object obj, Object obj2) {
        return ((ReplayToolbarPortraitMoreDialog) aObjectS732S0100000_3.l0).lambda$initInteractRecyclerView$4((ExtendedToolbarButton) obj, (View) obj2);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            default:
                return null;
        }
    }

    public AObjectS732S0100000_3(ReplayToolbarPortraitMoreDialog replayToolbarPortraitMoreDialog, int i) {
        this.$t = i;
        this.l0 = replayToolbarPortraitMoreDialog;
    }
}
