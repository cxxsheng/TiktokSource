package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.app.SharePrefCacheItem;
import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.reminder.PendingVideoState;
import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.reminder.RemindEvent;
import com.ss.android.ugc.aweme.compliance.common.ComplianceManager;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ContinuousTimeCalculator;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ab.AddictionHighRiskExemptSettings;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.usagestatistic.AntiAddictionNoticeComponent;
import com.ss.android.ugc.aweme.compliance.protection.timelock.TimeLockRuler;
import com.ss.android.ugc.aweme.compliance.protection.timelock.ui.U14RestForTimeLockOrNightLimitActivity;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0kF7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1316060kF7 extends AbstractC1315170kDg {
    public final C1316070kF8 LIZ = new AbstractC1293400jeZ() { // from class: X.0kF8
        @Override // X.AbstractC1293400jeZ
        public final SharePrefCacheItem<Long> LIZIZ() {
            return SharePrefCache.inst().getLastLockedTime();
        }
    };

    @Override // X.AbstractC1315170kDg, X.InterfaceC1316100kFB
    public final void LIZ(long j) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryToPerform continuousDuration ");
        sb.append(j);
        ALog.i("AppendTimeTicker", StringBuilderCache.release(sb));
        if (!TimeLockRuler.isTeenModeON() && TimeLockRuler.isRuleValid() && TimeLockRuler.isTimeLockOn()) {
            long checkGap = ContinuousTimeCalculator.getCheckGap();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("append duration ");
            sb2.append(checkGap);
            ALog.i("AppendTimeTicker", StringBuilderCache.release(sb2));
            if (checkGap >= 0) {
                long jLIZIZ = C1315250kDo.LIZIZ();
                if (LIZ(jLIZIZ)) {
                    ALog.i("AppendTimeTicker", "时间锁: 当日时间清空");
                    SharePrefCache.inst().getTodayVideoPlayTime().LIZLLL(0L, false);
                    LIZIZ().LIZLLL(Long.valueOf(jLIZIZ), false);
                }
                long jLongValue = SharePrefCache.inst().getTodayVideoPlayTime().getCache().longValue();
                ComplianceManager complianceManager = ComplianceManager.LIZ;
                if (!ComplianceManager.LJIILIIL() || (C568630MBu.LIZIZ() && !(AppMonitor.INSTANCE.getCurrentActivity() instanceof U14RestForTimeLockOrNightLimitActivity))) {
                    jLongValue += checkGap;
                }
                SharePrefCache.inst().getTodayVideoPlayTime().LIZLLL(Long.valueOf(jLongValue), false);
                if (!LIZIZ(jLongValue)) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("today duration: ");
                    sb3.append(jLongValue);
                    sb3.append(",upload duration: ");
                    sb3.append(checkGap);
                    ALog.i("AppendTimeTicker", StringBuilderCache.release(sb3));
                    C1315080kDX.LIZIZ.LIZIZ(1, checkGap);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v21, types: [T, java.lang.Boolean] */
    public static boolean LIZIZ(long j) {
        String str;
        C1316050kF6.LIZ().getClass();
        int lockTimeInMin = TimeLockRuler.getLockTimeInMin() * 60 * 1000;
        if (ABManager.getInstance().getBooleanValue(true, "debug_test_anti_addiction", 31744, false)) {
            lockTimeInMin /= 20;
        }
        long j2 = lockTimeInMin;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("today limitTime: ");
        sb.append(j2);
        ALog.i("AppendTimeTicker", StringBuilderCache.release(sb));
        if (j < j2) {
            return false;
        }
        AntiAddictionNoticeComponent.a.getClass();
        C1316080kF9 c1316080kF9 = (C1316080kF9) AntiAddictionNoticeComponent.i.LJJIFFI.getValue();
        c1316080kF9.getClass();
        if (!TimeLockRuler.isTeenModeON()) {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Boolean.FALSE;
            }
            if (!((Boolean) callScope.getCallResult().value).booleanValue() && !C1318330kIm.LIZ()) {
                if (C1317600kHb.LJJJJJ.getInt(c1316080kF9.LIZ.LIZLLL, 0) != 1) {
                    if (!C1318330kIm.LIZLLL()) {
                        PendingVideoState pendingVideoState = null;
                        RemindEvent remindEvent = new RemindEvent(0L, "", "", "", 12, 0, 0L, 0L, "", -1, null, MapsKt__MapsKt.emptyMap());
                        if (!c1316080kF9.LIZJ.LIZIZ(remindEvent)) {
                            CrashlyticsWrapper.log("TeenTimeHelper", "AntiAddiction: 启动时长不满足要求，时间锁发生避让");
                        } else {
                            if (!c1316080kF9.LIZLLL.LIZJ(remindEvent)) {
                                CrashlyticsWrapper.log("TeenTimeHelper", "AntiAddiction: 提醒展示间隔不满足条件，时间锁发生避让");
                                return false;
                            }
                            MutableLiveData<RemindEvent> mutableLiveData = AntiAddictionNoticeComponent.c;
                            RemindEvent value = mutableLiveData.getValue();
                            if (value != null) {
                                c1316080kF9.LIZIZ.getClass();
                                if (C1317200kGx.LIZIZ(remindEvent, value)) {
                                    mutableLiveData.postValue(null);
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("AntiAddiction: 时间锁即将展示，待展示的蒙层被回撤 ");
                                    sb2.append(value.LJIIIZ());
                                    CrashlyticsWrapper.log("TeenTimeHelper", StringBuilderCache.release(sb2));
                                } else {
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("AntiAddiction: 有待展示的蒙层 ");
                                    sb3.append(value.LJIIIZ());
                                    sb3.append("，时间锁发生避让");
                                    CrashlyticsWrapper.log("TeenTimeHelper", StringBuilderCache.release(sb3));
                                    return false;
                                }
                            }
                            MutableLiveData<C932603dx> mutableLiveData2 = AntiAddictionNoticeComponent.e;
                            C932603dx value2 = mutableLiveData2.getValue();
                            if (value2 != null) {
                                pendingVideoState = value2.LIZJ;
                            }
                            if (pendingVideoState == PendingVideoState.Pending) {
                                C1317200kGx c1317200kGx = c1316080kF9.LIZIZ;
                                RemindEvent remindEvent2 = value2.LJ;
                                c1317200kGx.getClass();
                                if (C1317200kGx.LIZIZ(remindEvent, remindEvent2)) {
                                    mutableLiveData2.postValue(C932603dx.LIZ(value2, PendingVideoState.Deleting));
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("AntiAddiction: 时间锁即将展示，待展示的提醒视频被回撤 ");
                                    sb4.append(value2.LJ.LJIIIZ());
                                    CrashlyticsWrapper.log("TeenTimeHelper", StringBuilderCache.release(sb4));
                                } else {
                                    StringBuilder sb5 = StringBuilderCache.get();
                                    sb5.append("AntiAddiction: 有待展示的提醒视频 ");
                                    sb5.append(value2.LJ.LJIIIZ());
                                    sb5.append("，时间锁发生避让");
                                    CrashlyticsWrapper.log("TeenTimeHelper", StringBuilderCache.release(sb5));
                                    return false;
                                }
                            }
                        }
                    }
                }
            }
            return false;
        }
        if (!AddictionHighRiskExemptSettings.LIZ().LJ()) {
            return false;
        }
        ALog.i("AppendTimeTicker", "enter time lock");
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("今日时长 todayDuration = [");
        sb6.append(j);
        sb6.append("]");
        ALog.i("AppendTimeTicker", StringBuilderCache.release(sb6));
        if (TimeLockRuler.isTeenModeON()) {
            str = "";
        } else {
            str = "main_time_ticker";
        }
        Observable.just(str).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<String>() { // from class: X.0kDt
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable th) {
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable disposable) {
            }

            @Override // io.reactivex.Observer
            public final void onNext(String str2) {
                C1315250kDo.LJIILL(null, str2);
            }
        });
        return true;
    }
}
