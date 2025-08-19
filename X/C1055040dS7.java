package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dS7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1055040dS7 {
    public static C1055030dS6 LIZ;

    @JvmStatic
    public static final void LIZ(boolean z, int i, Long l) {
        C1055030dS6 c1055030dS6;
        long j;
        String str;
        String str2;
        if (l != null && (c1055030dS6 = LIZ) != null) {
            c1055030dS6.LIZJ = System.currentTimeMillis();
            C1055030dS6 c1055030dS62 = LIZ;
            Intrinsics.checkNotNull(c1055030dS62);
            if (c1055030dS62.LIZJ - c1055030dS62.LIZIZ < 0) {
                return;
            }
            StringBuilder sb = new StringBuilder("KeyboardPageLoadTimer: finishRecord(): duration = ");
            C1055030dS6 c1055030dS63 = LIZ;
            long j2 = -1;
            if (c1055030dS63 != null) {
                j = c1055030dS63.LIZJ - c1055030dS63.LIZIZ;
            } else {
                j = -1;
            }
            sb.append(j);
            C1053000dOp.LJI(sb.toString());
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            C1055030dS6 c1055030dS64 = LIZ;
            if (c1055030dS64 != null) {
                str = c1055030dS64.LIZ;
            } else {
                str = null;
            }
            eventMapBuilderNewBuilder.appendParam("enter_from", str);
            C1055030dS6 c1055030dS65 = LIZ;
            if (c1055030dS65 != null) {
                j2 = c1055030dS65.LIZJ - c1055030dS65.LIZIZ;
            }
            eventMapBuilderNewBuilder.appendParam("duration", j2);
            eventMapBuilderNewBuilder.appendParam("is_first_load", Boolean.valueOf(z));
            C1055030dS6 c1055030dS66 = LIZ;
            if (c1055030dS66 != null) {
                str2 = c1055030dS66.LIZLLL;
            } else {
                str2 = null;
            }
            eventMapBuilderNewBuilder.appendParam("comment_bravo_scene", str2);
            eventMapBuilderNewBuilder.appendParam("mode", i);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("keyboard_open_duration", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.util.KeyboardDialogLoadTimer", "com.ss.android.ugc.aweme.comment.util.KeyboardDialogLoadTimer", "finishRecord", "(Ljava/lang/Long;IZ)V", ProfileManager.VERSION);
            LIZ = null;
        }
    }
}
