package X;

import com.bytedance.android.livesdk.link.model.ILinkInviteResult;
import com.bytedance.android.livesdk.link.model.bridge.ILinkInviteResultBridge;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16t0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20957516t0 extends AbstractC20957116sw {
    public final C20986916xk LIZJ;
    public final ILinkInviteResultBridge LIZLLL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20957516t0(C20986916xk params, ILinkInviteResult inviteResult) {
        super(1, "InviteRequestEvent");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(inviteResult, "inviteResult");
        this.LIZJ = params;
        this.LIZLLL = inviteResult;
    }
}
