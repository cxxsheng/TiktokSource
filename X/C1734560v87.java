package X;

import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.utils.report.IMMobEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v87, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1734560v87 extends IMMobEvent {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1734560v87(SessionInfo sessionInfo) {
        super("chat_more_click", null, null, 6);
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        LJ(new C1711890uXY(sessionInfo));
    }
}
