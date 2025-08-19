package X;

import O.O;
import com.bytedance.apm.util.ThreadUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.circle.AbFilterTimeUtils;
import com.ss.android.ugc.aweme.common.circle.cache.AbFilterCacheClearBeat;
import com.ss.android.ugc.aweme.common.circle.experiment.AbFilterLabelCreateExpiredDaysSettings;
import com.ss.android.ugc.aweme.common.circle.experiment.AbFilterLabelLaunchCacheSettings;
import com.ss.android.ugc.aweme.common.circle.experiment.AbFilterLabelReadExpiredDaysSettings;
import com.ss.android.ugc.aweme.common.circle.experiment.AbFilterLabelSolidToggleSettings;
import com.ss.android.ugc.aweme.utils.DateUtils;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.12Na, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19786712Na {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LJ() {
        C12NW c12nw;
        if (!C12NX.LIZ() || (c12nw = C12NX.LIZ) == null || !c12nw.LIZ.invoke().booleanValue()) {
            return false;
        }
        return true;
    }

    public static Keva LIZJ() {
        String strInvoke;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("client_ab_filter_");
        C12NW c12nw = C12NX.LIZ;
        if (c12nw == null || (strInvoke = c12nw.LIZJ.invoke()) == null) {
            strInvoke = "";
        }
        sb.append(strInvoke);
        return Keva.getRepo(StringBuilderCache.release(sb));
    }

    public static void LIZIZ() {
        DateFormat simpleDateFormat;
        long jLongValue;
        Long lLJI;
        if (((Boolean) AbFilterLabelSolidToggleSettings.LIZ.getValue()).booleanValue() && ((Boolean) AbFilterLabelLaunchCacheSettings.LIZ.getValue()).booleanValue()) {
            if (AbFilterCacheClearBeat.LJ.LIZIZ()) {
                C999303oi.LIZ("clearExpired");
                Set<Map.Entry<String, ?>> setEntrySet = LIZJ().getAll().entrySet();
                ArrayList arrayList = new ArrayList();
                for (Object obj : setEntrySet) {
                    Map.Entry entry = (Map.Entry) obj;
                    if (entry.getKey() != null) {
                        Object key = entry.getKey();
                        Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
                        String str = (String) key;
                        Object value = entry.getValue();
                        if (!AbFilterTimeUtils.LIZLLL(str)) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("needDelete, not valid key=");
                            sb.append(str);
                            C999303oi.LIZ(StringBuilderCache.release(sb));
                        } else {
                            long jLIZIZ = AbFilterTimeUtils.LIZIZ(str);
                            TimeUnit timeUnit = TimeUnit.DAYS;
                            if (jLIZIZ + timeUnit.toMillis(((Number) AbFilterLabelCreateExpiredDaysSettings.LIZ.getValue()).intValue()) < AbFilterTimeUtils.LIZ()) {
                                C19786812Nb c19786812NbLJFF = LJFF(String.valueOf(value));
                                if (c19786812NbLJFF != null && (lLJI = c19786812NbLJFF.LJI()) != null) {
                                    jLongValue = lLJI.longValue();
                                } else {
                                    jLongValue = 0;
                                }
                                long millis = timeUnit.toMillis(((Number) AbFilterLabelReadExpiredDaysSettings.LIZ.getValue()).intValue()) + jLongValue;
                                if (jLongValue == 0 || millis < AbFilterTimeUtils.LIZ()) {
                                }
                            }
                        }
                        arrayList.add(obj);
                    }
                }
                String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, null, null, null, 0, null, AFLambdaS358S0000000_6.get$arr$(272), 31, null);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("realClearExpired, all=");
                sb2.append(setEntrySet.size());
                sb2.append(", clear_count=");
                sb2.append(arrayList.size());
                sb2.append(", dateList=[");
                sb2.append(strJoinToString$default);
                sb2.append(']');
                C999303oi.LIZ(StringBuilderCache.release(sb2));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    LIZJ().erase((String) ((Map.Entry) it.next()).getKey());
                }
                AbFilterCacheClearBeat.LJ.getClass();
                ((C1D5L) AbFilterCacheClearBeat.LJFF.getValue()).trigger();
            } else {
                C999303oi.LIZ("clearExpired, skip");
            }
            C999303oi.LIZ("tryCacheToday");
            if (!LJ()) {
                C999303oi.LIZ("tryCacheToday, skip because env not ready");
                return;
            }
            Date date = new Date(AbFilterTimeUtils.LIZ());
            if (ThreadUtils.isMainThread()) {
                simpleDateFormat = (DateFormat) AbFilterTimeUtils.LIZ.getValue();
            } else {
                simpleDateFormat = new SimpleDateFormat("yyyyMMdd", Locale.CHINA);
            }
            String str2 = simpleDateFormat.format(date);
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            C19786812Nb c19786812NbLIZLLL = LIZLLL(str2);
            if (c19786812NbLIZLLL == null) {
                c19786812NbLIZLLL = new C19786812Nb();
            }
            if (C12NZ.LIZ(c19786812NbLIZLLL)) {
                LIZ(str2, c19786812NbLIZLLL);
                return;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("tryCacheToday, skip because ");
            sb3.append(str2);
            sb3.append(" not change");
            C999303oi.LIZ(StringBuilderCache.release(sb3));
        }
    }

    public static C19786812Nb LIZLLL(String str) {
        String str2 = "";
        String string = LIZJ().getString(str, "");
        if (string != null) {
            str2 = string;
        }
        return LJFF(str2);
    }

    public static C19786812Nb LJFF(String str) {
        if (str.length() > 0) {
            try {
                return (C19786812Nb) GsonUtil.fromJson(str, C19786812Nb.class);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com.ci.ca.abf", "jtra3tlabi", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return null;
            }
        }
        return null;
    }

    public static void LIZ(String str, C19786812Nb c19786812Nb) {
        if (StringsKt__StringsKt.isBlank(str)) {
            C999303oi.LIZ(O.C("cacheDateLabelInfo ", str, ", error, date empty"));
            return;
        }
        try {
            String json = GsonUtil.toJson(c19786812Nb);
            C999303oi.LIZ(O.C("cacheDateLabelInfo ", str, ", ", json));
            LIZJ().storeString(str, json);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com.ci.ca.abf", "cadalabi", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static void LJI(String str, C19786812Nb c19786812Nb, boolean z) {
        long jLongValue;
        boolean zLIZ = C12NZ.LIZ(c19786812Nb);
        long jLIZ = AbFilterTimeUtils.LIZ();
        if (!zLIZ) {
            Long lLJI = c19786812Nb.LJI();
            if (lLJI != null) {
                jLongValue = lLJI.longValue();
            } else {
                jLongValue = 0;
            }
            if (DateUtils.LJI(jLIZ, jLongValue)) {
                return;
            }
        }
        c19786812Nb.LJIILIIL(Long.valueOf(jLIZ));
        if (z) {
            LIZ(str, c19786812Nb);
        }
    }
}
