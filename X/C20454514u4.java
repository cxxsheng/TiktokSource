package X;

import Y.ACallableS393S0100000_6;
import Y.ACallableS428S0100000_41;
import android.os.SystemClock;
import android.util.Pair;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.im.core.api.exp.IMDBReconstructSetting;
import com.bytedance.ies.im.core.api.exp.IMDBReconstructSettingV2;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImEnterChatFragmentExp;
import com.ss.android.ugc.aweme.im.sdk.view.IMDBErrorViewDialog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.service.HomepageCommonService;
import com.ss.android.ugc.aweme.setting.services.DiskCacheService;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.14u4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20454514u4 extends AbstractC1022380cbR {
    public long a;
    public long b;
    public boolean c;
    public int d;
    public Map<String, ? extends Object> e;

    public final boolean LJFF() {
        long seconds;
        int iLLZILL;
        boolean z;
        boolean z2;
        IMDBReconstructSettingV2 iMDBReconstructSettingV2 = IMDBReconstructSettingV2.INSTANCE;
        if (!iMDBReconstructSettingV2.ignoreIntervalToRepairDB()) {
            return false;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        C20451014tV c20451014tVLIZ = C20451114tW.LIZ();
        Pair<Integer, Boolean> pairLIZ = c20451014tVLIZ.LIZ();
        Boolean bool = (Boolean) pairLIZ.second;
        Object first = pairLIZ.first;
        Intrinsics.checkNotNullExpressionValue(first, "first");
        this.d = ((Number) first).intValue();
        if (bool.booleanValue()) {
            this.a = (long) (1024 * DiskCacheService.LJII().LIZLLL());
            Pair<Long, Long> pairLIZIZ = c20451014tVLIZ.LIZIZ(IMDBReconstructSetting.getReconstructMinFreeSpace());
            if (((Number) pairLIZIZ.first).longValue() >= ((Number) pairLIZIZ.second).longValue()) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.c = z2;
            long jLongValue = ((Number) pairLIZIZ.second).longValue();
            Object first2 = pairLIZIZ.first;
            Intrinsics.checkNotNullExpressionValue(first2, "first");
            this.b = RangesKt___RangesKt.coerceAtLeast(jLongValue - ((Number) first2).longValue(), 0L);
            IMModuleTag iMModuleTag = IMModuleTag.DBRepair;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("DBErrorRepairV2 showRepairPage_isSpaceEnough=");
            sb.append(this.c);
            sb.append("_needCleanAppSpaceKb=");
            sb.append(this.b);
            sb.append("_appCacheSizeKb=");
            sb.append(this.a);
            sb.append("_reason=");
            sb.append(this.d);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        }
        Pair<Boolean, Boolean> pairK2 = C20433614qh.LJI().K2();
        Pair<Long, Long> pairLLLIL = C20433614qh.LJI().LLLIL();
        Long l = (Long) pairLLLIL.first;
        Long l2 = (Long) pairLLLIL.second;
        Pair<Long, Long> pairLJJLIIIJ = C20433614qh.LJI().LJJLIIIJ();
        Pair pair = new Pair(Long.valueOf(C20433614qh.LJIJI().LJJZZIII()), Integer.valueOf(C20433614qh.LJIJI().LJJLJLI()));
        long jLJ = c20451014tVLIZ.LJ(null, true);
        long jLJ2 = c20451014tVLIZ.LJ(null, false);
        if (jLJ <= 0 && !((Boolean) pairK2.first).booleanValue() && l.longValue() > 0) {
            Intrinsics.checkNotNull(l);
            jLJ = jUptimeMillis - l.longValue();
            c20451014tVLIZ.LJ(Long.valueOf(jLJ), true);
        }
        if (jLJ2 <= 0 && !((Boolean) pairK2.second).booleanValue() && l2.longValue() > 0) {
            Intrinsics.checkNotNull(l2);
            jLJ2 = jUptimeMillis - l2.longValue();
            c20451014tVLIZ.LJ(Long.valueOf(jLJ2), false);
        }
        long jLLILLL = C20433614qh.LJIJI().LLILLL(null);
        if (jLLILLL > 0) {
            seconds = TimeUnit.MILLISECONDS.toSeconds(jUptimeMillis - jLLILLL);
        } else {
            seconds = 0;
        }
        int iF0 = -1;
        if (!C20433614qh.LJJ()) {
            iLLZILL = -1;
        } else {
            iLLZILL = C20433614qh.LJI().LLZILL();
        }
        if (C20433614qh.LJJ()) {
            iF0 = C20433614qh.LJI().f0();
        }
        IMModuleTag iMModuleTag2 = IMModuleTag.WCDB2;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[WCDB2] convCount=");
        sb2.append(iLLZILL);
        sb2.append("_msgCount=");
        sb2.append(iF0);
        IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
        if (seconds > 0 && seconds < iMDBReconstructSettingV2.getConfig().getRepairAgainInterval()) {
            z = true;
        } else {
            z = false;
        }
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        Object first3 = pair.first;
        Intrinsics.checkNotNullExpressionValue(first3, "first");
        Object second = pairLJJLIIIJ.second;
        Intrinsics.checkNotNullExpressionValue(second, "second");
        Map<String, ? extends Object> mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("app_cache_kb", Long.valueOf(this.a)), TuplesKt.to("need_clean_app_space_kb", Long.valueOf(this.b)), TuplesKt.to("is_space_enough", Boolean.valueOf(this.c)), TuplesKt.to("need_repair", bool), TuplesKt.to("repair_reason", Integer.valueOf(this.d)), TuplesKt.to("conv_count", Integer.valueOf(iLLZILL)), TuplesKt.to("msg_count", Integer.valueOf(iF0)), TuplesKt.to("repair_open_err_duration", Long.valueOf(jLJ)), TuplesKt.to("repair_op_err_duration", Long.valueOf(jLJ2)), TuplesKt.to("db_reconstruct_count", pair.second), TuplesKt.to("last_reconstruct_interval_sec", Long.valueOf(timeUnit.toSeconds(jUptimeMillis - ((Number) first3).longValue()))), TuplesKt.to("last_restart_app_interval_sec", Long.valueOf(seconds)), TuplesKt.to("is_db_open_error", pairK2.first), TuplesKt.to("is_db_op_error", pairK2.second), TuplesKt.to("total_show_count", pairLJJLIIIJ.first), TuplesKt.to("last_show_interval", Long.valueOf(timeUnit.toSeconds(jUptimeMillis - ((Number) second).longValue()))));
        IMDBErrorViewDialog.Companion.getClass();
        C298060BfV.LIZ(3, mapMapOf);
        this.e = mapMapOf;
        if (bool.booleanValue() && !z) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC549150LYw
    public final void runAsyncTask(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ImTask.callInBackground("DBErrorDialogV2Task_runAsyncTask", new ACallableS428S0100000_41(this, 12));
    }

    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        boolean zIsTeenModeON = ComplianceServiceProvider.teenModeService().isTeenModeON();
        boolean zLJIJJLI = HomepageCommonService.LJII().LJIJJLI();
        AbstractC1866010yY8 abstractC1866010yY8LIZJ = C1865400yX9.LIZJ(context);
        if (abstractC1866010yY8LIZJ != null) {
            boolean zIsViewValid = abstractC1866010yY8LIZJ.isViewValid();
            if (!zIsTeenModeON && zIsViewValid && !zLJIJJLI) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC1022390cbS
    public final boolean canShowByAppEnvironment(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        boolean zIsTeenModeON = ComplianceServiceProvider.teenModeService().isTeenModeON();
        boolean zLJIJJLI = HomepageCommonService.LJII().LJIJJLI();
        AbstractC1866010yY8 abstractC1866010yY8LIZJ = C1865400yX9.LIZJ(context);
        if (abstractC1866010yY8LIZJ == null) {
            return false;
        }
        boolean zIsViewValid = abstractC1866010yY8LIZJ.isViewValid();
        if (ImEnterChatFragmentExp.LIZIZ()) {
            C1736950vBy c1736950vByLIZJ = C579310Mh4.LIZJ();
            FragmentActivity fragmentActivityLIZJ = context.LIZJ();
            c1736950vByLIZJ.getClass();
            if (C1736950vBy.LJII(fragmentActivityLIZJ, false)) {
                IMLog2.LJIIJ(IMModuleTag.DBRepair, "DBErrorRepairV2 in chat room by fragment not show", null);
                return false;
            }
        }
        if (zIsTeenModeON || !zIsViewValid || zLJIJJLI) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC19820312Zy
    public final void showPopView(C112J context, C856600XcF wrapper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        C20451114tW.LIZ().getClass();
        long jLongValue = ((Number) C20433614qh.LJI().LJJLIIIJ().first).longValue() + 1;
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (context.LIZJ() != null) {
            C16ET c16etLIZ = C1726060uuP.LIZ("aweme://setting/db_repair_v2", "db_repair");
            c16etLIZ.LJFF = "smart_router";
            c16etLIZ.LIZJ.putExtra("from", 0);
            c16etLIZ.LIZJ.putExtra("total_show_count", jLongValue);
            c16etLIZ.LIZJ.putExtra("need_repair", true);
            c16etLIZ.LIZJ.putExtra("app_cache_kb", this.a);
            c16etLIZ.LIZJ.putExtra("need_clean_app_space_kb", this.b);
            c16etLIZ.LIZJ.putExtra("is_space_enough", this.c);
            c16etLIZ.LIZJ.putExtra("repair_reason", this.d);
            c16etLIZ.LIZIZ();
        }
        wrapper.LJ();
        C20451114tW.LIZ().getClass();
        C20433614qh.LJI().LJJL(jUptimeMillis);
        ImTask.callInBackground("DBErrorDialogV2Task_showPopView", new ACallableS393S0100000_6(this, 12));
        wrapper.LIZIZ();
    }
}
