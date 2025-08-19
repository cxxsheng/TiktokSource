package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VWL, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VWL {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(C0VWQ param) {
        Intrinsics.checkNotNullParameter(param, "param");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("login_guide_method", param.LIZ);
        eventMapBuilderNewBuilder.appendParam("period_ord", param.LIZIZ);
        eventMapBuilderNewBuilder.appendParam("period_len", param.LJFF);
        eventMapBuilderNewBuilder.appendParam("period_show_cnt", param.LIZJ);
        eventMapBuilderNewBuilder.appendParam("period_show_limit", param.LIZLLL);
        eventMapBuilderNewBuilder.appendParam("hist_show_cnt", param.LJ);
        eventMapBuilderNewBuilder.appendParam("params_for_special", "uc_login");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("login_guide_freq_stat", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.account.business.popview.AccountPopviewMobUtils", "com.ss.android.ugc.aweme.account.business.popview.AccountPopviewMobUtils", "mobLoginGuideFreqStat", "(Lcom/ss/android/ugc/aweme/account/model/LoginGuideFreqStatParam;)V", "0");
    }

    public static void LIZIZ(C0VWN param, String str) {
        Intrinsics.checkNotNullParameter(param, "param");
        String str2 = param.LIZ;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", param.LIZIZ);
        eventMapBuilderNewBuilder.appendParam("enter_method", param.LIZJ);
        eventMapBuilderNewBuilder.appendParam("period_ord", param.LIZLLL);
        eventMapBuilderNewBuilder.appendParam("period_len", param.LJII);
        eventMapBuilderNewBuilder.appendParam("period_show_cnt", param.LJ);
        eventMapBuilderNewBuilder.appendParam("period_show_limit", param.LJFF);
        eventMapBuilderNewBuilder.appendParam("hist_show_cnt", param.LJI);
        eventMapBuilderNewBuilder.appendParam("params_for_special", "uc_login");
        if (Intrinsics.areEqual(param.LIZ, "login_notify_secondary_click")) {
            eventMapBuilderNewBuilder.appendParam("button_group", str);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str2, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.account.business.popview.AccountPopviewMobUtils", "com.ss.android.ugc.aweme.account.business.popview.AccountPopviewMobUtils", "mobLogoutDetain", "(Lcom/ss/android/ugc/aweme/account/business/popview/LogoutDetainMobParams;Ljava/lang/String;)V", "0");
    }
}
