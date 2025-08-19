package X;

import com.bytedance.crash.Ensure;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;

/* renamed from: X.0uxZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1728020uxZ {
    public static int LIZ;
    public static RunnableC1728040uxb LIZIZ;

    public static void LIZ(boolean z, SessionInfo sessionInfo) {
        Integer numValueOf;
        String previousPage;
        String secondPreviousPage;
        Integer numValueOf2;
        String enterFromForMob;
        String enterMethodForMob;
        String str;
        Integer numValueOf3;
        String previousPage2;
        String secondPreviousPage2;
        Integer numValueOf4;
        String enterFromForMob2;
        if (LIZ > 1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ChatFragmentCreateLogHelper RipsChatRoomFragment has more than 1 instance, count  = ");
            sb.append(LIZ);
            sb.append(", enterFrom = ");
            String enterMethodForMob2 = null;
            if (sessionInfo != null) {
                numValueOf = Integer.valueOf(sessionInfo.getEnterFrom());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            sb.append(", previousPage = ");
            if (sessionInfo != null) {
                previousPage = sessionInfo.getPreviousPage();
            } else {
                previousPage = null;
            }
            sb.append(previousPage);
            sb.append(", secondPreviousPage = ");
            if (sessionInfo != null) {
                secondPreviousPage = sessionInfo.getSecondPreviousPage();
            } else {
                secondPreviousPage = null;
            }
            sb.append(secondPreviousPage);
            sb.append(", scene = ");
            if (sessionInfo != null) {
                numValueOf2 = Integer.valueOf(sessionInfo.getScene());
            } else {
                numValueOf2 = null;
            }
            sb.append(numValueOf2);
            sb.append(", enterFromForMob = ");
            if (sessionInfo != null) {
                enterFromForMob = sessionInfo.getEnterFromForMob();
            } else {
                enterFromForMob = null;
            }
            sb.append(enterFromForMob);
            sb.append(", enterMethodForMob = ");
            if (sessionInfo != null) {
                enterMethodForMob = sessionInfo.getEnterMethodForMob();
            } else {
                enterMethodForMob = null;
            }
            sb.append(enterMethodForMob);
            sb.append("isStrictMode = ");
            sb.append(z);
            Ensure.ensureNotReachHere(new IllegalStateException(StringBuilderCache.release(sb)));
            if (z) {
                str = "chat_fragment_multi_strict_create";
            } else {
                str = "chat_fragment_multi_create";
            }
            InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
            if (sessionInfo != null) {
                numValueOf3 = Integer.valueOf(sessionInfo.getEnterFrom());
            } else {
                numValueOf3 = null;
            }
            C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
            c1849320y7D.LJI(numValueOf3, "enterFrom");
            if (sessionInfo != null) {
                previousPage2 = sessionInfo.getPreviousPage();
            } else {
                previousPage2 = null;
            }
            c1849320y7D.LJJIFFI("previousPage", previousPage2);
            if (sessionInfo != null) {
                secondPreviousPage2 = sessionInfo.getSecondPreviousPage();
            } else {
                secondPreviousPage2 = null;
            }
            c1849320y7D.LJJIFFI("secondPreviousPage", secondPreviousPage2);
            if (sessionInfo != null) {
                numValueOf4 = Integer.valueOf(sessionInfo.getScene());
            } else {
                numValueOf4 = null;
            }
            c1849320y7D.LJI(numValueOf4, Scene.SCENE_SERVICE);
            if (sessionInfo != null) {
                enterFromForMob2 = sessionInfo.getEnterFromForMob();
            } else {
                enterFromForMob2 = null;
            }
            c1849320y7D.LJJIFFI("enterFromForMob", enterFromForMob2);
            if (sessionInfo != null) {
                enterMethodForMob2 = sessionInfo.getEnterMethodForMob();
            }
            c1849320y7D.LJJIFFI("enterMethodForMob", enterMethodForMob2);
            c1849320y7D.LJIL(LIZ, "instanceCount");
            C1866710yZG.LJFF(str, c1849320y7D.builder());
        }
    }
}
