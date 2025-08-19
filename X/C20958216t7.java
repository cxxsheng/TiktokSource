package X;

import com.bytedance.android.livesdk.link.model.ILinkerMessage;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16t7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20958216t7 extends AbstractC20957116sw {
    public final ILinkerMessageBridge LIZJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20958216t7(ILinkerMessage closeMessage) {
        super(12, "CloseEvent");
        Intrinsics.checkNotNullParameter(closeMessage, "closeMessage");
        this.LIZJ = closeMessage;
    }
}
