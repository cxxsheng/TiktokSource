package X;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.PersistableBundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import com.bytedance.scene.navigation.NavigationScene;
import com.ss.android.ugc.aweme.adaptation.singlecreation.delegate.RecordPageOnCreateCheckStatus;

/* renamed from: X.1DtE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public interface InterfaceC2274251DtE extends InterfaceC720580S8f, C0RZJ, C0GX3 {
    public static final C1223180hpJ h4 = C1223180hpJ.LIZ;

    void D3();

    NavigationScene LJJIJ();

    AbstractC2274071Dsw LJJJJI();

    boolean LJJJJZI();

    @Override // X.InterfaceC720580S8f
    void LJLLLL(boolean z);

    void LLIIJLIL();

    void LLLLL();

    void LLLLZLL();

    RecordPageOnCreateCheckStatus M1(Bundle bundle);

    void Y();

    void d0();

    boolean dispatchTouchEvent(MotionEvent motionEvent);

    void finish();

    InterfaceC2274241DtD getActivityDelegate();

    int getBgColor();

    InterfaceC694480R5v getLogicDelegate();

    @Override // X.InterfaceC720580S8f
    boolean isRecording();

    void j2();

    void n0();

    void onActivityResult(int i, int i2, Intent intent);

    void onBackPressed();

    void onConfigurationChanged(Configuration configuration);

    void onEnterAnimationComplete();

    boolean onKeyDown(int i, KeyEvent keyEvent);

    boolean onKeyLongPress(int i, KeyEvent keyEvent);

    boolean onKeyUp(int i, KeyEvent keyEvent);

    void onNewIntent(Intent intent);

    void onPostCreate(Bundle bundle);

    void onPostResume();

    void onPostStart();

    void onRequestPermissionsResult(int i, String[] strArr, int[] iArr);

    void onSaveInstanceState(Bundle bundle);

    void onSaveInstanceState(Bundle bundle, PersistableBundle persistableBundle);

    boolean onTouchEvent(MotionEvent motionEvent);

    void onTrimMemory(int i);

    void setStatusBarColor();
}
