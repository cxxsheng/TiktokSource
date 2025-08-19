package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uWn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1711420uWn {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(SessionInfo sessionInfo, String str) {
        Integer numValueOf;
        Integer numValueOf2 = null;
        if (sessionInfo != null && (numValueOf = Integer.valueOf(sessionInfo.getScene())) != null) {
            if (numValueOf.intValue() != 5 && numValueOf.intValue() != 6) {
                if (numValueOf.intValue() == 4 || numValueOf.intValue() == 7) {
                    if (Intrinsics.areEqual(str, "from_online_push")) {
                        if (sessionInfo != null) {
                            sessionInfo.setClickedInteractiveAcb(true);
                        }
                        EventBusWrapper.post(new C1720320ul9("key_refresh_actionbar", null, false, false, new C1720070ukk(true, false, false, 14), false, 46));
                        return;
                    }
                    return;
                }
            } else {
                if (sessionInfo != null) {
                    sessionInfo.setClickedInteractiveAcb(true);
                }
                EventBusWrapper.post(new C1720320ul9("key_refresh_actionbar", null, false, false, new C1720070ukk(true, false, false, 14), false, 46));
                return;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("invalid sessionInof.scene = ");
        if (sessionInfo != null) {
            numValueOf2 = Integer.valueOf(sessionInfo.getScene());
        }
        sb.append(numValueOf2);
        IMLog.LIZJ(StringBuilderCache.release(sb));
    }
}
