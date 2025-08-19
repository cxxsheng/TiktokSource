package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.awemeservice.AwemeManagerABV2;
import com.ss.android.ugc.aweme.awemeservice.experiment.AwemeCeVideoUpdateBlockSetting;
import com.ss.android.ugc.aweme.awemeservice.experiment.AwemeReplaceStrategySetting;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.ResolutionSelectExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdManager;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.ManualResolutionUtil;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.AdChargeConfig;
import com.ss.ugc.aweme.CFGroupStruct;
import com.ss.ugc.aweme.ContentChargeStruct;
import com.ss.ugc.aweme.EntertainmentProductStruct;
import com.ss.ugc.aweme.ItemEntRightDetail;
import com.ss.ugc.aweme.ItemEntRightInfo;
import com.ss.ugc.aweme.ItemEntVIPChargeInfo;
import com.ss.ugc.aweme.ItemEntVIPConfig;
import com.ss.ugc.aweme.ItemPreAccessChargeInfo;
import com.ss.ugc.aweme.LimitFreeStruct;
import com.ss.ugc.aweme.MarketingInfo;
import com.ss.ugc.aweme.PreviewConfig;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1GGz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2333821GGz {
    public static volatile C2333821GGz LIZIZ;
    public final InterfaceC2333811GGy<String> LIZ;

    public static C2333821GGz LJ() {
        if (LIZIZ == null) {
            synchronized (C2333821GGz.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C2333821GGz();
                }
            }
        }
        return LIZIZ;
    }

    public C2333821GGz() {
        InterfaceC2333811GGy<String> c2333701GGn;
        if (C206800kB.LIZ()) {
            c2333701GGn = new C2333691GGm();
        } else {
            c2333701GGn = new C2333701GGn();
        }
        this.LIZ = c2333701GGn;
        Runnable runnable = new Runnable(this) { // from class: X.1GGp
            public CallbackRunnable _d_p;
            public final C2333821GGz a;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                C2333711GGo cacheStats = this.a.LIZ.stats();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("awemeManager cache stats  ");
                sb.append(cacheStats);
                sb.append(", adSize = ");
                sb.append(C21560919Jk.LIZJ().LIZIZ.size());
                CrashlyticsWrapper.log("AwemeManagerMonitor", StringBuilderCache.release(sb));
                Intrinsics.checkNotNull(cacheStats);
                int size = C21560919Jk.LIZJ().LIZIZ.size();
                Intrinsics.checkNotNullParameter(cacheStats, "cacheStats");
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("cache_size", cacheStats.LIZ);
                    jSONObject.put("weak_cache_size", cacheStats.LIZIZ);
                    jSONObject.put("disk_aweme_size", cacheStats.LIZJ);
                    jSONObject.put("disk_cache_size", cacheStats.LIZLLL);
                    jSONObject.put("read_aweme_from_disk_count", cacheStats.LJ);
                    jSONObject.put("finalize_write_aweme_to_disk_count", cacheStats.LJI);
                    jSONObject.put("size_write_aweme_to_disk_count", cacheStats.LJFF);
                    jSONObject.put("ad_cache_size", size);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("aweme_manager_cache_stats", jSONObject, "com.ss.android.ugc.aweme.awemeservice.AwemeManagerMob", "com.ss.android.ugc.aweme.awemeservice.AwemeManagerMob", "mobCacheStats$aweme_service_release", "(Lcom/ss/android/ugc/aweme/awemeservice/cache/AwemeCacheStats;I)V", "0");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.awe5.awe88", "mobCacheStats$aweme_service_release", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }

            {
                Intrinsics.checkNotNullParameter(this, "awemeManager");
                this.a = this;
            }
        };
        if (ABManager.getInstance().getBooleanValue(true, "aweme_manager_cache_opt_upload_enable", 31744, false)) {
            CrashlyticsWrapper.log("AwemeManagerMonitor", "awemeManager startMonitor");
            ThreadPoolHelper.getScheduledExecutor().scheduleAtFixedRate(runnable, ABManager.getInstance().getLongValue(true, "aweme_manager_cache_opt_upload_interval", 31744, Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL), ABManager.getInstance().getLongValue(true, "aweme_manager_cache_opt_upload_interval", 31744, Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL), TimeUnit.MILLISECONDS);
        }
    }

    public static boolean LJI(Aweme aweme) {
        if (aweme != null && aweme.getStoryGroup() != null && aweme.getStoryGroup().getStoryList() != null) {
            return true;
        }
        return false;
    }

    public final Aweme LIZJ(String str) {
        if (this.LIZ.containsKey(str)) {
            return this.LIZ.get(str);
        }
        return null;
    }

    public final Aweme LIZIZ(String aid) {
        Aweme awemeLIZ;
        if (!TextUtils.isEmpty(aid) && !"0".equals(aid)) {
            if (this.LIZ.LIZJ(aid, 1)) {
                awemeLIZ = this.LIZ.get(aid);
            } else {
                awemeLIZ = C21560919Jk.LIZJ().LIZ(aid);
            }
            if (awemeLIZ == null) {
                Intrinsics.checkNotNullParameter(aid, "aid");
                if (((C15C6) AwemeManagerABV2.LIZIZ.getValue()).LIZ()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("AwemeManager get aweme(");
                    sb.append(aid);
                    sb.append(") is null ,enableOpt = ");
                    sb.append(C206800kB.LIZ());
                    RuntimeException runtimeException = new RuntimeException(StringBuilderCache.release(sb));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("AwemeManagerGetAwemeWithNull_");
                    sb2.append(C206800kB.LIZ());
                    EnsureManager.ensureNotReachHere(runtimeException, StringBuilderCache.release(sb2));
                }
            }
            return awemeLIZ;
        }
        return null;
    }

    public static boolean LJFF(Aweme aweme) {
        boolean z;
        List<ItemEntVIPConfig> list;
        EntertainmentProductStruct entertainmentProductStruct;
        MarketingInfo marketingInfo;
        LimitFreeStruct limitFreeStruct;
        List<ItemEntRightDetail> list2;
        PreviewConfig previewConfig;
        if (aweme == null) {
            return false;
        }
        ContentChargeStruct contentChargeStruct = aweme.chargeInfo;
        if (contentChargeStruct != null && contentChargeStruct.isChargeContent && !contentChargeStruct.hasPaid && (previewConfig = contentChargeStruct.previewConfig) != null && !previewConfig.isPreview && previewConfig.disableReason != 0) {
            return true;
        }
        ItemEntRightInfo itemEntRightInfo = aweme.entRightInfo;
        if (itemEntRightInfo != null && (list2 = itemEntRightInfo.entRights) != null && !list2.isEmpty()) {
            for (ItemEntRightDetail itemEntRightDetail : aweme.entRightInfo.entRights) {
                if (itemEntRightDetail.rightStatus == 1) {
                    if (itemEntRightDetail.rightType == 6) {
                        return true;
                    }
                    z = true;
                }
            }
            z = false;
        } else {
            z = true;
        }
        if (!((Boolean) AwemeCeVideoUpdateBlockSetting.LIZ.getValue()).booleanValue()) {
            return false;
        }
        ContentChargeStruct contentChargeStruct2 = aweme.chargeInfo;
        if (contentChargeStruct2 != null) {
            if (contentChargeStruct2.isChargeContent && (entertainmentProductStruct = aweme.entertainmentProductInfo) != null && (marketingInfo = entertainmentProductStruct.marketInfo) != null && (limitFreeStruct = marketingInfo.limitFree) != null && limitFreeStruct.inFree) {
                return false;
            }
            if (contentChargeStruct2.isChargeContent && !contentChargeStruct2.hasPaid) {
                return true;
            }
            if (contentChargeStruct2.isChargeContent && contentChargeStruct2.hasPaid && aweme.grantByStrategyConfig != null) {
                return true;
            }
        }
        AdChargeConfig adChargeConfig = aweme.adChargeConfig;
        if (adChargeConfig != null && adChargeConfig.unlockNum > 0 && !adChargeConfig.hasPaid) {
            return true;
        }
        ItemEntVIPChargeInfo itemEntVIPChargeInfo = aweme.entVipChargeInfo;
        if (itemEntVIPChargeInfo != null && (list = itemEntVIPChargeInfo.entVipConfigs) != null && !list.isEmpty()) {
            Iterator<ItemEntVIPConfig> it = aweme.entVipChargeInfo.entVipConfigs.iterator();
            while (it.hasNext()) {
                if (it.next().hasPaid) {
                }
            }
            return true;
        }
        ItemPreAccessChargeInfo itemPreAccessChargeInfo = aweme.preAccessChargeInfo;
        if ((itemPreAccessChargeInfo == null || itemPreAccessChargeInfo.hasPaid) && z) {
            return false;
        }
        return true;
    }

    public static boolean LIZ(Aweme aweme, Aweme aweme2) {
        if (!ResolutionSelectExperiment.LIZJ() || !ResolutionSelectExperiment.LIZ().LJI()) {
            return true;
        }
        ManualResolutionUtil.INSTANCE.getClass();
        if (ManualResolutionUtil.LIZ(aweme) && !ManualResolutionUtil.LIZ(aweme2)) {
            return false;
        }
        return true;
    }

    public static void LJIIJ(int i, Aweme aweme) {
        if (aweme != null) {
            AwemeStatistics statistics = aweme.getStatistics();
            aweme.setCollectStatus(i);
            if (statistics != null && statistics.getCollectCount() != -1) {
                long collectCount = statistics.getCollectCount();
                int i2 = 1;
                if (i != 1) {
                    i2 = -1;
                }
                statistics.setCollectCount(collectCount + i2);
            }
        }
    }

    public final Aweme LIZLLL(int i, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("type");
        sb.append(i);
        String strRelease = StringBuilderCache.release(sb);
        if (this.LIZ.containsKey(strRelease)) {
            return this.LIZ.get(strRelease);
        }
        return null;
    }

    public final void LJIIJJI(int i, Aweme aweme) {
        LJIIJ(i, aweme);
        Aweme awemeLIZIZ = LIZIZ(aweme.getAid());
        if (awemeLIZIZ != null && awemeLIZIZ != aweme && aweme.getStatistics() != awemeLIZIZ.getStatistics()) {
            LJIIJ(i, awemeLIZIZ);
            this.LIZ.LIZIZ(awemeLIZIZ, awemeLIZIZ.getAid());
        }
    }

    public final void LJIIL(int i, Aweme aweme) {
        aweme.setUserDigg(i);
        AwemeStatistics statistics = aweme.getStatistics();
        if (i == 0) {
            if (statistics != null) {
                statistics.setDiggCount(statistics.getDiggCount() - 1);
            }
        } else if (statistics != null) {
            statistics.setDiggCount(statistics.getDiggCount() + 1);
        }
        this.LIZ.LIZIZ(aweme, aweme.getAid());
    }

    public final Aweme LJII(Aweme aweme, String str) {
        if (!TextUtils.isEmpty(str) && aweme != null) {
            if (C206800kB.LIZ()) {
                if (C21560919Jk.LIZJ().LIZ(str) != null) {
                    C21560919Jk c21560919JkLIZJ = C21560919Jk.LIZJ();
                    c21560919JkLIZJ.getClass();
                    if (!TextUtils.isEmpty(str) && c21560919JkLIZJ.LIZ(str) != null) {
                        c21560919JkLIZJ.LIZIZ.remove(str);
                        AwemeRawAdManager.INSTANCE.getClass();
                        AwemeRawAdManager.LIZLLL(str);
                    }
                }
                if (this.LIZ.LIZJ(str, 0)) {
                    Aweme aweme2 = this.LIZ.get(str);
                    if (aweme2 != null) {
                        Object objMoveWeakAwemeManagerReference = aweme2.moveWeakAwemeManagerReference();
                        if (objMoveWeakAwemeManagerReference instanceof C2333761GGt) {
                            C2333761GGt c2333761GGt = (C2333761GGt) objMoveWeakAwemeManagerReference;
                            c2333761GGt.LIZ = null;
                            c2333761GGt.LIZIZ = null;
                            c2333761GGt.LIZJ = null;
                        }
                    }
                    this.LIZ.LIZIZ(aweme, str);
                    return aweme;
                }
                LJIIIIZZ(aweme, 0);
                return aweme;
            }
            if (((Boolean) AwemeReplaceStrategySetting.LIZ.getValue()).booleanValue()) {
                if (this.LIZ.containsKey(str)) {
                    this.LIZ.LIZIZ(aweme, str);
                }
                if (C21560919Jk.LIZJ().LIZ(str) != null) {
                    C21560919Jk c21560919JkLIZJ2 = C21560919Jk.LIZJ();
                    c21560919JkLIZJ2.getClass();
                    if (!TextUtils.isEmpty(str) && c21560919JkLIZJ2.LIZ(str) != null) {
                        c21560919JkLIZJ2.LIZIZ.remove(str);
                        AwemeRawAdManager.INSTANCE.getClass();
                        AwemeRawAdManager.LIZLLL(str);
                    }
                }
                LJIIIIZZ(aweme, 0);
                return aweme;
            }
            this.LIZ.LIZIZ(aweme, str);
        }
        return aweme;
    }

    public final Aweme LJIIIIZZ(Aweme aweme, int i) {
        Aweme aweme2;
        if (aweme == null || TextUtils.isEmpty(aweme.getAid()) || LJFF(aweme) || LJI(aweme)) {
            return aweme;
        }
        CFGroupStruct cFGroupStruct = aweme.cfGroup;
        if (cFGroupStruct != null && cFGroupStruct.cfList != null) {
            return aweme;
        }
        if (!aweme.isAd() && aweme.getActivityPendant() == null) {
            InterfaceC2333811GGy<String> interfaceC2333811GGy = this.LIZ;
            if (!TextUtils.isEmpty(aweme.getAid()) && interfaceC2333811GGy != null && !aweme.isProhibited() && !aweme.isSelfSee()) {
                if (C206800kB.LIZ()) {
                    return LJIIIZ(aweme.getAid(), aweme, this.LIZ);
                }
                if (interfaceC2333811GGy.containsKey(aweme.getAid()) && (aweme2 = interfaceC2333811GGy.get(aweme.getAid())) != null) {
                    aweme2.update(aweme, LIZ(aweme2, aweme));
                    aweme = aweme2;
                }
                interfaceC2333811GGy.LIZIZ(aweme, aweme.getAid());
                return aweme;
            }
            return aweme;
        }
        return C21560919Jk.LIZJ().LJ(i, aweme);
    }

    public static Aweme LJIIIZ(String str, Aweme aweme, InterfaceC2333811GGy<String> interfaceC2333811GGy) {
        if (interfaceC2333811GGy.LIZJ(str, 0)) {
            Aweme aweme2 = interfaceC2333811GGy.get(str);
            if (aweme2 != null) {
                if (aweme2 != aweme) {
                    Object objMoveWeakAwemeManagerReference = aweme.moveWeakAwemeManagerReference();
                    if (objMoveWeakAwemeManagerReference instanceof C2333761GGt) {
                        C2333761GGt c2333761GGt = (C2333761GGt) objMoveWeakAwemeManagerReference;
                        c2333761GGt.LIZ = null;
                        c2333761GGt.LIZIZ = null;
                        c2333761GGt.LIZJ = null;
                    }
                    aweme2.update(aweme, LIZ(aweme2, aweme));
                    return aweme2;
                }
                return aweme;
            }
            interfaceC2333811GGy.LIZIZ(aweme, str);
            return aweme;
        }
        interfaceC2333811GGy.LIZIZ(aweme, str);
        return aweme;
    }
}
