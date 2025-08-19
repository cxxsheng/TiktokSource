package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.download.component_api.DownloadScene;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicKVUtils;
import com.ss.android.ugc.aweme.dsp.download.LunaDownloadDelegate;
import com.ss.android.ugc.aweme.dsp.download.LunaDownloadUtils;
import com.ss.android.ugc.aweme.dsp.download.interceptor.LowSpeedDownloadInterceptor;
import com.ss.android.ugc.aweme.dsp.luna.BaseTaskBuilder;
import com.ss.android.ugc.aweme.dsp.luna.LunaApkInfo;
import com.ss.android.ugc.aweme.dsp.luna.LunaAppTaskBuilder;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;

/* renamed from: X.12P2, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12P2 {
    public static final String LIZ;
    public static int LIZIZ;

    public static DownloadInfo LIZLLL() {
        LunaDownloadUtils lunaDownloadUtils = LunaDownloadUtils.LIZ;
        LunaDownloadDelegate lunaDownloadDelegate = LunaDownloadUtils.LJI;
        if (lunaDownloadDelegate != null) {
            return lunaDownloadDelegate.LIZIZ();
        }
        return null;
    }

    public static void LJI() {
        BaseTaskBuilder baseTaskBuilder;
        LunaDownloadUtils lunaDownloadUtils = LunaDownloadUtils.LIZ;
        LunaDownloadDelegate lunaDownloadDelegate = LunaDownloadUtils.LJI;
        if (lunaDownloadDelegate != null && (baseTaskBuilder = lunaDownloadDelegate.LIZJ) != null) {
            lunaDownloadDelegate.LIZJ().resume(baseTaskBuilder.LIZ());
        }
    }

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(AppContextManager.INSTANCE.getApplicationContext()).getAbsolutePath());
        sb.append("/luna_cache");
        LIZ = StringBuilderCache.release(sb);
    }

    public static boolean LJFF(boolean z) {
        BaseTaskBuilder baseTaskBuilder;
        LowSpeedDownloadInterceptor lowSpeedDownloadInterceptor;
        LunaDownloadUtils lunaDownloadUtils = LunaDownloadUtils.LIZ;
        LunaDownloadDelegate lunaDownloadDelegate = LunaDownloadUtils.LJI;
        if (lunaDownloadDelegate == null) {
            return false;
        }
        if (z && (baseTaskBuilder = lunaDownloadDelegate.LIZJ) != null && (lowSpeedDownloadInterceptor = (LowSpeedDownloadInterceptor) baseTaskBuilder.LJIIIIZZ.getValue()) != null) {
            lowSpeedDownloadInterceptor.LIZLLL = false;
        }
        BaseTaskBuilder baseTaskBuilder2 = lunaDownloadDelegate.LIZJ;
        if (baseTaskBuilder2 == null) {
            return false;
        }
        lunaDownloadDelegate.LIZJ().pause(baseTaskBuilder2.LIZ());
        return true;
    }

    public static void LIZ(final Object receiver, InterfaceC19791812Oz listener) {
        Lifecycle lifecycle;
        LunaDownloadUtils lunaDownloadUtils = LunaDownloadUtils.LIZ;
        String monitorScene = LunaDownloadUtils.LIZLLL();
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(monitorScene, "monitorScene");
        final LunaDownloadDelegate lunaDownloadDelegateLJIIIIZZ = LunaDownloadUtils.LJIIIIZZ(monitorScene, false);
        if (listener.getLifecycleOwner() != null) {
            ByteXGenericLifecycleObserver byteXGenericLifecycleObserver = new ByteXGenericLifecycleObserver() { // from class: X.12PC
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        onDestroy();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public final void onDestroy() {
                    lunaDownloadDelegateLJIIIIZZ.LJFF(receiver, this);
                }
            };
            LifecycleOwner lifecycleOwner = listener.getLifecycleOwner();
            if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
                lifecycle.addObserver(byteXGenericLifecycleObserver);
            }
        }
        BaseTaskBuilder baseTaskBuilder = lunaDownloadDelegateLJIIIIZZ.LIZJ;
        if (baseTaskBuilder != null) {
            baseTaskBuilder.LIZJ.put(receiver, listener);
        }
        lunaDownloadDelegateLJIIIIZZ.LIZLLL.put(receiver, listener);
    }

    public static void LIZIZ(final Object receiver, C12OM listener) {
        Lifecycle lifecycle;
        LunaDownloadUtils lunaDownloadUtils = LunaDownloadUtils.LIZ;
        String monitorScene = LunaDownloadUtils.LIZLLL();
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(monitorScene, "monitorScene");
        final LunaDownloadDelegate lunaDownloadDelegateLJIIIIZZ = LunaDownloadUtils.LJIIIIZZ(monitorScene, false);
        if (listener.getLifecycleOwner() != null) {
            ByteXGenericLifecycleObserver byteXGenericLifecycleObserver = new ByteXGenericLifecycleObserver() { // from class: X.12PD
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        onDestroy();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public final void onDestroy() {
                    lunaDownloadDelegateLJIIIIZZ.LJI(receiver, this);
                }
            };
            LifecycleOwner lifecycleOwner = listener.getLifecycleOwner();
            if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
                lifecycle.addObserver(byteXGenericLifecycleObserver);
            }
        }
        BaseTaskBuilder baseTaskBuilder = lunaDownloadDelegateLJIIIIZZ.LIZJ;
        if (baseTaskBuilder != null) {
            baseTaskBuilder.LIZLLL.put(receiver, listener);
        }
        lunaDownloadDelegateLJIIIIZZ.LJ.put(receiver, listener);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C12PF LJ(java.lang.Float r12, int r13) {
        /*
            r0 = r13 & 1
            if (r0 == 0) goto L5
            r12 = 0
        L5:
            com.ss.android.ugc.aweme.dsp.download.LunaDownloadUtils r0 = com.ss.android.ugc.aweme.dsp.download.LunaDownloadUtils.LIZ
            com.ss.android.ugc.aweme.dsp.download.LunaDownloadDelegate r1 = com.ss.android.ugc.aweme.dsp.download.LunaDownloadUtils.LJI
            if (r1 == 0) goto L79
            X.12PF r6 = new X.12PF
            r6.<init>()
            if (r12 != 0) goto L27
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.dsp.luna.FakeProgressHandler.LIZ
            com.ss.android.socialbase.downloader.model.DownloadInfo r0 = LIZLLL()
            if (r0 == 0) goto L77
            int r0 = r0.getDownloadProcess()
            float r0 = (float) r0
        L1f:
            float r0 = com.ss.android.ugc.aweme.dsp.luna.FakeProgressHandler.LIZIZ(r0)
            java.lang.Float r12 = java.lang.Float.valueOf(r0)
        L27:
            r6.LIZ = r12
            com.ss.android.socialbase.downloader.model.DownloadInfo r13 = r1.LIZIZ()
            if (r13 == 0) goto L69
            long r1 = r13.getCurBytes()
            r11 = 0
            int r0 = (r1 > r11 ? 1 : (r1 == r11 ? 0 : -1))
            r2 = 1
            if (r0 <= 0) goto L74
            long r9 = r13.getCurBytes()
        L3f:
            long r4 = r13.getRealDownloadTime()
            int r0 = (r4 > r11 ? 1 : (r4 == r11 ? 0 : -1))
            if (r0 <= 0) goto L71
            long r7 = r13.getRealDownloadTime()
        L4b:
            long r4 = r13.getTotalBytes()
            long r0 = r13.getCurBytes()
            long r4 = r4 - r0
            int r0 = (r4 > r11 ? 1 : (r4 == r11 ? 0 : -1))
            if (r0 <= 0) goto L61
            long r2 = r13.getTotalBytes()
            long r0 = r13.getCurBytes()
            long r2 = r2 - r0
        L61:
            long r2 = r2 * r7
            r0 = 1000(0x3e8, double:4.94E-321)
            long r9 = r9 * r0
            long r2 = r2 / r9
            int r0 = (int) r2
            if (r0 >= 0) goto L6a
        L69:
            r0 = -1
        L6a:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r6.LIZIZ = r0
            return r6
        L71:
            r7 = 1
            goto L4b
        L74:
            r9 = 1
            goto L3f
        L77:
            r0 = 0
            goto L1f
        L79:
            X.12PF r6 = new X.12PF
            r6.<init>()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C12P2.LJ(java.lang.Float, int):X.12PF");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean LIZJ(String monitorScene, String str, boolean z, Map map, LunaApkInfo lunaApkInfo, int i) {
        String value;
        Map map2;
        String targetFilePath;
        String tempFilePath;
        LunaApkInfo lunaApkInfo2 = lunaApkInfo;
        if ((i & 1) != 0) {
            LunaDownloadUtils lunaDownloadUtils = LunaDownloadUtils.LIZ;
            monitorScene = LunaDownloadUtils.LIZLLL();
        }
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            z = false;
        }
        if ((i & 8) != 0) {
            map = null;
        }
        if ((i & 32) != 0) {
            lunaApkInfo2 = null;
        }
        Intrinsics.checkNotNullParameter(monitorScene, "monitorScene");
        LunaDownloadUtils lunaDownloadUtils2 = LunaDownloadUtils.LIZ;
        LunaDownloadDelegate lunaDownloadDelegateLJIIIIZZ = LunaDownloadUtils.LJIIIIZZ(monitorScene, true);
        LunaApkInfo lunaApkInfo3 = LunaDownloadUtils.LJIIIZ;
        if (lunaApkInfo3 == null) {
            if (lunaApkInfo2 == null) {
                return false;
            }
            LunaDownloadUtils.LJIJ(lunaApkInfo2);
        } else {
            lunaApkInfo2 = lunaApkInfo3;
            if (lunaApkInfo2 == null) {
                return false;
            }
        }
        String str2 = lunaApkInfo2.b;
        Regex regex = new Regex("\\w*\\.apk");
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        MatchResult matchResultFind$default = Regex.find$default(regex, str2, 0, 2, null);
        if (matchResultFind$default == null || (value = matchResultFind$default.getValue()) == null || value.length() == 0) {
            return false;
        }
        lunaDownloadDelegateLJIIIIZZ.LJ.put(lunaDownloadDelegateLJIIIIZZ, lunaDownloadDelegateLJIIIIZZ.LJII.getValue());
        lunaDownloadDelegateLJIIIIZZ.LIZLLL.put(lunaDownloadDelegateLJIIIIZZ, lunaDownloadDelegateLJIIIIZZ.LJI.getValue());
        ConcurrentHashMap<Object, InterfaceC19791812Oz> concurrentHashMap = lunaDownloadDelegateLJIIIIZZ.LIZLLL;
        ConcurrentHashMap<Object, C12OM> concurrentHashMap2 = lunaDownloadDelegateLJIIIIZZ.LJ;
        if (map == null || (map2 = MapsKt__MapsKt.toMutableMap(map)) == null) {
            map2 = new HashMap();
        }
        map2.put("is_auto_resume_by_cache", C404380Fmb.LJFF(false));
        LunaAppTaskBuilder lunaAppTaskBuilder = new LunaAppTaskBuilder(lunaApkInfo2, value, concurrentHashMap, concurrentHashMap2, str, z, map2);
        lunaDownloadDelegateLJIIIIZZ.LIZJ = lunaAppTaskBuilder;
        lunaAppTaskBuilder.LJIILIIL.download(DownloadScene.APK);
        Lazy lazy = MusicKVUtils.LIZ;
        if (((Number) MusicKVUtils.LIZLLL("luna_download_info_id", 0)).intValue() != lunaAppTaskBuilder.LJIILIIL.LIZIZ) {
            LunaDownloadUtils.LIZ();
        }
        MusicKVUtils.LJI(Integer.valueOf(lunaAppTaskBuilder.LJIILIIL.LIZIZ), "luna_download_info_id");
        MusicKVUtils.LJI(Long.valueOf(System.currentTimeMillis()), "last_luna_download_info_Expired_time");
        MusicKVUtils.LJI(0, "luna_resume_install_notification_count");
        DownloadInfo downloadInfoLIZLLL = LIZLLL();
        if (downloadInfoLIZLLL == null || (targetFilePath = downloadInfoLIZLLL.getTargetFilePath()) == null) {
            targetFilePath = "";
        }
        MusicKVUtils.LJI(targetFilePath, "luna_download_last_file_name");
        DownloadInfo downloadInfoLIZLLL2 = LIZLLL();
        if (downloadInfoLIZLLL2 != null && (tempFilePath = downloadInfoLIZLLL2.getTempFilePath()) != null) {
            str3 = tempFilePath;
        }
        MusicKVUtils.LJI(str3, "luna_download_last_temp_file");
        return true;
    }
}
