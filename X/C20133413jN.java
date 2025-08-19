package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.listen.v2.viewmodel.ListenAwemeFragmentVM;
import kotlin.TuplesKt;

/* renamed from: X.13jN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20133413jN {
    public static long LIZ = -1;
    public static long LIZIZ = -1;
    public static long LIZJ = -1;
    public static ListenAwemeFragmentVM LIZLLL;

    public static void LIZ(long j) {
        boolean z;
        int iLIZIZ;
        Aweme aweme;
        String aid;
        if (LIZJ != -1 && j != -1) {
            return;
        }
        LIZJ = j;
        ListenAwemeFragmentVM listenAwemeFragmentVM = LIZLLL;
        if (listenAwemeFragmentVM != null && listenAwemeFragmentVM.a.o > 0 && j != -1 && 1 != 0) {
            long j2 = listenAwemeFragmentVM.a.o;
            EventMapBuilder eventMapBuilderLJIIIZ = C20139813kP.LJIIIZ(listenAwemeFragmentVM, null);
            eventMapBuilderLJIIIZ.appendParam("first_draw_cost", LIZ - j2);
            eventMapBuilderLJIIIZ.appendParam("first_page_cost", LIZIZ - j2);
            eventMapBuilderLJIIIZ.appendParam("first_frame_cost", LIZJ - j2);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("listen_aweme_boot_detail", eventMapBuilderLJIIIZ.builder(), "com.ss.android.ugc.aweme.listen.v2.mob.MobKt", "com.ss.android.ugc.aweme.listen.v2.mob.MobKt", "listenAwemeBootEvent", "(Lcom/ss/android/ugc/aweme/listen/v2/viewmodel/ListenAwemeFragmentVM;)V", ProfileManager.VERSION);
            String str = listenAwemeFragmentVM.e;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            String str3 = listenAwemeFragmentVM.a.s;
            if (str3 == null) {
                str3 = "";
            }
            C20140813kZ c20140813kZYk1 = listenAwemeFragmentVM.Yk1();
            if (c20140813kZYk1 != null && (aweme = c20140813kZYk1.getAweme()) != null && (aid = aweme.getAid()) != null) {
                str2 = aid;
            }
            long j3 = LIZJ - listenAwemeFragmentVM.a.o;
            C20140813kZ c20140813kZYk12 = listenAwemeFragmentVM.Yk1();
            if (c20140813kZYk12 != null && c20140813kZYk12.modelType() == 1) {
                z = true;
            } else {
                z = false;
            }
            int iLIZLLL = C20049013Px.LIZLLL();
            NetworkUtils.NetworkType networkTypeFast = NetworkUtils.getNetworkTypeFast(AppContextManager.INSTANCE.getApplicationContext());
            if (C459970Hu4.LIZIZ() != null) {
                iLIZIZ = C459970Hu4.LIZIZ();
            } else {
                iLIZIZ = -1;
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("listen_feed_first_enter_finish", C0IVB.LIZIZ(TuplesKt.to("previous_page", str3), TuplesKt.to("enter_from", str), TuplesKt.to("group_id", str2), TuplesKt.to("duration", Long.valueOf(j3)), TuplesKt.to("is_background_mode", C0IVB.LIZ()), TuplesKt.to("internet_speed", Integer.valueOf(iLIZLLL)), TuplesKt.to("access", networkTypeFast), TuplesKt.to("cpu_rate", iLIZIZ), TuplesKt.to("is_extend_style", C427220GiL.LIZ(z))), "com.ss.android.ugc.aweme.listen.track.EventTracker", "com.ss.android.ugc.aweme.listen.track.EventTracker", "reportFirstEnterFinish", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JZ)V", "0");
        }
    }
}
