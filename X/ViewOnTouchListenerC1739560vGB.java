package X;

import android.view.MotionEvent;
import android.view.View;
import com.ss.android.ugc.aweme.emoji.utils.TouchAnimationUtils;

/* renamed from: X.0vGB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public class ViewOnTouchListenerC1739560vGB implements View.OnTouchListener {
    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1 && action != 3) {
                return false;
            }
            TouchAnimationUtils.LIZ(0.5f, view, false);
            return false;
        }
        TouchAnimationUtils.LIZ(0.5f, view, true);
        return false;
    }
}
