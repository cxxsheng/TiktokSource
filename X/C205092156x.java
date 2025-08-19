package X;

import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.156x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C205092156x {
    @JvmStatic
    public static final void LIZ(String noticeType) {
        Intrinsics.checkNotNullParameter(noticeType, "noticeType");
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("notice_type", noticeType);
        C1866710yZG.LJFF("message_tab_notice", c1849320y7D.builder());
    }

    @JvmStatic
    public static final void LIZIZ(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI(MiPushCommandMessage.KEY_REASON, reason);
        C1866710yZG.LJFF("notice_count_push_to_request_reason", c1849320y7D.builder());
    }
}
