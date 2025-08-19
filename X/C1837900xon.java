package X;

import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xon, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1837900xon extends AbstractC1837910xoo {
    public static final C1837900xon LIZIZ = new C1837900xon();

    public final void LIZ(String conversationId, IRequestListener<Conversation> callback) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C20433614qh.LJIIIZ().q1(conversationId, true, callback);
    }

    public final void LIZIZ(String conversationId, IRequestListener<Conversation> callback) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C20433614qh.LJIIIZ().q1(conversationId, false, callback);
    }
}
