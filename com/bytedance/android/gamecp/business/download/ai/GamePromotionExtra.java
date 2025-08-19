package com.bytedance.android.gamecp.business.download.ai;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class GamePromotionExtra {

    @SerializedName("pop_up_guide_bubble")
    public final String popGuideBubble;

    @SerializedName("ai_intro_status")
    public final AiIntroStatus statusList;

    public final GamePromotionExtra copy(AiIntroStatus aiIntroStatus, String str) {
        return new GamePromotionExtra(aiIntroStatus, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GamePromotionExtra)) {
            return false;
        }
        GamePromotionExtra gamePromotionExtra = (GamePromotionExtra) obj;
        return Intrinsics.areEqual(this.statusList, gamePromotionExtra.statusList) && Intrinsics.areEqual(this.popGuideBubble, gamePromotionExtra.popGuideBubble);
    }

    public int hashCode() {
        AiIntroStatus aiIntroStatus = this.statusList;
        int iHashCode = (aiIntroStatus == null ? 0 : aiIntroStatus.hashCode()) * 31;
        String str = this.popGuideBubble;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GamePromotionExtra(statusList=");
        sb.append(this.statusList);
        sb.append(", popGuideBubble=");
        sb.append(this.popGuideBubble);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getPopGuideBubble() {
        return this.popGuideBubble;
    }

    public final AiIntroStatus getStatusList() {
        return this.statusList;
    }

    public GamePromotionExtra() {
        this(null, "0");
    }

    public final boolean canPopGuideBubble() {
        return Intrinsics.areEqual(this.popGuideBubble, ProfileManager.VERSION);
    }

    public GamePromotionExtra(AiIntroStatus aiIntroStatus, String str) {
        this.statusList = aiIntroStatus;
        this.popGuideBubble = str;
    }
}
