package X;

import android.view.MotionEvent;
import android.view.View;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.bytedance.timon.scenecontext.api.SceneInfoType;

/* renamed from: X.0WJi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class ViewOnTouchListenerC825390WJi implements View.OnTouchListener {
    public final View.OnTouchListener a;

    public ViewOnTouchListenerC825390WJi(View.OnTouchListener onTouchListener) {
        this.a = onTouchListener;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        if (this.a == null) {
            return false;
        }
        if (view != null && C1254720ieB.LIZIZ) {
            if (motionEvent != null && (motionEvent.getAction() == 0 || motionEvent.getAction() == 1)) {
                boolean zPush = SceneContextTracker.push(view, "onTouch", SceneInfoType.view.name());
                boolean zOnTouch = this.a.onTouch(view, motionEvent);
                SceneContextTracker.pop(zPush);
                return zOnTouch;
            }
            return this.a.onTouch(view, motionEvent);
        }
        return this.a.onTouch(view, motionEvent);
    }
}
