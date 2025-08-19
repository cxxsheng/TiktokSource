package X;

import com.ss.android.ugc.aweme.im.sdk.utils.report.IMMobEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uYE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1712310uYE extends IMMobEvent {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1712310uYE(String eventName, String cid, String enterFrom) {
        super(eventName, enterFrom, "user_click");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(cid, "cid");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        LJ(C1754270vdu.LIZIZ().LJFF(cid));
    }
}
