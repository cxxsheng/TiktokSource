package X;

import com.bytedance.im.core.model.Message;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mjq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C581030Mjq {
    public static final boolean LIZ(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        return SetsKt__SetsJVMKt.setOf(30).contains(Integer.valueOf(message.getMsgType()));
    }
}
