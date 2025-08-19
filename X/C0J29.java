package X;

import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.tt.miniapp.container.LaunchData;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0J29, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0J29 implements C0J2A {
    public final C0J2A LIZ;
    public final C0J2A LIZIZ;

    @Override // X.C0J2A
    public final Boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return this.LIZIZ.dispatchKeyEvent(keyEvent);
    }

    @Override // X.C0J2A
    public final ApplicationInfo getApplicationInfo() {
        return this.LIZIZ.getApplicationInfo();
    }

    @Override // X.C0J2A
    public final File getCacheDir() {
        return this.LIZIZ.getCacheDir();
    }

    @Override // X.C0J2A
    public final int getEngineCode() {
        return this.LIZIZ.getEngineCode();
    }

    @Override // X.C0J2A
    public final File getExternalCacheDir() {
        return this.LIZIZ.getExternalCacheDir();
    }

    @Override // X.C0J2A
    public final File getExternalFilesDir(String str) {
        return this.LIZIZ.getExternalFilesDir(str);
    }

    @Override // X.C0J2A
    public final File getFilesDir() {
        return this.LIZIZ.getFilesDir();
    }

    @Override // X.C0J2A
    public final String getPackageCodePath() {
        return this.LIZIZ.getPackageCodePath();
    }

    @Override // X.C0J2A
    public final String getRenderType() {
        return "cloud";
    }

    @Override // X.C0J2A
    public final String getSharedPreferencesName(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.LIZIZ.getSharedPreferencesName(name);
    }

    @Override // X.C0J2A
    public final Bitmap getSnapshot(boolean z) {
        return this.LIZIZ.getSnapshot(z);
    }

    @Override // X.C0J2A
    public final Resources.Theme getTheme(Resources.Theme theme) {
        return this.LIZIZ.getTheme(theme);
    }

    @Override // X.C0J2A
    public final boolean onActivityResult(int i, int i2, Intent intent) {
        return this.LIZIZ.onActivityResult(i, i2, intent);
    }

    @Override // X.C0J2A
    public final Boolean onGenericMotionEvent(MotionEvent motionEvent) {
        return this.LIZIZ.onGenericMotionEvent(motionEvent);
    }

    @Override // X.C0J2A
    public final boolean onKeyDownInner(int i, KeyEvent keyEvent) {
        return this.LIZIZ.onKeyDownInner(i, keyEvent);
    }

    @Override // X.C0J2A
    public final Boolean onKeyUp(int i, KeyEvent keyEvent) {
        return this.LIZIZ.onKeyUp(i, keyEvent);
    }

    @Override // X.C0J2A
    public final void onLowMemory() {
        this.LIZIZ.onLowMemory();
    }

    @Override // X.C0J2A
    public final void onNewActivity(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZIZ.onNewActivity(activity);
    }

    @Override // X.C0J2A
    public final void onNewIntent(Intent intent) {
        this.LIZIZ.onNewIntent(intent);
    }

    @Override // X.C0J2A
    public final void onRequestPermissionsResult(int i, String[] permissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        this.LIZIZ.onRequestPermissionsResult(i, permissions, grantResults);
    }

    @Override // X.C0J2A
    public final void onStart() {
        this.LIZIZ.onStart();
    }

    @Override // X.C0J2A
    public final void onStop() {
        this.LIZIZ.onStop();
    }

    @Override // X.C0J2A
    public final Boolean onTouchEvent(MotionEvent motionEvent) {
        return this.LIZIZ.onTouchEvent(motionEvent);
    }

    @Override // X.C0J2A
    public final void onTrimMemory(int i) {
        this.LIZIZ.onTrimMemory(i);
    }

    @Override // X.C0J2A
    public final void onWindowFocusChanged(boolean z) {
        this.LIZIZ.onWindowFocusChanged(z);
    }

    @Override // X.C0J2A
    public final void realFinishApp(int i, int i2) {
        this.LIZIZ.realFinishApp(i, i2);
    }

    @Override // X.C0J2A
    public final void setActivityResultHandler(InterfaceC484190Is2 handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.LIZIZ.setActivityResultHandler(handler);
    }

    @Override // X.C0J2A
    public final boolean setRequestedOrientation(int i) {
        return this.LIZIZ.setRequestedOrientation(i);
    }

    @Override // X.C0J2A
    public final boolean startActivity(Intent intent, BdpAppContext bdpAppContext) {
        return this.LIZIZ.startActivity(intent, bdpAppContext);
    }

    @Override // X.C0J2A
    public final void doPause() {
        this.LIZ.doPause();
        this.LIZIZ.doPause();
    }

    @Override // X.C0J2A
    public final void doResume() {
        this.LIZIZ.doResume();
        this.LIZ.doResume();
    }

    @Override // X.C0J2A
    public final void onDestroy() {
        this.LIZ.onDestroy();
        this.LIZIZ.onDestroy();
    }

    @Override // X.C0J2A
    public final void onPause() {
        this.LIZ.onPause();
        this.LIZIZ.onPause();
    }

    @Override // X.C0J2A
    public final void onResume() {
        this.LIZIZ.onResume();
        this.LIZ.onResume();
    }

    @Override // X.C0J2A
    public final void onCreate(SchemaInfo schemaInfo, LaunchData launchData) {
        Intrinsics.checkNotNullParameter(schemaInfo, "schemaInfo");
        Intrinsics.checkNotNullParameter(launchData, "launchData");
        BdpLogger.i("UnityCloudGamePlusAbili", "onCreate ");
        this.LIZ.onCreate(schemaInfo, launchData);
        this.LIZIZ.onCreate(schemaInfo, launchData);
    }

    public C0J29(BdpAppContext appContext, MiniAppFileDao fileDao, C472300IXh gameEngineInfo, C0J2A cloudGameAbility, C0J2A localGameAbility) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        Intrinsics.checkNotNullParameter(gameEngineInfo, "gameEngineInfo");
        Intrinsics.checkNotNullParameter(cloudGameAbility, "cloudGameAbility");
        Intrinsics.checkNotNullParameter(localGameAbility, "localGameAbility");
        this.LIZ = cloudGameAbility;
        this.LIZIZ = localGameAbility;
    }
}
