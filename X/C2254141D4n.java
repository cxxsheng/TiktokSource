package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.statistics.FeedDrawStatistics;
import com.ss.android.ugc.aweme.notice.api.NoticeManager;
import com.ss.android.ugc.aweme.utils.DateUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* renamed from: X.1D4n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2254141D4n implements InterfaceC2253761D3b {
    public static final C2254141D4n LIZ = new C2254141D4n();

    @Override // X.InterfaceC2253761D3b
    public final String LJIILIIL() {
        C2254131D4m.LIZ.getClass();
        return C2254131D4m.LIZJ;
    }

    @Override // X.InterfaceC2253761D3b
    public final Long LJFF() {
        C2254131D4m.LIZ.getClass();
        C1D5A c1d5a = C2254131D4m.LJ;
        if (c1d5a != null) {
            return Long.valueOf(c1d5a.LIZ);
        }
        return null;
    }

    @Override // X.InterfaceC2253761D3b
    public final long LJI() {
        C2254131D4m c2254131D4m = C2254131D4m.LIZ;
        c2254131D4m.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1024200ceN c1024200ceN = C2254131D4m.LJIIZILJ;
        KProperty<?>[] kPropertyArr = C2254131D4m.LIZIZ;
        if (!DateUtils.LJI(c1024200ceN.LIZ(c2254131D4m, kPropertyArr[0]), jCurrentTimeMillis)) {
            C2254131D4m.LJIJ.LIZIZ(c2254131D4m, kPropertyArr[1], 0L);
        }
        return C2254131D4m.LJIJ.LIZ(c2254131D4m, kPropertyArr[1]);
    }

    @Override // X.InterfaceC2253761D3b
    public final void LJII(int i) {
        FeedDrawStatistics.LIZ.LJIIL(i);
    }

    @Override // X.InterfaceC2253761D3b
    public final void LJIIJJI(String str) {
        C2254131D4m.LIZ.getClass();
        C2254131D4m.LIZJ = str;
    }

    @Override // X.InterfaceC2253761D3b
    public final void LJIIIZ(C2253801D3f param) {
        Intrinsics.checkNotNullParameter(param, "param");
        C2254131D4m.LIZ.LJIIIZ(param);
    }

    @Override // X.InterfaceC2253761D3b
    public final void LJIIJ(String toUserId) {
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        C2254131D4m.LIZ.getClass();
        C2254131D4m.LJIIIIZZ(toUserId, "click");
    }

    @Override // X.InterfaceC2253761D3b
    public final void LJIILJJIL(int i) {
        FeedDrawStatistics feedDrawStatistics = FeedDrawStatistics.LIZ;
        FeedDrawStatistics.LJFF(feedDrawStatistics, false, i, 0, 4);
        FeedDrawStatistics.LJIIIIZZ(feedDrawStatistics, false, i, 0, 4);
    }

    /* JADX WARN: Removed duplicated region for block: B:85:0x01ad  */
    @Override // X.InterfaceC2253761D3b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map<java.lang.String, java.lang.String> LJIIIIZZ(X.C2253801D3f r23) {
        /*
            Method dump skipped, instructions count: 807
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2254141D4n.LJIIIIZZ(X.1D3f):java.util.Map");
    }

    @Override // X.InterfaceC2253761D3b
    public final void LJIIL(String exitMethod, String exitPage) {
        Intrinsics.checkNotNullParameter(exitMethod, "exitMethod");
        Intrinsics.checkNotNullParameter(exitPage, "exitPage");
        C2254131D4m.LIZ.getClass();
        C2254131D4m.LJIIJ(exitMethod, exitPage);
    }

    @Override // X.InterfaceC2253761D3b
    public final void LJ(int i, int i2, String logId) {
        String string;
        Intrinsics.checkNotNullParameter(logId, "logId");
        C2254131D4m.LIZ.getClass();
        if (i == 53) {
            C1D4G c1d4g = new C1D4G();
            c1d4g.LIZIZ = "homepage_hot";
            c1d4g.LJI = "dup_disappear";
            c1d4g.LJFF = i2;
            c1d4g.LIZ = "dedup";
            C2254131D4m.LJII(c1d4g);
            Set<String> setLJFF = NoticeManager.LJFF();
            if (setLJFF != null) {
                StringBuilder sb = new StringBuilder();
                for (String str : setLJFF) {
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    sb.append(str);
                }
                if (sb.length() > 0) {
                    sb.deleteCharAt(0);
                }
                string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            } else {
                string = "";
            }
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            eventMapBuilder.appendParam("notice_type", "number_dot");
            eventMapBuilder.appendParam("enter_from", "homepage_hot");
            eventMapBuilder.appendParam("action_type", "dup_disappear");
            eventMapBuilder.appendParam("log_id", logId);
            eventMapBuilder.appendParam("aweme_ids", string);
            eventMapBuilder.appendParam("number_cnt", i2);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_familiar_notice", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.feed.statistics.FamiliarTabStatistics", "com.ss.android.ugc.aweme.feed.statistics.FamiliarTabStatistics", "mobFamiliarDotByRemoveDuplicate", "(IILjava/lang/String;)V", "0");
        }
    }
}
