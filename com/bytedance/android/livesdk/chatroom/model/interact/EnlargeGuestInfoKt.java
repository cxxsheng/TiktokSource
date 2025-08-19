package com.bytedance.android.livesdk.chatroom.model.interact;

import com.bytedance.android.live.base.model.user.UserIdCompat;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class EnlargeGuestInfoKt {
    public static final List<String> getEnlargedUserIdList(EnlargeGuestInfo enlargeGuestInfo) {
        Intrinsics.checkNotNullParameter(enlargeGuestInfo, "<this>");
        return UserIdCompat.Companion.userIds(enlargeGuestInfo.get_enlargedUserIdList(), enlargeGuestInfo.get_enlargedOpenIdList());
    }
}
