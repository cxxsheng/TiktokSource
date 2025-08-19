package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.SyncResultObserver;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.api.AntiAddictionSettingsApi;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.mob.AntiAddictionSLOStatistic;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import io.reactivex.Observable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jfS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1293950jfS {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final String tag, Function1 function1, Function1 function12, boolean z) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            ALog.i("AntiAddictionSettingsManager", "Don't need sync anti addiction settings in teen mode.");
            if (function12 != null) {
                function12.invoke("防沉迷功能未生效");
                return;
            }
            return;
        }
        String curUserId = AccountProxyService.userService().getCurUserId();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sync anti addiction settings for user ");
        sb.append(curUserId);
        sb.append(", isRetry=");
        sb.append(z);
        ALog.i("AntiAddictionSettingsManager", StringBuilderCache.release(sb));
        try {
            AntiAddictionSettingsApi.Companion companion = AntiAddictionSettingsApi.LIZ;
            Object second = BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.compliance.protection.antiaddiction.AntiAddictionSettingsManager$buildRequestTag$provider$1
                @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                public final int triggerType() {
                    return !Intrinsics.areEqual(tag, "cold_boot") ? 1 : 0;
                }
            }).second;
            Intrinsics.checkNotNullExpressionValue(second, "second");
            Observable<String> antiAddictionSettingRaw = companion.getAntiAddictionSettingRaw(tag, (String) second, C1318810kJY.LIZIZ.isElderModeEnable() ? 1 : 0);
            Intrinsics.checkNotNull(curUserId);
            antiAddictionSettingRaw.subscribe(new SyncResultObserver(tag, curUserId, z, function1));
            C1022360cbP.LJIIJJI(AntiAddictionSLOStatistic.LIZLLL, z);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com6.pro1.ant.ant14", "syas", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("we meet an exception, sync anti addiction settings for user ");
            sb2.append(curUserId);
            sb2.append(", isRetry=");
            sb2.append(z);
            ALog.w("AntiAddictionSettingsManager", StringBuilderCache.release(sb2), th);
            AntiAddictionSLOStatistic.LIZLLL.LJIIIZ(-1, null, z);
            if (function12 != null) {
                String message = th.getMessage();
                if (message == null) {
                    message = th.getClass().getSimpleName();
                }
                Intrinsics.checkNotNull(message);
                function12.invoke(message);
            }
        }
    }
}
