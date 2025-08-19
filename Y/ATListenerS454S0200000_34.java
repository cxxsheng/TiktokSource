package Y;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ChatListUI;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.widget.CustomRecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public class ATListenerS454S0200000_34 implements View.OnTouchListener {
    public final int $t;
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

    /* JADX WARN: Multi-variable type inference failed */
    public ATListenerS454S0200000_34(Object obj, AbsEmoticonPage<T> absEmoticonPage, GestureDetector gestureDetector) {
        this.$t = gestureDetector;
        this.l0 = obj;
        this.l1 = absEmoticonPage;
    }

    public static final boolean onTouch$1(ATListenerS454S0200000_34 aTListenerS454S0200000_34, View view, MotionEvent motionEvent) {
        if (Intrinsics.areEqual(view, (CustomRecyclerView) aTListenerS454S0200000_34.l0) && ((ChatListUI) aTListenerS454S0200000_34.l1).getMRecyclerViewGestureDetector().onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    public static final boolean onTouch$0(ATListenerS454S0200000_34 aTListenerS454S0200000_34, View view, MotionEvent motionEvent) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("motionEvent = ");
        sb.append(motionEvent);
        IMLog.LIZIZ("UP-EMOJI-PANEL", StringBuilderCache.release(sb));
        int action = motionEvent.getAction();
        if (action != 1 && action != 3) {
            return ((GestureDetector) aTListenerS454S0200000_34.l1).onTouchEvent(motionEvent);
        }
        ((AbsEmoticonPage) aTListenerS454S0200000_34.l0).LJJIIZ(false);
        if (((GestureDetector) aTListenerS454S0200000_34.l1).onTouchEvent(motionEvent)) {
            return true;
        }
        AbsEmoticonPage absEmoticonPage = (AbsEmoticonPage) aTListenerS454S0200000_34.l0;
        Intrinsics.checkNotNull(motionEvent);
        absEmoticonPage.LJIIIIZZ(motionEvent, false);
        return true;
    }
}
