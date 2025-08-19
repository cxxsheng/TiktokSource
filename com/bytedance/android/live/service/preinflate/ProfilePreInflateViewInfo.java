package com.bytedance.android.live.service.preinflate;

import X.C955120aqx;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.view.MotionEventCompat;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.ss.android.ugc.aweme.R;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes16.dex */
public final class ProfilePreInflateViewInfo {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ProfilePreInflateViewInfo[] $VALUES;
    public static final ProfilePreInflateViewInfo TTLIVE_PROFILE_ANNOUNCE;
    public static final ProfilePreInflateViewInfo TTLIVE_PROFILE_BUTTON;
    public static final ProfilePreInflateViewInfo TTLIVE_PROFILE_DRESS_PREVIEW;
    public static final ProfilePreInflateViewInfo TTLIVE_PROFILE_DRESS_PREVIEW_DEFAULT;
    public static final ProfilePreInflateViewInfo TTLIVE_PROFILE_ECOM_SET_BUTTON;
    public static final ProfilePreInflateViewInfo TTLIVE_PROFILE_FANS_GROUP_BUTTON;
    public static final ProfilePreInflateViewInfo TTLIVE_PROFILE_FANS_VIP;
    public static final ProfilePreInflateViewInfo TTLIVE_PROFILE_FOLLOE_BUTTON;
    public static final ProfilePreInflateViewInfo TTLIVE_PROFILE_GIFT_EXHIBITION_NEW;
    public static final ProfilePreInflateViewInfo TTLIVE_PROFILE_GROUP_LIVE_MEMBER;
    public static final ProfilePreInflateViewInfo TTLIVE_PROFILE_HONOUR_CARD_NEW;
    public static final ProfilePreInflateViewInfo TTLIVE_PROFILE_LAYOUT_HD;
    public static final ProfilePreInflateViewInfo TTLIVE_PROFILE_LAYOUT_LAND;
    public static final ProfilePreInflateViewInfo TTLIVE_PROFILE_LAYOUT_PORT;
    public static final ProfilePreInflateViewInfo TTLIVE_PROFILE_LIVE_HONOR_TAG;
    public static final ProfilePreInflateViewInfo TTLIVE_PROFILE_LOCAL_LIFE;
    public static final ProfilePreInflateViewInfo TTLIVE_PROFILE_OWNER_CENTER_BUTTON;
    public static final ProfilePreInflateViewInfo TTLIVE_PROFILE_POI_TAG;
    public static final ProfilePreInflateViewInfo TTLIVE_PROFILE_TAG;
    public static final ProfilePreInflateViewInfo TTLIVE_PROFILE_TEXT_INFO;
    public static final ProfilePreInflateViewInfo TTLIVE_PROFILE_VISITOR_COUNT;
    public final String key;
    public boolean used;

    public ProfilePreInflateViewInfo() {
        throw null;
    }

    public static EnumEntries<ProfilePreInflateViewInfo> getEntries() {
        return $ENTRIES;
    }

    public final String getKey() {
        return this.key;
    }

    public final String getTag() {
        return this.key;
    }

    public final boolean getUsed() {
        return this.used;
    }

    public static ProfilePreInflateViewInfo[] values() {
        return (ProfilePreInflateViewInfo[]) $VALUES.clone();
    }

    public final Class<? extends View> getContainerViewClass() {
        int i = C955120aqx.LIZ[ordinal()];
        if (i == 1 || i == 2 || i == 3) {
            return null;
        }
        return FrameLayout.class;
    }

    public final int getCount() {
        int i = C955120aqx.LIZ[ordinal()];
        if (i == 10) {
            return 3;
        }
        if (i != 14) {
            if (i != 17 && i == 18) {
                return 3;
            }
            return 1;
        }
        return 2;
    }

