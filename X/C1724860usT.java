package X;

import com.bytedance.im.core.client.IMEnum;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0usT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1724860usT {
    public static C1724890usW LIZ(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        return new C1724890usW(IMEnum.ConversationType.GROUP_CHAT, conversationId, 2);
    }

    public static C1724890usW LIZIZ(String secUid) {
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        return new C1724890usW(IMEnum.ConversationType.SINGLE_CHAT, secUid, 2);
    }
}
