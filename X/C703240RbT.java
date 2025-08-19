package X;

import android.app.Activity;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.initializer.StorageManagerService;
import com.ss.android.ugc.aweme.property.ToolsShootCleanStorage;
import com.ss.android.ugc.aweme.property.ToolsShootCleanStorageAmountMB;
import com.ss.android.ugc.aweme.property.ToolsShootCleanStorageDurationLimit;
import com.ss.android.ugc.aweme.property.ToolsShootCleanStorageIgnoreOldStrategy;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.video.local.LocalVideoPlayerManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import dmt.av.video.record.RecordConditionCheck__RecordConditionCheckKt$checkLowStorageAndClean$1;
import kotlin.jvm.internal.ALambdaS21S0000100_16;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* renamed from: X.0RbT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C703240RbT {
    public static final boolean LIZ(final Activity activity, String str) {
        String str2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (str == null) {
            str2 = "other";
        } else {
            str2 = str;
        }
        if (!C704080Rcp.LIZ(str2)) {
            ExecutorC703230RbS.b.execute(new Runnable() { // from class: X.0Jej
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f1177ce, activity);
                }
            });
        } else {
            Context applicationContext = activity.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            long jLIZJ = C0LAF.LIZJ(applicationContext);
            long j = 1024;
            long j2 = (jLIZJ / j) / j;
            CreativeMonitorExperiment.LJII("record_storage", new ALambdaS21S0000100_16(j2 / 20, 30));
            if (Intrinsics.areEqual("direct_shoot", str)) {
                int iIntValue = ((Number) ToolsShootCleanStorageAmountMB.LIZ.getValue()).intValue();
                C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("RecordCheck checkLowStorageAndClean start check, sdAvailableSizeMB:");
                sb.append(j2);
                sb.append(", cleanStorageAmountMB:");
                sb.append(iIntValue);
                C1G59.LIZJ(c1339120kqJ, StringBuilderCache.release(sb));
                if (ToolsShootCleanStorage.LIZ() != 0 && j2 < iIntValue) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new RecordConditionCheck__RecordConditionCheckKt$checkLowStorageAndClean$1(activity, jCurrentTimeMillis + ((Number) ToolsShootCleanStorageDurationLimit.LIZ.getValue()).intValue(), jCurrentTimeMillis, j2, null), 2, null);
                }
                if (((Boolean) ToolsShootCleanStorageIgnoreOldStrategy.LIZ.getValue()).booleanValue()) {
                    return true;
                }
            }
            if (jLIZJ >= 20971520) {
                return true;
            }
            long j3 = 20971520 - jLIZJ;
            if (j3 <= 0) {
                return true;
            }
            long jSlimLocalImageCache = j3 - ((IExternalService) AsyncService.Companion.from(IExternalService.class).ensureReady()).publishService().slimLocalImageCache(j3);
            C2317371Fga.LIZJ.getClass();
            LocalVideoPlayerManager localVideoPlayerManagerLIZLLL = LocalVideoPlayerManager.LIZLLL();
            localVideoPlayerManagerLIZLLL.LIZIZ();
            if (localVideoPlayerManagerLIZLLL.a.LJIIIZ(jSlimLocalImageCache)) {
                return true;
            }
            C1339120kqJ c1339120kqJ2 = C1339120kqJ.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("RecordCheck disk space insufficient sdAvailableSize:");
            sb2.append(jLIZJ);
            sb2.append(" minDiskAmountByte:");
            sb2.append(20971520L);
            C1G59.LJI(c1339120kqJ2, StringBuilderCache.release(sb2));
            ExecutorC703230RbS.b.a.postDelayed(new Runnable() { // from class: X.0LA8
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f11253f, activity.getApplicationContext());
                    StorageManagerService.LIZ().showStorageFullDialog();
                }
            }, 1000L);
        }
        return false;
    }
}
