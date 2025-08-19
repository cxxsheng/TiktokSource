package X;

import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMInternalService;
import com.ss.android.ugc.aweme.im.service.rips.UnreadState;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yO9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1859820yO9 extends C1859790yO6 {
    @Override // X.C1859790yO6
    public final UnreadState LIZ(Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        if (IMInternalService.createIIMInternalServicebyMonsterPlugin(false).isImReduction()) {
            return new UnreadState(0, UnreadState.UnreadStyle.Number, 0, 0);
        }
        return super.LIZ(conversation);
    }
}
