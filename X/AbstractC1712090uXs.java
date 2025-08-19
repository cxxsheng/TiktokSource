package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.utils.report.IMMobEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uXs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public abstract class AbstractC1712090uXs extends IMMobEvent {
    public final Message LJI;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1712090uXs(String eventName, String str, SessionInfo sessionInfo, Message msg) {
        super(eventName, "", str);
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.LJI = msg;
        LJ(new C1711890uXY(sessionInfo));
        LJ(new C1712080uXr(msg));
    }
}
