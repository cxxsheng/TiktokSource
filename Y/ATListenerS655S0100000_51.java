package Y;

import X.C1HSJ;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.locallife.live.goodsshelves.view.ButtonBuy;
import com.ss.android.videoshop.context.VideoContext;
import com.ss.android.videoshop.event.CommonLayerEvent;
import com.ss.android.videoshop.mediaview.LayerHostMediaLayout;

/* loaded from: classes48.dex */
public class ATListenerS655S0100000_51 implements View.OnTouchListener {
    public final int $t;
    public Object l0;

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        switch (this.$t) {
            case 0:
                return onTouch$0(this, view, motionEvent);
            case 1:
                return onTouch$1(this, view, motionEvent);
            case 2:
                return onTouch$2(this, view, motionEvent);
            default:
                return false;
        }
    }

    public ATListenerS655S0100000_51(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final boolean onTouch$0(ATListenerS655S0100000_51 aTListenerS655S0100000_51, View view, MotionEvent motionEvent) {
        ((ButtonBuy) aTListenerS655S0100000_51.l0).setTextColor(-1);
        return false;
    }

    public static final boolean onTouch$1(ATListenerS655S0100000_51 aTListenerS655S0100000_51, View view, MotionEvent motionEvent) {
        ((com.ss.android.ugc.aweme.live.goodsshelves.view.ButtonBuy) aTListenerS655S0100000_51.l0).setTextColor(-1);
        return false;
    }

    public static final boolean onTouch$2(ATListenerS655S0100000_51 aTListenerS655S0100000_51, View view, MotionEvent motionEvent) {
        C1HSJ c1hsj = ((LayerHostMediaLayout) aTListenerS655S0100000_51.l0).videoController;
        if (c1hsj != null && c1hsj.isVideoPlayCompleted()) {
            VideoContext videoContext = ((LayerHostMediaLayout) aTListenerS655S0100000_51.l0).i;
            if (videoContext == null || !videoContext.isFullScreen()) {
                return false;
            }
            return true;
        }
        if (!((LayerHostMediaLayout) aTListenerS655S0100000_51.l0).a.notifyEvent(new CommonLayerEvent() { // from class: X.1HTE
        })) {
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action == 1) {
                    ((LayerHostMediaLayout) aTListenerS655S0100000_51.l0).a.notifyEvent(new CommonLayerEvent(304));
                }
            } else {
                ((LayerHostMediaLayout) aTListenerS655S0100000_51.l0).getClass();
                VideoContext videoContext2 = ((LayerHostMediaLayout) aTListenerS655S0100000_51.l0).i;
                if (videoContext2 == null || !videoContext2.isFullScreen()) {
                    ((LayerHostMediaLayout) aTListenerS655S0100000_51.l0).a.notifyEvent(new CommonLayerEvent(304));
                }
            }
        }
        VideoContext videoContext3 = ((LayerHostMediaLayout) aTListenerS655S0100000_51.l0).i;
        if (videoContext3 == null || !videoContext3.isFullScreen()) {
            return false;
        }
        return true;
    }
}
