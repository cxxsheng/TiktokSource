package X;

import com.bytedance.ies.im.core.client.MessageModelImpl;
import com.bytedance.ies.im.core.core.GlobalMsgObserver;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KnQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C532290KnQ {
    @JvmStatic
    public static void LIZIZ() {
        C1730040v0p.LIZ.getClass();
        GlobalMsgObserver globalMsgObserver = GlobalMsgObserver.a;
    }

    @JvmStatic
    public static MessageModelImpl LIZ(String conversationId, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        C1730040v0p.LIZ.getClass();
        return new MessageModelImpl(conversationId, z, z2);
    }
}
