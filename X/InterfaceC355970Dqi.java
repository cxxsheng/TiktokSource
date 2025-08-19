package X;

import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.ecom.arch.slice.render.util.keyboard.SlcKeyboardMonitor;

/* renamed from: X.0Dqi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public interface InterfaceC355970Dqi {
    void LIZ(SlcKeyboardMonitor.IKeyboardBehaviorListener iKeyboardBehaviorListener);

    void LIZIZ(boolean z);

    void LIZJ(C355510Dpy c355510Dpy);

    void dispatchTouchEvent(MotionEvent motionEvent);

    View findViewBySliceKey(View view, String str);
}
