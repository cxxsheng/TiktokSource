package Y;

import X.C1627540sLV;
import X.C274780Aj3;
import android.view.MotionEvent;
import android.view.View;
import android.widget.HorizontalScrollView;
import android.widget.ScrollView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.indicator.shortterm.PortraitShortTermIndicatorWidget;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes27.dex */
public class ATListenerS3S0200001_32 implements View.OnTouchListener {
    public final int $t;
    public float f2;
    public Object l0;
    public Object l1;

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        switch (this.$t) {
            case 0:
                return onTouch$0(this, view, motionEvent);
            case 1:
                return onTouch$1(this, view, motionEvent);
            default:
                return false;
        }
    }

    public static final boolean onTouch$0(ATListenerS3S0200001_32 aTListenerS3S0200001_32, View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        HorizontalScrollView horizontalScrollView = null;
        if (action != 0) {
            if (action == 1) {
                HorizontalScrollView horizontalScrollView2 = ((PortraitShortTermIndicatorWidget) aTListenerS3S0200001_32.l1).l;
                if (horizontalScrollView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("scrollView");
                    horizontalScrollView2 = null;
                }
                if (horizontalScrollView2.getScrollX() - ((Ref.IntRef) aTListenerS3S0200001_32.l0).element > aTListenerS3S0200001_32.f2) {
                    MiddlewareLiveLogger.inst().sendLog("icon_draw", null, IRoom.class, C274780Aj3.class);
                }
            }
            return false;
        }
        Ref.IntRef intRef = (Ref.IntRef) aTListenerS3S0200001_32.l0;
        HorizontalScrollView horizontalScrollView3 = ((PortraitShortTermIndicatorWidget) aTListenerS3S0200001_32.l1).l;
        if (horizontalScrollView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scrollView");
        } else {
            horizontalScrollView = horizontalScrollView3;
        }
        intRef.element = horizontalScrollView.getScrollX();
        return false;
    }

    public static final boolean onTouch$1(ATListenerS3S0200001_32 aTListenerS3S0200001_32, View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        ScrollView scrollView = null;
        if (action != 0) {
            if (action == 1) {
                ScrollView scrollView2 = ((C1627540sLV) aTListenerS3S0200001_32.l1).l;
                if (scrollView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("scrollView");
                    scrollView2 = null;
                }
                if (scrollView2.getScaleY() - ((Ref.IntRef) aTListenerS3S0200001_32.l0).element > aTListenerS3S0200001_32.f2) {
                    MiddlewareLiveLogger.inst().sendLog("icon_draw", null, IRoom.class, C274780Aj3.class);
                }
            }
            return false;
        }
        Ref.IntRef intRef = (Ref.IntRef) aTListenerS3S0200001_32.l0;
        ScrollView scrollView3 = ((C1627540sLV) aTListenerS3S0200001_32.l1).l;
        if (scrollView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scrollView");
        } else {
            scrollView = scrollView3;
        }
        intRef.element = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(scrollView);
        return false;
    }

    public ATListenerS3S0200001_32(Object obj, Object obj2, float f, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.f2 = f;
    }
}
