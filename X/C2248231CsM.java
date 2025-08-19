package X;

import bolts.Continuation;
import bolts.Task;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.AwemeNoticeIssueFixSetting;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;

/* renamed from: X.1CsM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2248231CsM {
    public static long LIZIZ;
    public static long LIZLLL;
    public static String LJFF;
    public static long LJII;
    public static long LJIIIZ;
    public static String LJIIJJI;
    public static long LJIILIIL;
    public static String LJIILL;
    public static int LJIIZILJ;
    public static int LJIJI;
    public static boolean LIZ = true;
    public static boolean LIZJ = true;
    public static boolean LJ = true;
    public static boolean LJI = true;
    public static boolean LJIIIIZZ = true;
    public static boolean LJIIJ = true;
    public static boolean LJIIL = true;
    public static boolean LJIILJJIL = true;
    public static boolean LJIILLIIL = true;
    public static boolean LJIJ = true;
    public static boolean LJIJJ = true;
    public static int LJIJJLI = 1;
    public static boolean LJIL = true;
    public static long LJJ = -1;
    public static int LJJI = -1;

    public static void LIZLLL(long j) {
        if (LJI) {
            LJII = j;
            LJI = false;
        }
    }

    public static void LJ(String str) {
        if (LJIIJ) {
            LJIIJJI = str;
            LJIIJ = false;
        }
    }

    public static void LJFF(String str) {
        if (LJ) {
            LJFF = str;
            LJ = false;
        }
    }

    @JvmStatic
    public static final void LIZ(long j) {
        if (!LJIL || !C193300i0.LIZ || LJIIZILJ <= 0) {
            return;
        }
        if (AwemeNoticeIssueFixSetting.LIZIZ() && j > 0 && LJJ - j > 2000) {
            IMLog2.LJIIJ(IMModuleTag.UNREAD, "unmob due to opId", null);
            return;
        }
        if (AwemeNoticeIssueFixSetting.LIZJ() && LIZIZ <= 0) {
            LJIL = false;
            IMLog2.LJIIJ(IMModuleTag.UNREAD, "unmob due to initTime", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (LJIIL) {
            LJIILIIL = jCurrentTimeMillis;
            LJIIL = false;
        }
        LJIL = false;
        Task.delay(1000L).continueWith((Continuation<Void, TContinuationResult>) new Continuation() { // from class: X.1CsN
            @Override // bolts.Continuation
            public final Object then(Task task) {
                long j2 = C2248231CsM.LJIILIIL;
                long j3 = C2248231CsM.LIZIZ;
                long j4 = j2 - j3;
                PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                long jLIZIZ = j3 - platformAbility.getBootLog().LIZIZ();
                long j5 = C2248231CsM.LIZLLL;
                long j6 = j5 - C2248231CsM.LIZIZ;
                long j7 = C2248231CsM.LJII;
                long j8 = j7 - j5;
                long j9 = C2248231CsM.LJIIIZ;
                long j10 = j9 - j7;
                long j11 = C2248231CsM.LJIILIIL;
                long j12 = j11 - j9;
                long j13 = j11 - j5;
                long jLIZIZ2 = j11 - platformAbility.getBootLog().LIZIZ();
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("duration", j4);
                eventMapBuilderNewBuilder.appendParam("pre_init_duration", jLIZIZ);
                eventMapBuilderNewBuilder.appendParam("init_duration", j6);
                eventMapBuilderNewBuilder.appendParam("init_from", C2248231CsM.LJFF);
                eventMapBuilderNewBuilder.appendParam("data_before_duration", j8);
                eventMapBuilderNewBuilder.appendParam("data_duration", j10);
                eventMapBuilderNewBuilder.appendParam("data_from", C2248231CsM.LJIIJJI);
                eventMapBuilderNewBuilder.appendParam("main_frastructure_duration", j12);
                eventMapBuilderNewBuilder.appendParam("main_frastructure_from", C2248231CsM.LJIILL);
                eventMapBuilderNewBuilder.appendParam("init_first_show", j13);
                eventMapBuilderNewBuilder.appendParam("first_frame_show", jLIZIZ2);
                eventMapBuilderNewBuilder.appendParam("count", C2248231CsM.LJIIZILJ);
                eventMapBuilderNewBuilder.appendParam("pre_count", C2248231CsM.LJIJI);
                eventMapBuilderNewBuilder.appendParam("is_cache", C2248231CsM.LJIJJLI);
                eventMapBuilderNewBuilder.appendParam("source", C2248231CsM.LJJI);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("im_tab_unread_first_time_event", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.component.MessageTabDotFirstTimer", "com.ss.android.ugc.aweme.im.component.MessageTabDotFirstTimer", "mob", "()V", "0");
                return Unit.INSTANCE;
            }
        }, MobClickHelper.getExecutorService());
    }

    public static void LIZIZ(int i, int i2, int i3, long j) {
        if (!LJIL) {
            return;
        }
        if (i <= 0) {
            if (i3 == 1) {
                LJIL = false;
                return;
            }
            return;
        }
        if (AwemeNoticeIssueFixSetting.LIZIZ()) {
            LJJ = j;
            LJJI = i3;
        }
        if (i3 != -1001 && LJIJJ) {
            LJIJJLI = 0;
            LJIJJ = false;
        }
        if (LJIJ) {
            LJIJI = i2;
            LJIJ = false;
        }
        if (LJIILLIIL) {
            LJIIZILJ = i;
            LJIILLIIL = false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (LJIIIIZZ) {
            LJIIIZ = jCurrentTimeMillis;
            LJIIIIZZ = false;
        }
        if (LJIILJJIL) {
            LJIILL = "async";
            LJIILJJIL = false;
        }
    }
}
