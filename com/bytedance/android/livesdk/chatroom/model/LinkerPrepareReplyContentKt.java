package com.bytedance.android.livesdk.chatroom.model;

import com.bytedance.android.live.base.model.user.UserIdCompat;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LinkerPrepareReplyContentKt {
    public static final String getFromUserId(LinkerPrepareReplyContent linkerPrepareReplyContent) {
        Intrinsics.checkNotNullParameter(linkerPrepareReplyContent, "<this>");
        return UserIdCompat.Companion.userId(Long.valueOf(linkerPrepareReplyContent.get_fromUserId()), linkerPrepareReplyContent.get_fromOpenId());
    }

    public static final String getToUserId(LinkerPrepareReplyContent linkerPrepareReplyContent) {
        Intrinsics.checkNotNullParameter(linkerPrepareReplyContent, "<this>");
        return UserIdCompat.Companion.userId(Long.valueOf(linkerPrepareReplyContent.get_toUserId()), linkerPrepareReplyContent.get_toOpenId());
    }
}