    public final int getResId() {
        switch (C955120aqx.LIZ[ordinal()]) {
            case 1:
                return R.layout.__res_0x7f0d3a45;
            case 2:
                return R.layout.__res_0x7f0d3a43;
            case 3:
                if (PadConfigUtils.LIZJ()) {
                    return R.layout.__res_0x7f0d3a42;
                }
                return 0;
            case 4:
                return R.layout.__res_0x7f0d4073;
            case 5:
                return R.layout.__res_0x7f0d4055;
            case 6:
                return R.layout.__res_0x7f0d4054;
            case 7:
                return R.layout.__res_0x7f0d4051;
            case 8:
                return R.layout.__res_0x7f0d4067;
            case 9:
                return R.layout.__res_0x7f0d4066;
            case 10:
                return R.layout.__res_0x7f0d4072;
            case 11:
                return R.layout.__res_0x7f0d4064;
            case 12:
                return R.layout.__res_0x7f0d4069;
            case 13:
                return R.layout.__res_0x7f0d4068;
            case 14:
                return R.layout.__res_0x7f0d4065;
            case 15:
                return R.layout.__res_0x7f0d406f;
            case 16:
                return R.layout.__res_0x7f0d4063;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return R.layout.__res_0x7f0d405d;
            case 18:
                return R.layout.__res_0x7f0d405e;
            case 19:
                return R.layout.__res_0x7f0d405a;
            case 20:
                return R.layout.__res_0x7f0d4057;
            case 21:
                return R.layout.__res_0x7f0d406d;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    static {
        ProfilePreInflateViewInfo profilePreInflateViewInfo = new ProfilePreInflateViewInfo("TTLIVE_PROFILE_LAYOUT_PORT", 0, "TTLIVE_PROFILE_LAYOUT_PORT", false, 2, null);
        TTLIVE_PROFILE_LAYOUT_PORT = profilePreInflateViewInfo;
        ProfilePreInflateViewInfo profilePreInflateViewInfo2 = new ProfilePreInflateViewInfo("TTLIVE_PROFILE_LAYOUT_LAND", 1, "TTLIVE_PROFILE_LAYOUT_LAND", false, 2, null);
        TTLIVE_PROFILE_LAYOUT_LAND = profilePreInflateViewInfo2;
        ProfilePreInflateViewInfo profilePreInflateViewInfo3 = new ProfilePreInflateViewInfo("TTLIVE_PROFILE_LAYOUT_HD", 2, "TTLIVE_PROFILE_LAYOUT_HD", false, 2, null);
        TTLIVE_PROFILE_LAYOUT_HD = profilePreInflateViewInfo3;
        ProfilePreInflateViewInfo profilePreInflateViewInfo4 = new ProfilePreInflateViewInfo("TTLIVE_PROFILE_VISITOR_COUNT", 3, "TTLIVE_PROFILE_VISITOR_COUNT", false, 2, null);
        TTLIVE_PROFILE_VISITOR_COUNT = profilePreInflateViewInfo4;
        ProfilePreInflateViewInfo profilePreInflateViewInfo5 = new ProfilePreInflateViewInfo("TTLIVE_PROFILE_GROUP_LIVE_MEMBER", 4, "TTLIVE_PROFILE_GROUP_LIVE_MEMBER", false, 2, null);
        TTLIVE_PROFILE_GROUP_LIVE_MEMBER = profilePreInflateViewInfo5;
        ProfilePreInflateViewInfo profilePreInflateViewInfo6 = new ProfilePreInflateViewInfo("TTLIVE_PROFILE_GIFT_EXHIBITION_NEW", 5, "TTLIVE_PROFILE_GIFT_EXHIBITION_NEW", false, 2, null);
        TTLIVE_PROFILE_GIFT_EXHIBITION_NEW = profilePreInflateViewInfo6;
        ProfilePreInflateViewInfo profilePreInflateViewInfo7 = new ProfilePreInflateViewInfo("TTLIVE_PROFILE_FANS_VIP", 6, "TTLIVE_PROFILE_FANS_VIP", false, 2, null);
        TTLIVE_PROFILE_FANS_VIP = profilePreInflateViewInfo7;
        ProfilePreInflateViewInfo profilePreInflateViewInfo8 = new ProfilePreInflateViewInfo("TTLIVE_PROFILE_DRESS_PREVIEW", 7, "TTLIVE_PROFILE_DRESS_PREVIEW", false, 2, null);
        TTLIVE_PROFILE_DRESS_PREVIEW = profilePreInflateViewInfo8;
        ProfilePreInflateViewInfo profilePreInflateViewInfo9 = new ProfilePreInflateViewInfo("TTLIVE_PROFILE_DRESS_PREVIEW_DEFAULT", 8, "TTLIVE_PROFILE_DRESS_PREVIEW_DEFAULT", false, 2, null);
        TTLIVE_PROFILE_DRESS_PREVIEW_DEFAULT = profilePreInflateViewInfo9;
        ProfilePreInflateViewInfo profilePreInflateViewInfo10 = new ProfilePreInflateViewInfo("TTLIVE_PROFILE_TEXT_INFO", 9, "TTLIVE_PROFILE_TEXT_INFO", false, 2, null);
        TTLIVE_PROFILE_TEXT_INFO = profilePreInflateViewInfo10;
        ProfilePreInflateViewInfo profilePreInflateViewInfo11 = new ProfilePreInflateViewInfo("TTLIVE_PROFILE_ANNOUNCE", 10, "TTLIVE_PROFILE_ANNOUNCE", false, 2, null);
        TTLIVE_PROFILE_ANNOUNCE = profilePreInflateViewInfo11;
        ProfilePreInflateViewInfo profilePreInflateViewInfo12 = new ProfilePreInflateViewInfo("TTLIVE_PROFILE_FOLLOE_BUTTON", 11, "TTLIVE_PROFILE_FOLLOE_BUTTON", false, 2, null);
        TTLIVE_PROFILE_FOLLOE_BUTTON = profilePreInflateViewInfo12;
        ProfilePreInflateViewInfo profilePreInflateViewInfo13 = new ProfilePreInflateViewInfo("TTLIVE_PROFILE_FANS_GROUP_BUTTON", 12, "TTLIVE_PROFILE_FANS_GROUP_BUTTON", false, 2, null);
        TTLIVE_PROFILE_FANS_GROUP_BUTTON = profilePreInflateViewInfo13;
        ProfilePreInflateViewInfo profilePreInflateViewInfo14 = new ProfilePreInflateViewInfo("TTLIVE_PROFILE_BUTTON", 13, "TTLIVE_PROFILE_BUTTON", false, 2, null);
        TTLIVE_PROFILE_BUTTON = profilePreInflateViewInfo14;
        ProfilePreInflateViewInfo profilePreInflateViewInfo15 = new ProfilePreInflateViewInfo("TTLIVE_PROFILE_OWNER_CENTER_BUTTON", 14, "TTLIVE_PROFILE_OWNER_CENTER_BUTTON", false, 2, null);
        TTLIVE_PROFILE_OWNER_CENTER_BUTTON = profilePreInflateViewInfo15;
        ProfilePreInflateViewInfo profilePreInflateViewInfo16 = new ProfilePreInflateViewInfo("TTLIVE_PROFILE_ECOM_SET_BUTTON", 15, "TTLIVE_PROFILE_ECOM_SET_BUTTON", false, 2, null);
        TTLIVE_PROFILE_ECOM_SET_BUTTON = profilePreInflateViewInfo16;
        ProfilePreInflateViewInfo profilePreInflateViewInfo17 = new ProfilePreInflateViewInfo("TTLIVE_PROFILE_HONOUR_CARD_NEW", 16, "TTLIVE_PROFILE_HONOUR_CARD_NEW", false, 2, null);
        TTLIVE_PROFILE_HONOUR_CARD_NEW = profilePreInflateViewInfo17;
        ProfilePreInflateViewInfo profilePreInflateViewInfo18 = new ProfilePreInflateViewInfo("TTLIVE_PROFILE_TAG", 17, "TTLIVE_PROFILE_TAG", false, 2, null);
        TTLIVE_PROFILE_TAG = profilePreInflateViewInfo18;
        ProfilePreInflateViewInfo profilePreInflateViewInfo19 = new ProfilePreInflateViewInfo("TTLIVE_PROFILE_POI_TAG", 18, "TTLIVE_PROFILE_POI_TAG", false, 2, null);
        TTLIVE_PROFILE_POI_TAG = profilePreInflateViewInfo19;
        ProfilePreInflateViewInfo profilePreInflateViewInfo20 = new ProfilePreInflateViewInfo("TTLIVE_PROFILE_LIVE_HONOR_TAG", 19, "TTLIVE_PROFILE_LIVE_HONOR_TAG", false, 2, null);
        TTLIVE_PROFILE_LIVE_HONOR_TAG = profilePreInflateViewInfo20;
        ProfilePreInflateViewInfo profilePreInflateViewInfo21 = new ProfilePreInflateViewInfo("TTLIVE_PROFILE_LOCAL_LIFE", 20, "TTLIVE_PROFILE_LOCAL_LIFE", false, 2, null);
        TTLIVE_PROFILE_LOCAL_LIFE = profilePreInflateViewInfo21;
        ProfilePreInflateViewInfo[] profilePreInflateViewInfoArr = {profilePreInflateViewInfo, profilePreInflateViewInfo2, profilePreInflateViewInfo3, profilePreInflateViewInfo4, profilePreInflateViewInfo5, profilePreInflateViewInfo6, profilePreInflateViewInfo7, profilePreInflateViewInfo8, profilePreInflateViewInfo9, profilePreInflateViewInfo10, profilePreInflateViewInfo11, profilePreInflateViewInfo12, profilePreInflateViewInfo13, profilePreInflateViewInfo14, profilePreInflateViewInfo15, profilePreInflateViewInfo16, profilePreInflateViewInfo17, profilePreInflateViewInfo18, profilePreInflateViewInfo19, profilePreInflateViewInfo20, profilePreInflateViewInfo21};
        $VALUES = profilePreInflateViewInfoArr;
        $ENTRIES = EnumEntriesKt.enumEntries(profilePreInflateViewInfoArr);
    }

    public final void setUsed(boolean z) {
        this.used = z;
    }

    public static ProfilePreInflateViewInfo valueOf(String str) {
        return (ProfilePreInflateViewInfo) Enum.valueOf(ProfilePreInflateViewInfo.class, str);
    }

    public ProfilePreInflateViewInfo(String str, int i, String str2, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        z = (i2 & 2) != 0 ? false : z;
        this.key = str2;
        this.used = z;
    }
}
