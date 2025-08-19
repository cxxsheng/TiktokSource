package X;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.bytedance.crash.AttachUserData;
import com.bytedance.crash.CrashType;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.librarian.Librarian;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.crash.DefaultAttachUserDataImpl;
import com.ss.android.ugc.aweme.hotfix.impl.frankie.FrankieHotfixService;
import com.ss.android.ugc.aweme.lego.task.crash.IAttachUserData;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.performance.ICrashCustomTagListener;
import com.ss.android.ugc.aweme.services.settings.IAVSettingsService;
import com.ss.android.ugc.aweme.utils.DeviceInfo;
import com.ss.android.ugc.playerkit.model.Config;
import java.io.File;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0izl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1268100izl implements AttachUserData {
    public static C1268100izl LJIIIIZZ;
    public final AtomicBoolean LIZLLL = new AtomicBoolean(false);
    public final AtomicBoolean LJ = new AtomicBoolean(false);
    public final AtomicBoolean LJFF = new AtomicBoolean(false);
    public final AtomicBoolean LJI = new AtomicBoolean(false);
    public final AtomicBoolean LJII = new AtomicBoolean(false);
    public final Context LIZ = AppContextManager.INSTANCE.getApplicationContext();
    public final C564580LyP LIZJ = new AttachUserData() { // from class: X.0LyP
        @Override // com.bytedance.crash.AttachUserData
        public final Map<? extends String, ? extends String> getUserData(CrashType crashType) {
            return null;
        }
    };
    public final Map<String, String> LIZIZ = Collections.synchronizedMap(new HashMap());

    public static C1268100izl LIZIZ() {
        if (LJIIIIZZ == null) {
            synchronized (C1268100izl.class) {
                if (LJIIIIZZ == null) {
                    LJIIIIZZ = new C1268100izl();
                }
            }
        }
        return LJIIIIZZ;
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0LyP] */
    public C1268100izl() {
        if (!C337801Cr.LIZ()) {
            LIZ();
        }
    }

    public final void LIZ() {
        IAttachUserData iAttachUserDataLIZ;
        IAVSettingsService iAVSettingsServiceAvsettingsConfig;
        String vESDKVersion;
        if (this.LIZLLL.compareAndSet(false, true)) {
            Map<String, String> map = this.LIZIZ;
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            map.put("git_sha", appContextManager.getGitSHA());
            this.LIZIZ.put("git_branch", appContextManager.getGitBranch());
            this.LIZIZ.put("abi", System.getProperty("os.arch"));
            if (appContextManager.getChannel().equals("local_test")) {
                this.LIZIZ.put("release_build", C467920IGl.LIZ());
            } else {
                this.LIZIZ.put("release_build", C466210I9w.LJI);
            }
            this.LIZIZ.put("real_machine", String.valueOf(C1259030il8.LIZ()));
            String strLIZ = C442250HFs.LIZIZ(this.LIZ).LIZ("JENKINS_BUILD_RESULT");
            if (!TextUtils.isEmpty(strLIZ)) {
                this.LIZIZ.put("jenkins_build_result", strLIZ);
            }
            Map<String, String> map2 = this.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(Build.MANUFACTURER);
            sb.append("&&");
            sb.append(Build.BRAND);
            sb.append("&&");
            sb.append(Build.MODEL);
            sb.append("&&");
            sb.append(Build.FINGERPRINT);
            map2.put("device_info", StringBuilderCache.release(sb));
            if (ToolUtils.isMainProcess(this.LIZ)) {
                LIZJ(this.LIZIZ);
            }
            this.LIZIZ.put("patch_status_info", FrankieHotfixService.LIZLLL().LIZIZ());
        }
        if (this.LJII.compareAndSet(false, true)) {
            getClass();
        }
        if (this.LJFF.compareAndSet(false, true)) {
            this.LIZIZ.put("player_type", String.valueOf(Config.getInstance().getPlayerType()));
            this.LIZIZ.put("preloader_type", String.valueOf(Config.getInstance().getPreloadType()));
            this.LIZIZ.put("ttplayer_version", String.valueOf(0));
        }
        if (this.LJ.compareAndSet(false, true)) {
            boolean zIsMainProcess = ToolUtils.isMainProcess(ApplicationHolder.getApplication());
            if (zIsMainProcess) {
                iAVSettingsServiceAvsettingsConfig = IExternalService.Companion.getOrDefault().configService().avsettingsConfig();
            } else {
                iAVSettingsServiceAvsettingsConfig = null;
            }
            Map<String, String> map3 = this.LIZIZ;
            String effectVersion = "";
            if (iAVSettingsServiceAvsettingsConfig == null) {
                vESDKVersion = "";
            } else {
                vESDKVersion = iAVSettingsServiceAvsettingsConfig.getVESDKVersion();
            }
            map3.put("veSdk", vESDKVersion);
            Map<String, String> map4 = this.LIZIZ;
            if (iAVSettingsServiceAvsettingsConfig != null) {
                effectVersion = iAVSettingsServiceAvsettingsConfig.getEffectVersion();
            }
            map4.put("effectSdk", effectVersion);
            if (zIsMainProcess) {
                IExternalService.Companion.getOrDefault().monitorService().provideCrashReportService().addCrashCustomTagListener(new ICrashCustomTagListener() { // from class: X.0izo
                    @Override // com.ss.android.ugc.aweme.services.performance.ICrashCustomTagListener
                    public final void setCustomTag(String str, String str2) {
                        this.LIZ.LIZIZ.put(str, str2);
                    }
                });
            }
        }
        if (this.LJI.compareAndSet(false, true) && ToolUtils.isMainProcess(this.LIZ)) {
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAttachUserData.class, false);
            if (serviceFromMap != null) {
                iAttachUserDataLIZ = (IAttachUserData) serviceFromMap;
            } else {
                iAttachUserDataLIZ = DefaultAttachUserDataImpl.LIZ();
            }
            iAttachUserDataLIZ.attachLiveUserData(this.LIZ, this.LIZIZ);
        }
    }

    public static Map LIZJ(Map map) {
        if (map == null) {
            return null;
        }
        if (!map.containsKey("curUserId") && AccountProxyService.userService().isLogin()) {
            map.put("curUserId", AccountProxyService.userService().getCurUserId());
            C0VVW fastLocalUser = AccountProxyService.userService().getFastLocalUser();
            if (fastLocalUser != null) {
                map.put("shortId", fastLocalUser.LIZJ());
                map.put("nickname", fastLocalUser.LIZ());
            }
        }
        return map;
    }

    @Override // com.bytedance.crash.AttachUserData
    public final Map<? extends String, ? extends String> getUserData(CrashType crashType) {
        C468530IIu c468530IIuLJIILLIIL;
        boolean z;
        LIZ();
        if ((crashType == CrashType.JAVA || crashType == CrashType.LAUNCH || crashType == CrashType.NATIVE) && (c468530IIuLJIILLIIL = DeviceInfo.LJIILLIIL()) != null) {
            this.LIZIZ.put("vmPeak", String.valueOf(c468530IIuLJIILLIIL.LIZ));
            this.LIZIZ.put("vmSize", String.valueOf(c468530IIuLJIILLIIL.LIZIZ));
            this.LIZIZ.put("fdCount", String.valueOf(c468530IIuLJIILLIIL.LIZLLL));
            this.LIZIZ.put("maxFdCount", String.valueOf(c468530IIuLJIILLIIL.LIZJ));
            this.LIZIZ.put("threadCount", String.valueOf(c468530IIuLJIILLIIL.LJ));
        }
        if (Build.VERSION.SDK_INT > 23) {
            Map<String, String> map = this.LIZIZ;
            String str = Build.TAGS;
            if (str != null && str.contains("test-keys")) {
                z = true;
                map.put("root", String.valueOf(z));
            } else {
                if (!new File("/system/app/Superuser.apk").exists()) {
                    if (!DeviceInfo.LIZ("/system/xbin/which su") && !DeviceInfo.LIZ("/system/bin/which su") && !DeviceInfo.LIZ("which su") && !DeviceInfo.LIZ("busybox which su")) {
                        z = false;
                    }
                    map.put("root", String.valueOf(z));
                }
                z = true;
                map.put("root", String.valueOf(z));
            }
        }
        this.LIZIZ.put("librarian", Arrays.toString(Librarian.LIZIZ()));
        this.LIZIZ.put("class_loader", C1268100izl.class.getClassLoader().toString());
        this.LIZIZ.put("build_timestamp", C468000IGt.LIZIZ(ApplicationHolder.getApplication()).LIZ("build_timestamp", "0"));
        return LIZJ(this.LIZIZ);
    }
}
