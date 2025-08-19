package X;

import com.bytedance.android.livesdk.link.model.ILinkerMessage;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16t8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20958316t8 extends AbstractC20957116sw {
    public final ILinkerMessageBridge LIZJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20958316t8(ILinkerMessage inviteMessage) {
        super(2, "InviteMessageEvent");
        Intrinsics.checkNotNullParameter(inviteMessage, "inviteMessage");
        this.LIZJ = inviteMessage;
    }
}
