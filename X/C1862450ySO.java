package X;

import com.im.platform.PlatformAbility;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ySO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1862450ySO {
    public static String LIZ;
    public static Integer LIZIZ;

    public static int LIZ() {
        C1861990yRe.LJFF().getClass();
        return PlatformAbility.LIZIZ.getAwemeNotice().LJJII("IMSessionUnreadManager#getMainTabUnreadCountTotal");
    }

    public static void LIZIZ(int i, String enterMethod, String clickType) {
        int iLIZ;
        String str;
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        if (i == 0) {
            iLIZ = C1861990yRe.LJFF().LIZLLL();
            str = "service_tab";
        } else {
            iLIZ = LIZ();
            str = "chat_tab";
        }
        if (!PlatformAbility.LIZIZ.getBizSessionLegou().LJIILL()) {
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("tab_name", str);
            c1849320y7D.LJJIFFI("enter_method", enterMethod);
            if (iLIZ > 0) {
                c1849320y7D.LJJIFFI("notice_type", "number_dot");
            } else if (Intrinsics.areEqual(str, "service_tab") && C1862040yRj.LIZ) {
                c1849320y7D.LJJIFFI("notice_type", "yellow_dot");
            }
            c1849320y7D.LJJIFFI("show_cnt", String.valueOf(iLIZ));
            c1849320y7D.LJJIFFI("click_type", clickType);
            C1866710yZG.LJFF("enter_message_tab", c1849320y7D.builder());
        }
    }
}
