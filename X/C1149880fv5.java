package X;

import com.ss.android.ugc.aweme.follow.innerpush.FollowInnerPushContent;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;

/* renamed from: X.0fv5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1149880fv5 {
    public static void LIZ(InnerPushMessage innerPushMessage, FollowInnerPushContent followInnerPushContent) {
        followInnerPushContent.setTitle(innerPushMessage.getTitle());
        followInnerPushContent.setText(innerPushMessage.getText());
        followInnerPushContent.setAvatarUrl(innerPushMessage.getImageUrl());
        followInnerPushContent.setSchema(innerPushMessage.getOpenUrl());
        followInnerPushContent.setBusinessType(innerPushMessage.getBusinessType());
        followInnerPushContent.setPushMessage(innerPushMessage);
    }
}
