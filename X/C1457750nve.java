package X;

import com.bytedance.android.livesdk.chatroom.event.NormalGiftEndEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nve, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1457750nve extends C1457790nvi<C1458030nw6> {
    public final NormalGiftEndEvent LIZIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1457750nve(NormalGiftEndEvent normalGiftEndEvent, C1458030nw6 message) {
        super(message);
        Intrinsics.checkNotNullParameter(normalGiftEndEvent, "normalGiftEndEvent");
        Intrinsics.checkNotNullParameter(message, "message");
        this.LIZIZ = normalGiftEndEvent;
    }
}
