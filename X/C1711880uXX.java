package X;

import com.ss.android.ugc.aweme.im.sdk.utils.report.IMMobEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uXX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1711880uXX extends IMMobEvent {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1711880uXX(String eventNameStr, String cid, String enterMethod) {
        super(eventNameStr, null, enterMethod, 2);
        Intrinsics.checkNotNullParameter(eventNameStr, "eventNameStr");
        Intrinsics.checkNotNullParameter(cid, "cid");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        LJ(new C1711820uXR(cid));
    }
}
