package com.bytedance.android.livesdk.chatroom.model.interact;

import com.bytedance.android.live.base.model.user.UserIdCompat;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class IThemedCompetitionSettingKt {
    public static final List<String> getJudgesUserIdList(IThemedCompetitionSetting iThemedCompetitionSetting) {
        Intrinsics.checkNotNullParameter(iThemedCompetitionSetting, "<this>");
        return UserIdCompat.Companion.userIds(iThemedCompetitionSetting.getJudgesAwemeIdList(), iThemedCompetitionSetting.getJudgesOpenIdList());
    }
}
