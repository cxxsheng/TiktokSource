package X;

import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.popviewmanager.PopViewManagerDelegate;
import com.ss.android.ugc.aweme.main.MainPopViewTrigger;
import com.ss.android.ugc.aweme.main.manager.AppForegroundTrigger;
import com.ss.android.ugc.aweme.main.manager.EnterHomeTrigger;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f4g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1117390f4g {
    @JvmStatic
    public static boolean LIZ() {
        EnterHomeTrigger trigger = EnterHomeTrigger.LIZ;
        if (!PopViewManager.LJIIIZ(trigger)) {
            Intrinsics.checkNotNullParameter(trigger, "trigger");
            if (PopViewManagerDelegate.LJII(trigger).isEmpty()) {
                MainPopViewTrigger trigger2 = MainPopViewTrigger.LIZ;
                if (!PopViewManager.LJIIIZ(trigger2)) {
                    Intrinsics.checkNotNullParameter(trigger2, "trigger");
                    if (PopViewManagerDelegate.LJII(trigger2).isEmpty()) {
                        AppForegroundTrigger trigger3 = AppForegroundTrigger.LIZ;
                        if (!PopViewManager.LJIIIZ(trigger3)) {
                            Intrinsics.checkNotNullParameter(trigger3, "trigger");
                            if (PopViewManagerDelegate.LJII(trigger3).isEmpty()) {
                                return false;
                            }
                            return true;
                        }
                        return true;
                    }
                    return true;
                }
                return true;
            }
            return true;
        }
        return true;
    }
}
