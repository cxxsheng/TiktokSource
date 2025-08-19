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
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.defaults.monitor.BdpNpthService;
import com.bytedance.memoryx.StringBuilderCache;
import com.minigame.merge.launch.ui.MiniGameLaunchViewService;
import com.tt.miniapp.container.LaunchData;
import java.io.File;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Irv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC484120Irv implements C0J2A {
    public static final C484140Irx Companion = new Object() { // from class: X.0Irx
    };
    public static final String TAG;
    public final BdpAppContext appContext;
    public final MiniAppFileDao fileDao;
    public final C472300IXh gameEngineInfo;
    public LaunchData launchData;
    public MiniGameLaunchViewService miniGameLoadingService;
    public SchemaInfo schemaEntity;

    @Override // X.C0J2A
    public Boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return null;
    }

    @Override // X.C0J2A
    public ApplicationInfo getApplicationInfo() {
        return null;
    }

    @Override // X.C0J2A
    public File getCacheDir() {
        return null;
    }

    @Override // X.C0J2A
    public File getExternalCacheDir() {
        return null;
    }

    @Override // X.C0J2A
    public File getExternalFilesDir(String str) {
        return null;
    }

    @Override // X.C0J2A
    public File getFilesDir() {
        return null;
    }

    @Override // X.C0J2A
    public String getPackageCodePath() {
        return null;
    }

    @Override // X.C0J2A
    public Bitmap getSnapshot(boolean z) {
        return null;
    }

    @Override // X.C0J2A
    public Resources.Theme getTheme(Resources.Theme theme) {
        return null;
    }

    @Override // X.C0J2A
    public boolean onActivityResult(int i, int i2, Intent intent) {
        return false;
    }

    @Override // X.C0J2A
    public Boolean onGenericMotionEvent(MotionEvent motionEvent) {
        return null;
    }

    @Override // X.C0J2A
    public boolean onKeyDownInner(int i, KeyEvent keyEvent) {
        return false;
    }

    @Override // X.C0J2A
    public Boolean onKeyUp(int i, KeyEvent keyEvent) {
        return null;
    }

    @Override // X.C0J2A
    public void onLowMemory() {
    }

    @Override // X.C0J2A
    public void onNewIntent(Intent intent) {
    }

    @Override // X.C0J2A
    public Boolean onTouchEvent(MotionEvent motionEvent) {
        return null;
    }

    @Override // X.C0J2A
    public void onTrimMemory(int i) {
    }

    @Override // X.C0J2A
    public void realFinishApp(int i, int i2) {
    }

    @Override // X.C0J2A
    public boolean setRequestedOrientation(int i) {
        return false;
    }

    @Override // X.C0J2A
    public boolean startActivity(Intent intent, BdpAppContext bdpAppContext) {
        return false;
    }

    public BdpAppContext getAppContext() {
        return this.appContext;
    }

    public MiniAppFileDao getFileDao() {
        return this.fileDao;
    }

    public C472300IXh getGameEngineInfo() {
        return this.gameEngineInfo;
    }

    public final LaunchData getLaunchData() {
        return this.launchData;
    }

    public final SchemaInfo getSchemaEntity() {
        return this.schemaEntity;
    }

    @Override // X.C0J2A
    public int getEngineCode() {
        return getGameEngineInfo().LIZ;
    }

    @Override // X.C0J2A
    public void doPause() {
        BdpLogger.i(TAG, "doPause");
    }

    @Override // X.C0J2A
    public void doResume() {
        BdpLogger.i(TAG, "doResume");
    }

    public final MiniGameLaunchViewService getMiniGameLoadingService() {
        MiniGameLaunchViewService miniGameLaunchViewService = this.miniGameLoadingService;
        if (miniGameLaunchViewService != null) {
            return miniGameLaunchViewService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("miniGameLoadingService");
        return null;
    }

    @Override // X.C0J2A
    public void onDestroy() {
        BdpLogger.i(TAG, "onDestroy");
    }

    @Override // X.C0J2A
    public void onPause() {
        BdpLogger.i(TAG, "onPause");
    }

    @Override // X.C0J2A
    public void onResume() {
        BdpLogger.i(TAG, "onResume");
    }

    @Override // X.C0J2A
    public void onStart() {
        BdpLogger.i(TAG, "onStart");
    }

    @Override // X.C0J2A
    public void onStop() {
        BdpLogger.i(TAG, "onStop");
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0Irx] */
    static {
        String simpleName = AbstractC484120Irv.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "AbsUnityGameAbility::class.java.simpleName");
        TAG = simpleName;
    }

    public final void setLaunchData(LaunchData launchData) {
        this.launchData = launchData;
    }

    public final void setSchemaEntity(SchemaInfo schemaInfo) {
        this.schemaEntity = schemaInfo;
    }

    @Override // X.C0J2A
    public String getSharedPreferencesName(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return null;
    }

    @Override // X.C0J2A
    public void onNewActivity(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // X.C0J2A
    public void setActivityResultHandler(InterfaceC484190Is2 handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
    }

    public final void setMiniGameLoadingService(MiniGameLaunchViewService miniGameLaunchViewService) {
        Intrinsics.checkNotNullParameter(miniGameLaunchViewService, "<set-?>");
        this.miniGameLoadingService = miniGameLaunchViewService;
    }

    @Override // X.C0J2A
    public void onWindowFocusChanged(boolean z) {
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onWindowFocusChanged: ");
        sb.append(z);
        BdpLogger.i(str, StringBuilderCache.release(sb));
    }

    public final void setNpthTags(String gameType) {
        Intrinsics.checkNotNullParameter(gameType, "gameType");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("sc_game_type", gameType);
        ((BdpNpthService) BdpManager.getInst().getService(BdpNpthService.class)).addTags(linkedHashMap);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002d A[PHI: r2
      0x002d: PHI (r2v1 java.lang.String) = (r2v0 java.lang.String), (r2v3 java.lang.String) binds: [B:11:0x0025, B:13:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setNpthParams(java.lang.Integer r5) {
        /*
            r4 = this;
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r3.<init>()
            com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.modules.VersionsModule r0 = X.C0JFO.LJI
            java.lang.String r2 = ""
            if (r0 == 0) goto L71
            java.lang.String r1 = r0.getGameVersion()
        Lf:
            java.lang.String r0 = "GameProjectVersion"
            r3.put(r0, r1)
            com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.modules.VersionsModule r0 = X.C0JFO.LJI
            if (r0 == 0) goto L6f
            java.lang.String r1 = r0.getUnitySDKVersion()
            if (r1 == 0) goto L23
        L1e:
            java.lang.String r0 = "StarkUnitySDKVersion"
            r3.put(r0, r1)
        L23:
            com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.modules.VersionsModule r0 = X.C0JFO.LJI
            if (r0 == 0) goto L2d
            java.lang.String r2 = r0.getUnityVersion()
            if (r2 == 0) goto L32
        L2d:
            java.lang.String r0 = "UnityEngineVersion"
            r3.put(r0, r2)
        L32:
            com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo r2 = com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil.getHostInfo()
            if (r2 == 0) goto L55
            java.lang.String r1 = "channel"
            java.lang.String r0 = r2.getChannel()
            r3.put(r1, r0)
            java.lang.String r1 = "version_code"
            java.lang.String r0 = r2.getVersionCode()
            r3.put(r1, r0)
            java.lang.String r1 = "update_version_code"
            java.lang.String r0 = r2.getUpdateVersionCode()
            r3.put(r1, r0)
        L55:
            if (r5 == 0) goto L5f
            r5.intValue()
            java.lang.String r0 = "aid"
            r3.put(r0, r5)
        L5f:
            com.bytedance.bdp.bdpbase.manager.BdpManager r1 = com.bytedance.bdp.bdpbase.manager.BdpManager.getInst()
            java.lang.Class<com.bytedance.bdp.serviceapi.defaults.monitor.BdpNpthService> r0 = com.bytedance.bdp.serviceapi.defaults.monitor.BdpNpthService.class
            com.bytedance.bdp.bdpbase.service.IBdpService r0 = r1.getService(r0)
            com.bytedance.bdp.serviceapi.defaults.monitor.BdpNpthService r0 = (com.bytedance.bdp.serviceapi.defaults.monitor.BdpNpthService) r0
            r0.updateParams(r3)
            return
        L6f:
            r1 = r2
            goto L1e
        L71:
            r1 = r2
            goto Lf
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC484120Irv.setNpthParams(java.lang.Integer):void");
    }

    @Override // X.C0J2A
    public void onCreate(SchemaInfo schemaInfo, LaunchData launchData) {
        Intrinsics.checkNotNullParameter(schemaInfo, "schemaInfo");
        Intrinsics.checkNotNullParameter(launchData, "launchData");
        BdpLogger.i(TAG, "startLoadGameAsset");
        setMiniGameLoadingService((MiniGameLaunchViewService) getAppContext().getService(MiniGameLaunchViewService.class));
        this.launchData = launchData;
        this.schemaEntity = schemaInfo;
    }

    @Override // X.C0J2A
    public void onRequestPermissionsResult(int i, String[] permissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
    }

    public AbstractC484120Irv(BdpAppContext appContext, MiniAppFileDao fileDao, C472300IXh gameEngineInfo) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        Intrinsics.checkNotNullParameter(gameEngineInfo, "gameEngineInfo");
        this.appContext = appContext;
        this.fileDao = fileDao;
        this.gameEngineInfo = gameEngineInfo;
    }
}
