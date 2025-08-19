package X;

import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.tt.miniapp.container.LaunchData;
import java.io.File;

/* renamed from: X.0J1o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public interface InterfaceC489530J1o {
    Boolean dispatchKeyEvent(KeyEvent keyEvent);

    ApplicationInfo getApplicationInfo();

    File getCacheDir();

    int getEngineCode();

    File getExternalCacheDir();

    File getExternalFilesDir(String str);

    File getFilesDir();

    C0J50 getMiniAppContainerView();

    String getPackageCodePath();

    String getSharedPreferencesName(String str);

    Resources.Theme getTheme(Resources.Theme theme);

    boolean interceptIntentData(Intent intent, BdpAppContext bdpAppContext);

    boolean onActivityResult(int i, int i2, Intent intent);

    void onAttachedToWindow();

    void onBackPressed();

    void onConfigurationChanged(Configuration configuration);

    void onCreate(SchemaInfo schemaInfo, LaunchData launchData);

    void onDestroy();

    Boolean onGenericMotionEvent(MotionEvent motionEvent);

    boolean onKeyDown(int i, KeyEvent keyEvent);

    Boolean onKeyUp(int i, KeyEvent keyEvent);

    void onLowMemory();

    void onNewIntent(Intent intent);

    void onPause();

    void onPostCreate(Bundle bundle);

    void onRequestPermissionsResult(int i, String[] strArr, int[] iArr);

    void onResume();

    void onStart();

    void onStartActivityForResult(Intent intent, int i);

    void onStop();

    Boolean onTouchEvent(MotionEvent motionEvent);

    void onTrimMemory(int i);

    void onUserInteraction();

    void onWindowFocusChanged(boolean z);

    Boolean setRequestedOrientation(int i);
}
