package Y;

import X.C1483580obJ;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptorList;
import com.bytedance.android.live.room.IMicRoomService;
import com.bytedance.android.livesdk.chatroom.broadcast.interact.AnchorPortraitInteractionFragment;
import com.bytedance.android.livesdk.chatroom.replay.input.ReplayEmojiInputDialogFragment;
import com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.LiveToolbarMoreDialog;
import com.bytedance.android.livesdk.message.model.ChatMessage;

/* loaded from: classes34.dex */
public class ARunnableS145S0200000_3 implements Runnable {
    public final int $t;
    public Object l0;
    public Object l1;

    public static final void run$0(ARunnableS145S0200000_3 aRunnableS145S0200000_3) {
        ((AnchorPortraitInteractionFragment) aRunnableS145S0200000_3.l0).lambda$holdCommonWidgetStyle$20((IMicRoomService) aRunnableS145S0200000_3.l1);
    }

    public static final void run$1(ARunnableS145S0200000_3 aRunnableS145S0200000_3) {
        ((AnchorPortraitInteractionFragment) aRunnableS145S0200000_3.l0).lambda$loadAnchorBizPanel$14((LayerDescriptorList) aRunnableS145S0200000_3.l1);
    }

    public static final void run$2(ARunnableS145S0200000_3 aRunnableS145S0200000_3) {
        ((ReplayEmojiInputDialogFragment) aRunnableS145S0200000_3.l0).lambda$openKeyboard$4((ReplayEmojiInputDialogFragment.PanelStatus) aRunnableS145S0200000_3.l1);
    }

    public static final void run$3(ARunnableS145S0200000_3 aRunnableS145S0200000_3) {
        ((AbsInteractionFragment) aRunnableS145S0200000_3.l0).lambda$insertLiveScheduleMessage$94((ChatMessage) aRunnableS145S0200000_3.l1);
    }

    public static final void run$4(ARunnableS145S0200000_3 aRunnableS145S0200000_3) {
        ((AbsInteractionFragment) aRunnableS145S0200000_3.l0).lambda$onEvent$74((C1483580obJ) aRunnableS145S0200000_3.l1);
    }

    public static final void run$5(ARunnableS145S0200000_3 aRunnableS145S0200000_3) {
        ((AbsInteractionFragment) aRunnableS145S0200000_3.l0).lambda$onViewCreated$5((View) aRunnableS145S0200000_3.l1);
    }

    public static final void run$6(ARunnableS145S0200000_3 aRunnableS145S0200000_3) {
        LiveToolbarMoreDialog.lambda$loadToolbarButton$3((View) aRunnableS145S0200000_3.l0, (PorterDuffColorFilter) aRunnableS145S0200000_3.l1);
    }

    public static final void run$7(ARunnableS145S0200000_3 aRunnableS145S0200000_3) {
        ((ReplayEmojiInputDialogFragment) aRunnableS145S0200000_3.l0).lambda$tryInitEmojiPanel$1((ViewGroup) aRunnableS145S0200000_3.l1);
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
            case 5:
                run$5(this);
                break;
            case 6:
                run$6(this);
                break;
            case 7:
                run$7(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public ARunnableS145S0200000_3(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
