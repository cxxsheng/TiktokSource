package com.bytedance.android.livesdk.chatroom.model;

import com.bytedance.android.live.base.model.user.UserIdCompat;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LinkerPrepareInviteContentKt {
    public static final String getFromUserId(LinkerPrepareInviteContent linkerPrepareInviteContent) {
        Intrinsics.checkNotNullParameter(linkerPrepareInviteContent, "<this>");
        return UserIdCompat.Companion.userId(Long.valueOf(linkerPrepareInviteContent.get_fromUserId()), linkerPrepareInviteContent.get_fromOpenId());
    }

    public static final String getToUserId(LinkerPrepareInviteContent linkerPrepareInviteContent) {
        Intrinsics.checkNotNullParameter(linkerPrepareInviteContent, "<this>");
        return UserIdCompat.Companion.userId(Long.valueOf(linkerPrepareInviteContent.get_toUserId()), linkerPrepareInviteContent.get_toOpenId());
    }
}
