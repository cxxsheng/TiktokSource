package X;

import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.tt.miniapp.container.LaunchData;
import java.io.File;

/* renamed from: X.0J2A, reason: invalid class name */
/* loaded from: classes4.dex */
public interface C0J2A {
    Boolean dispatchKeyEvent(KeyEvent keyEvent);

    void doPause();

    void doResume();

    ApplicationInfo getApplicationInfo();

    File getCacheDir();

    int getEngineCode();

    File getExternalCacheDir();

    File getExternalFilesDir(String str);

    File getFilesDir();

    String getPackageCodePath();

    String getRenderType();

    String getSharedPreferencesName(String str);

    Bitmap getSnapshot(boolean z);

    Resources.Theme getTheme(Resources.Theme theme);

    boolean onActivityResult(int i, int i2, Intent intent);

    void onCreate(SchemaInfo schemaInfo, LaunchData launchData);

    void onDestroy();

    Boolean onGenericMotionEvent(MotionEvent motionEvent);

    boolean onKeyDownInner(int i, KeyEvent keyEvent);

    Boolean onKeyUp(int i, KeyEvent keyEvent);

    void onLowMemory();

    void onNewActivity(FragmentActivity fragmentActivity);

    void onNewIntent(Intent intent);

    void onPause();

    void onRequestPermissionsResult(int i, String[] strArr, int[] iArr);

    void onResume();

    void onStart();

    void onStop();

    Boolean onTouchEvent(MotionEvent motionEvent);

    void onTrimMemory(int i);

    void onWindowFocusChanged(boolean z);

    void realFinishApp(int i, int i2);

    void setActivityResultHandler(InterfaceC484190Is2 interfaceC484190Is2);

    boolean setRequestedOrientation(int i);

    boolean startActivity(Intent intent, BdpAppContext bdpAppContext);
}
