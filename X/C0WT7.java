package X;

import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;

/* renamed from: X.0WT7, reason: invalid class name */
/* loaded from: classes14.dex */
public interface C0WT7 {
    void LJI(View view, String str, String str2);

    void LJII(KeyEvent keyEvent);

    void LJIIIIZZ(MotionEvent motionEvent);

    void LJIIIZ(View view, String str, String str2);

    void onKeyEvent(View view, KeyEvent keyEvent);

    void onTouchEvent(Window window, View view, MotionEvent motionEvent);
}
