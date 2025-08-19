package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12vK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19952712vK extends C0ISC {
    public static final C19952712vK LIZIZ = new C19952712vK();
    public static final int LIZJ = 86400000;
    public static final SimpleDateFormat LIZLLL;
    public static final Date LJ;
    public static final String LJFF;
    public static final Map<String, Float> LJI;
    public static boolean LJII;
    public static final C19952812vL LJIIIIZZ;

    @Override // X.C0ISC
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ctrFeature(featureMap=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    static {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        LIZLLL = simpleDateFormat;
        Date date = new Date();
        LJ = date;
        LJFF = simpleDateFormat.format(date);
        LJI = new LinkedHashMap();
        LJIIIIZZ = new C19952812vL();
    }

    public static void LJIIIZ(String event) throws ParseException {
        Intrinsics.checkNotNullParameter(event, "event");
        Date date = new Date();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ctr_today_");
        sb.append(event);
        String key = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(key, "key");
        int iLIZIZ = C199926134f.LIZIZ(key, 0);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("ctr_today_date_");
        sb2.append(event);
        String strLJFF = C199926134f.LJFF(StringBuilderCache.release(sb2));
        if (!Intrinsics.areEqual(strLJFF, "")) {
            try {
                Date date2 = LIZLLL.parse(strLJFF);
                if (date2 != null) {
                    date = date2;
                }
            } catch (ParseException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fea.inf7.ctr", "sefea", "java/text/ParseException", ProfileManager.VERSION);
            }
        }
        if (((int) ((LJ.getTime() - date.getTime()) / LIZJ)) >= 1) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("ctr_today_date_");
            sb3.append(event);
            String strRelease = StringBuilderCache.release(sb3);
            String todayString = LJFF;
            Intrinsics.checkNotNullExpressionValue(todayString, "todayString");
            C199926134f.LJIILIIL(strRelease, todayString);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("ctr_today_");
            sb4.append(event);
            C199926134f.LJIIJJI(StringBuilderCache.release(sb4), 1);
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("ctr_daily_");
            sb5.append(event);
            C199926134f.LJIIJJI(StringBuilderCache.release(sb5), iLIZIZ);
            C0ISY c0isy = new C0ISY(event);
            List<Integer> listLIZ = c0isy.LIZ();
            List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) listLIZ);
            if (listLIZ.size() >= 7) {
                mutableList.remove(0);
                mutableList.add(Integer.valueOf(iLIZIZ));
            } else {
                mutableList.add(Integer.valueOf(iLIZIZ));
            }
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(mutableList, 10));
            Iterator it = mutableList.iterator();
            while (it.hasNext()) {
                arrayList.add(String.valueOf(((Number) it.next()).intValue()));
            }
            String[] strArr = (String[]) arrayList.toArray(new String[0]);
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("ctr_weekly_");
            sb6.append(c0isy.LIZ);
            C199926134f.LJIILJJIL(StringBuilderCache.release(sb6), strArr);
            return;
        }
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("ctr_today_date_");
        sb7.append(event);
        String strRelease2 = StringBuilderCache.release(sb7);
        String todayString2 = LJFF;
        Intrinsics.checkNotNullExpressionValue(todayString2, "todayString");
        C199926134f.LJIILIIL(strRelease2, todayString2);
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append("ctr_today_");
        sb8.append(event);
        C199926134f.LJIIJJI(StringBuilderCache.release(sb8), iLIZIZ + 1);
    }
}
