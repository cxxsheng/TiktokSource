package com.bytedance.android.livesdk.chatroom.model;

import com.bytedance.android.live.base.model.user.UserIdCompat;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class LinkerConfirmUnsilenceContentKt {
    public static final String getFromUserId(LinkerConfirmUnsilenceContent linkerConfirmUnsilenceContent) {
        Intrinsics.checkNotNullParameter(linkerConfirmUnsilenceContent, "<this>");
        return UserIdCompat.Companion.userId(Long.valueOf(linkerConfirmUnsilenceContent.get_fromUserId()), linkerConfirmUnsilenceContent.get_fromOpenId());
    }
}
