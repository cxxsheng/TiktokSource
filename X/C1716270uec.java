package X;

import android.content.Context;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.InfoOtherResponse;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uec, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1716270uec extends C09DI {
    public final InfoOtherResponse LIZIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1716270uec(InfoOtherResponse infoOtherResponse, Conversation conversation, Context context, SessionInfo currentSessionInfo) {
        super(context, currentSessionInfo);
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(currentSessionInfo, "currentSessionInfo");
        this.LIZIZ = infoOtherResponse;
    }
}
