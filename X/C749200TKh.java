package X;

import O.O;
import android.app.ActivityManager;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TKh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C749200TKh {
    public static final long[] LIZJ() {
        ActivityManager activityManager = (ActivityManager) C765500Tth.LIZIZ().getSystemService("activity");
        long[] jArr = new long[3];
        if (activityManager != null) {
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            activityManager.getMemoryInfo(memoryInfo);
            long j = memoryInfo.totalMem;
            long j2 = 1024;
            long j3 = 8;
            jArr[0] = ((j / j2) / j2) / j3;
            long j4 = memoryInfo.availMem;
            jArr[1] = (((j - j4) / j2) / j2) / j3;
            jArr[2] = ((j4 / j2) / j2) / j3;
        }
        return jArr;
    }

    public static final void LJI(String str) {
        C748350THa.LIZJ.LJIIJ(str);
    }

    public static final boolean LJFF(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            C749210TKi c749210TKiLIZLLL = LIZLLL(SettingsManager.getInstance().getIntValue("pre_publish_min_device_total_memory_mb_level_2", 1600), context);
            C1G59.LJIILIIL(C0GHI.LIZIZ, O.C("PreSyntheticMachinePerformanceLimitLevel2 ", c749210TKiLIZLLL.LIZIZ));
            return c749210TKiLIZLLL.LIZ;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.pub6.pre47", "ispre1synmac2perlimlev2", "java/lang/Throwable", ProfileManager.VERSION);
            C1G59.LJIIIZ(C0GHI.LIZIZ, th);
            return false;
        }
    }

    public static final boolean LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        boolean enablePreUpload = C2268221DjV.LIZ().LJIJJLI().getEnablePreUpload(false);
        boolean enablePreUploadByUser = C2268221DjV.LIZ().LJIJJLI().getEnablePreUploadByUser(true);
        boolean zLJFF = CreativeLoginDSLKt.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enableByServer: ");
        sb.append(enablePreUpload);
        sb.append(" enableByUser: ");
        sb.append(enablePreUploadByUser);
        sb.append(" hasLogin: ");
        sb.append(zLJFF);
        LJI(StringBuilderCache.release(sb));
        if (!enablePreUpload || !enablePreUploadByUser || !zLJFF || LJ(context)) {
            return false;
        }
        return true;
    }

    public static final boolean LJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            C749210TKi c749210TKiLIZLLL = LIZLLL(SettingsManager.getInstance().getIntValue("pre_publish_min_device_total_memory_mb_level_1", 1600), context);
            LJI("PreSyntheticMachinePerformanceLimitLevel1 isLimit: " + c749210TKiLIZLLL.LIZ + "  reason: " + c749210TKiLIZLLL.LIZIZ);
            return c749210TKiLIZLLL.LIZ;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.pub6.pre47", "ispre1synmac2perlimlev1", "java/lang/Throwable", ProfileManager.VERSION);
            C1G59.LJIIIZ(C0GHI.LIZIZ, th);
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r0v32, types: [T, java.lang.Integer] */
    public static final C749210TKi LIZLLL(int i, Context context) {
        if (ABManager.getInstance().getBooleanValue(true, "enable_pre_publish_dynamic_memory", 31744, false)) {
            LJI("PrePublishDynamicMemorySetting enable");
            C1787420wVN c1787420wVNLIZJ = C1787420wVN.LIZJ();
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            callScope.getCallResult().value = 1128;
            callScope.setHasMatched(true);
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = 0;
            }
            InterfaceC1778310wGg interfaceC1778310wGgLIZIZ = c1787420wVNLIZJ.LIZIZ(((Number) callScope.getCallResult().value).intValue());
            CallScope callScope2 = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope2.getHasMatched()) {
                callScope2.getCallResult().value = "enable_pre_publish_by_performance";
            }
            String str = (String) callScope2.getCallResult().value;
            if (interfaceC1778310wGgLIZIZ != null && interfaceC1778310wGgLIZIZ.LIZ(str)) {
                boolean zLJIIJ = interfaceC1778310wGgLIZIZ.LJIIJ(str, false);
                HashMap<String, String> map = new HashMap<>();
                interfaceC1778310wGgLIZIZ.LJIJ(map);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("try success value: ");
                sb.append(zLJIIJ);
                sb.append(" map: ");
                sb.append(map);
                LJI(StringBuilderCache.release(sb));
                return new C749210TKi(!zLJIIJ, "bytebench");
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("try failed,bytebench not containsKey ");
            sb2.append(str);
            LJI(StringBuilderCache.release(sb2));
        }
        Intrinsics.checkNotNullParameter(context, "context");
        long j = 1024;
        int iLIZ = (int) ((C0SAL.LIZ(context) / j) / j);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("try common limit totalMemory: ");
        sb3.append(iLIZ);
        sb3.append(" minDeviceTotalMemoryMB: ");
        sb3.append(i);
        LJI(StringBuilderCache.release(sb3));
        if (i > 0 && iLIZ > 0 && iLIZ < i) {
            LJI("try common: false");
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("TotalMemory min:");
            sb4.append(i);
            sb4.append(" current:");
            sb4.append(iLIZ);
            return new C749210TKi(true, StringBuilderCache.release(sb4));
        }
        LJI("try common: true");
        return new C749210TKi(false, "allow");
    }

    /* JADX WARN: Code restructure failed: missing block: B:69:0x02f1, code lost:
    
        if (com.ss.android.ugc.aweme.freeflowcard.strategy.FreeFlowStrategy.LIZJ().shouldPlay(false) != false) goto L70;
     */
    /* JADX WARN: Removed duplicated region for block: B:51:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x02b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int LIZ(android.content.Context r24, com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r25) {
        /*
            Method dump skipped, instructions count: 787
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C749200TKh.LIZ(android.content.Context, com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel):int");
    }
}
