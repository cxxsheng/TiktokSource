package com.bytedance.android.live.room.util;

import X.C1674606aL;
import X.InterfaceC277280An5;
import com.ss.android.ugc.aweme.R;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes34.dex */
public final class AudienceViewInfo implements InterfaceC277280An5 {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AudienceViewInfo[] $VALUES;
    public static final AudienceViewInfo TTLIVE_LAYOUT_DOUYIN_LOADING_VIEW;
    public static final AudienceViewInfo TTLIVE_VIEW_AUDIENCE_LIST_ITEM;
    public static final AudienceViewInfo TTLIVE_VIEW_AUDIENCE_LIST_ITEM_NEW_STYLE;

    public static EnumEntries<AudienceViewInfo> getEntries() {
        return $ENTRIES;
    }

    @Override // X.InterfaceC277280An5
    public int getType() {
        return 0;
    }

    @Override // X.InterfaceC277280An5
    public String getTag() {
        return name();
    }

    public static AudienceViewInfo[] values() {
        return (AudienceViewInfo[]) $VALUES.clone();
    }

    @Override // X.InterfaceC277280An5
    public int getCount() {
        int i = C1674606aL.LIZ[ordinal()];
        if (i == 1) {
            return 3;
        }
        if (i != 2 && i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        return 1;
    }

    static {
        AudienceViewInfo audienceViewInfo = new AudienceViewInfo("TTLIVE_VIEW_AUDIENCE_LIST_ITEM_NEW_STYLE", 0);
        TTLIVE_VIEW_AUDIENCE_LIST_ITEM_NEW_STYLE = audienceViewInfo;
        AudienceViewInfo audienceViewInfo2 = new AudienceViewInfo("TTLIVE_VIEW_AUDIENCE_LIST_ITEM", 1);
        TTLIVE_VIEW_AUDIENCE_LIST_ITEM = audienceViewInfo2;
        AudienceViewInfo audienceViewInfo3 = new AudienceViewInfo("TTLIVE_LAYOUT_DOUYIN_LOADING_VIEW", 2);
        TTLIVE_LAYOUT_DOUYIN_LOADING_VIEW = audienceViewInfo3;
        AudienceViewInfo[] audienceViewInfoArr = {audienceViewInfo, audienceViewInfo2, audienceViewInfo3};
        $VALUES = audienceViewInfoArr;
        $ENTRIES = EnumEntriesKt.enumEntries(audienceViewInfoArr);
    }

    @Override // X.InterfaceC277280An5
    public int getResId() {
        int i = C1674606aL.LIZ[ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return R.layout.__res_0x7f0d3e2a;
                }
                throw new NoWhenBranchMatchedException();
            }
            return R.layout.__res_0x7f0d4201;
        }
        return R.layout.__res_0x7f0d4202;
    }

    public static AudienceViewInfo valueOf(String str) {
        return (AudienceViewInfo) Enum.valueOf(AudienceViewInfo.class, str);
    }

    public AudienceViewInfo(String str, int i) {
    }
}
