package X;

import android.content.res.Configuration;
import android.os.Bundle;
import android.view.MotionEvent;

/* renamed from: X.0Lcx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public interface InterfaceC551280Lcx extends InterfaceC551500LdJ {
    void dispatchTouchEvent(MotionEvent motionEvent);

    void finish();

    boolean onBackPressed();

    void onConfigurationChanged(Configuration configuration);

    void onSaveInstanceState(Bundle bundle);

    void onWindowFocusChanged(boolean z);
}
