package X;

import com.bytedance.android.livesdk.link.model.ILinkReplyResult;
import com.bytedance.android.livesdk.link.model.bridge.ILinkReplyResultBridge;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16t1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20957616t1 extends AbstractC20957116sw {
    public final C20987116xm LIZJ;
    public final ILinkReplyResultBridge LIZLLL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20957616t1(C20987116xm replyParams, ILinkReplyResult iLinkReplyResult) {
        super(5, "ReplyResultEvent");
        Intrinsics.checkNotNullParameter(replyParams, "replyParams");
        this.LIZJ = replyParams;
        this.LIZLLL = iLinkReplyResult;
    }
}
