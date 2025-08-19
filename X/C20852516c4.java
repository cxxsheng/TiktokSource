package X;

import android.os.Bundle;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.aidouble.AIDoubleTopicDialog;
import com.ss.android.ugc.aweme.im.sdk.model.AIDoubleTopicResponse;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16c4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20852516c4 {
    public static AIDoubleTopicDialog LIZ(int i, Conversation conversation, IMUser botUser, AIDoubleTopicResponse themeResponse) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        Intrinsics.checkNotNullParameter(botUser, "botUser");
        Intrinsics.checkNotNullParameter(themeResponse, "themeResponse");
        AIDoubleTopicDialog aIDoubleTopicDialog = new AIDoubleTopicDialog();
        Bundle bundle = new Bundle();
        bundle.putSerializable("key_conversation", conversation);
        bundle.putSerializable("key_bot_user", botUser);
        bundle.putInt("key_mode", i);
        bundle.putSerializable("key_topics_response", themeResponse);
        aIDoubleTopicDialog.setArguments(bundle);
        return aIDoubleTopicDialog;
    }
}
