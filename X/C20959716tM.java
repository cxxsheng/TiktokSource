package X;

import com.bytedance.android.livesdk.link.model.ILinkerMessage;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16tM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20959716tM extends AbstractC20957116sw {
    public final ILinkerMessageBridge LIZJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20959716tM(ILinkerMessage permitMessage) {
        super(9, "PermitMessageEvent");
        Intrinsics.checkNotNullParameter(permitMessage, "permitMessage");
        this.LIZJ = permitMessage;
    }
}
