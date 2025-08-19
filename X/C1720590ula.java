package X;

import com.xiaomi.mipush.sdk.PushMessageHelper;

/* renamed from: X.0ula, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1720590ula extends C398670FdO {
    public static final C1720590ula LIZIZ = new C1720590ula();

    public static void LIZIZ(String str, String str2, String str3) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI(PushMessageHelper.ERROR_TYPE, str);
        c1849320y7D.LJJIFFI("error_msg", str3);
        c1849320y7D.LJJIFFI("conversation_id", str2);
        C1866710yZG.LJFF("im_group_monitor_exception", c1849320y7D.builder());
    }
}
