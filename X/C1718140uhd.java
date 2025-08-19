package X;

import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.utils.report.IMMobEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uhd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public class C1718140uhd extends IMMobEvent {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1718140uhd(SessionInfo sessionInfo, String eventName, String str) {
        super(eventName, "", str);
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        LJ(new C1711890uXY(sessionInfo));
    }
}
