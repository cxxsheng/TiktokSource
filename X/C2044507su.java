package X;

import bolts.Task;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07su, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2044507su {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final String str, final Aweme aweme, final float f, final String enterMethod) {
        final Float f2 = null;
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        if (str != null && aweme != null) {
            Task.call(new Callable() { // from class: X.0aPs
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    C1007470cDO c1007470cDO = new C1007470cDO();
                    String str2 = str;
                    Aweme aweme2 = aweme;
                    float f3 = f;
                    String str3 = enterMethod;
                    Float f4 = f2;
                    Float f5 = f2;
                    c1007470cDO.LIZLLL("enter_from", str2);
                    c1007470cDO.LIZLLL("group_id", aweme2.getAid());
                    c1007470cDO.LIZJ(aweme2.authorUserId, "author_id");
                    c1007470cDO.LIZLLL("to_status", String.valueOf(f3));
                    c1007470cDO.LIZLLL("enter_method", str3);
                    if (f4 != null && f5 != null) {
                        float fFloatValue = f5.floatValue();
                        c1007470cDO.LIZLLL("long_press_x", String.valueOf(f4.floatValue()));
                        c1007470cDO.LIZLLL("long_press_y", String.valueOf(fFloatValue));
                    }
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("change_speed_mode", c1007470cDO.LIZ, "com.ss.android.ugc.aweme.feed.long_press.play_control_modal.utils.LongPressPlayControlMobHelper", "com.ss.android.ugc.aweme.feed.long_press.play_control_modal.utils.LongPressPlayControlMobHelper$mobChangeSpeedMode$1", "call", "()V", "0");
                    return Unit.INSTANCE;
                }
            }, MobClickHelper.getExecutorService());
        }
    }
}
