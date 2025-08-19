package X;

import O.O;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.recuserdialog.RecommendUserDialogExitDaysExperiment;
import com.ss.android.ugc.aweme.recuserdialog.RecommendUserDialogExitSkipCountExperiment;
import com.ss.android.ugc.aweme.recuserdialog.RecommendUserDialogExitSkipSecondsExperiment;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.JvmStatic;

/* renamed from: X.10cj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19327810cj {
    public static final int LIZ = ((Number) RecommendUserDialogExitSkipSecondsExperiment.LIZ.getValue()).intValue() * 1000;
    public static final int LIZIZ = ((Number) RecommendUserDialogExitSkipCountExperiment.LIZ.getValue()).intValue();
    public static final int LIZJ = ((Number) RecommendUserDialogExitDaysExperiment.LIZ.getValue()).intValue();
    public static final C1302540jtJ LIZLLL = C1302540jtJ.LIZ;

    @JvmStatic
    public static final boolean LIZ() {
        if (C163800dF.LIZ) {
            return true;
        }
        String str = C19327910ck.LIZJ;
        C19327910ck c19327910ckLIZ = C19328010cl.LIZ();
        if (System.currentTimeMillis() < c19327910ckLIZ.LIZ.getLong("dialog_last_shown_timestamp", 0L) + TimeUnit.DAYS.toMillis(4L)) {
            C1302540jtJ c1302540jtJ = LIZLLL;
            C1302540jtJ.LIZ("触发展示频控");
            return false;
        }
        C19327910ck c19327910ckLIZ2 = C19328010cl.LIZ();
        if (System.currentTimeMillis() >= c19327910ckLIZ2.LIZ.getLong("dialog_close_without_action_in_times_maximum_timestamp", 0L)) {
            return true;
        }
        String strC = O.C("mob_follow_card_notify_withdraw_date_", c19327910ckLIZ2.LIZIZ.format(new Date(System.currentTimeMillis())));
        if (!c19327910ckLIZ2.LIZ.getBoolean(strC, false)) {
            c19327910ckLIZ2.LIZ.storeBoolean(strC, true);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("follow_card_notify_withdraw", EventMapBuilder.newBuilder().builder(), "com.ss.android.ugc.aweme.recuserdialog.RecommendUserKeva", "com.ss.android.ugc.aweme.recuserdialog.RecommendUserKeva", "mobFollowCardNotifyWithdraw", "()V", "0");
        }
        C1302540jtJ c1302540jtJ2 = LIZLLL;
        C1302540jtJ.LIZ("y次k秒内无任何操作，30天内不展示弹窗");
        return false;
    }
}
