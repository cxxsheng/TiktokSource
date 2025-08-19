package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImPushInLiveExperiment;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0vas, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1752390vas {
    public static int LIZ;

    public static void LIZ() {
        if (ImPushInLiveExperiment.LIZ()) {
            if (LIZJ() || LIZIZ()) {
                LJ();
            }
        }
    }

    public static boolean LIZIZ() {
        FragmentActivity fragmentActivity;
        Aweme awemeT;
        Activity activityLJ = C1740710vI2.LJ();
        if (activityLJ instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) activityLJ;
        } else {
            fragmentActivity = null;
        }
        if (fragmentActivity == null) {
            return false;
        }
        String localClassName = fragmentActivity.getLocalClassName();
        Intrinsics.checkNotNullExpressionValue(localClassName, "getLocalClassName(...)");
        if (!StringsKt__StringsKt.contains$default((CharSequence) localClassName, (CharSequence) "detail.ui.DetailActivity", false, 2, (Object) null) || (awemeT = PlatformAbility.LIZIZ.getAwemeMain().T(fragmentActivity)) == null || !awemeT.isLive()) {
            return false;
        }
        return true;
    }

    public static boolean LIZJ() {
        Activity activityLJ;
        String localClassName;
        String localClassName2;
        Activity activityLJ2 = C1740710vI2.LJ();
        if ((activityLJ2 == null || (localClassName2 = activityLJ2.getLocalClassName()) == null || !StringsKt__StringsKt.contains$default((CharSequence) localClassName2, (CharSequence) "live.LivePlayActivity", false, 2, (Object) null)) && ((activityLJ = C1740710vI2.LJ()) == null || (localClassName = activityLJ.getLocalClassName()) == null || !StringsKt__StringsKt.contains$default((CharSequence) localClassName, (CharSequence) "live.LivePlayActivityV2", false, 2, (Object) null))) {
            return false;
        }
        return true;
    }

    public static void LJ() {
        if (LIZJ()) {
            IMLog.i("pauseLivePlayController pause");
            PlatformAbility.LIZIZ.getLive().pauseLive();
        } else {
            if (!LIZIZ()) {
                return;
            }
            IMLog.i("HalfChatRoomPauseResumeEvent pause");
            C546020LMv c546020LMv = new C546020LMv();
            c546020LMv.LIZ = Boolean.TRUE;
            EventBusWrapper.post(c546020LMv);
        }
    }

    public static void LJFF() {
        if (LIZJ()) {
            IMLog.i("resumeLivePlayController resume");
            PlatformAbility.LIZIZ.getLive().LIZ();
        } else {
            if (!LIZIZ()) {
                return;
            }
            IMLog.i("HalfChatRoomPauseResumeEvent resume");
            C546020LMv c546020LMv = new C546020LMv();
            c546020LMv.LIZ = Boolean.FALSE;
            EventBusWrapper.post(c546020LMv);
        }
    }

    public static boolean LIZLLL(boolean z) {
        if (ImPushInLiveExperiment.LIZ()) {
            if (LIZJ() || LIZIZ()) {
                if (z) {
                    if (LIZ == 0) {
                        LJ();
                    }
                    LIZ++;
                } else {
                    int i = LIZ - 1;
                    LIZ = i;
                    if (i == 0) {
                        LJFF();
                        return true;
                    }
                }
                return true;
            }
            return false;
        }
        return false;
    }
}
