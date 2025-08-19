package com.bytedance.android.live.base.model.message;

import com.bytedance.android.live.base.model.data.activityemoji.ActivityEmojiGroup;
import com.bytedance.android.live.base.model.data.activityemoji.EffectiveActivityEmojiGroup;
import com.bytedance.android.live.base.model.data.activityemoji.IActivityEmoji;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.utils.TimeUtil;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class IActivityEmojiGroupsMessageKt {
    public static final EffectiveActivityEmojiGroup selectUseActivityEmojiGroup(IActivityEmojiGroupsMessage iActivityEmojiGroupsMessage) {
        List<EffectiveActivityEmojiGroup> activityEmojiGroups;
        ActivityEmojiGroup emojiGroup;
        List<IActivityEmoji> activityEmojiList;
        long id;
        EffectiveActivityEmojiGroup effectiveActivityEmojiGroup = null;
        if (iActivityEmojiGroupsMessage != null && (activityEmojiGroups = iActivityEmojiGroupsMessage.getActivityEmojiGroups()) != null) {
            long jLIZJ = TimeUtil.LIZJ() / 1000;
            ArrayList arrayList = new ArrayList();
            for (Object obj : activityEmojiGroups) {
                EffectiveActivityEmojiGroup effectiveActivityEmojiGroup2 = (EffectiveActivityEmojiGroup) obj;
                if (effectiveActivityEmojiGroup2 != null) {
                    long startTime = effectiveActivityEmojiGroup2.getStartTime();
                    if (jLIZJ < effectiveActivityEmojiGroup2.getEndTime() && startTime <= jLIZJ) {
                        arrayList.add(obj);
                    }
                }
            }
            effectiveActivityEmojiGroup = (EffectiveActivityEmojiGroup) CollectionsKt___CollectionsKt.maxWithOrNull(arrayList, new Comparator() { // from class: X.0AHO
                @Override // java.util.Comparator
                public final int compare(Object obj2, Object obj3) {
                    return Intrinsics.compare(((EffectiveActivityEmojiGroup) obj2).getStartTime(), ((EffectiveActivityEmojiGroup) obj3).getStartTime());
                }
            });
            if (effectiveActivityEmojiGroup != null && new SettingKey<Boolean>() { // from class: X.07zE
                {
                    Boolean bool = Boolean.TRUE;
                }
            }.getValue().booleanValue() && (emojiGroup = effectiveActivityEmojiGroup.getEmojiGroup()) != null && (activityEmojiList = emojiGroup.getActivityEmojiList()) != null && (true ^ activityEmojiList.isEmpty())) {
                int size = activityEmojiList.size();
                for (int i = 0; i < size; i++) {
                    IActivityEmoji iActivityEmoji = activityEmojiList.get(i);
                    ActivityEmojiGroup emojiGroup2 = effectiveActivityEmojiGroup.getEmojiGroup();
                    if (emojiGroup2 != null) {
                        id = emojiGroup2.getId();
                    } else {
                        id = 0;
                    }
                    iActivityEmoji.setActivityEmojiGroupId(id);
                }
            }
        }
        return effectiveActivityEmojiGroup;
    }
}
