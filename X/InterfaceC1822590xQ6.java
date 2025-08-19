package X;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import com.bytedance.android.xr.fusion.feedshare.IXrFeedShareEventCallback;

/* renamed from: X.0xQ6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public interface InterfaceC1822590xQ6 {
    void LJIIJ();

    void LJIILIIL();

    boolean LJIILJJIL();

    boolean LJIILL();

    void LJIILLIIL(Intent intent, Bundle bundle);

    void LJIJJLI(String str);

    IXrFeedShareEventCallback LJJ();

    void LJJIII();

    void dispatchTouchEvent(MotionEvent motionEvent);

    void finish();

    void onActivityResult(int i, int i2, Intent intent);

    void onBackPressed();

    void onConfigurationChanged(Configuration configuration);

    void onDestroy();

    void onKeyDown(int i, KeyEvent keyEvent);

    void onNewIntent(Intent intent);

    void onPause();

    void onResume();

    void onStop();

    void onWindowFocusChanged(boolean z);
}
