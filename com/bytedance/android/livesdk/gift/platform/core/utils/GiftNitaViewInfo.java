package com.bytedance.android.livesdk.gift.platform.core.utils;

import X.C1637960scJ;
import X.InterfaceC277280An5;
import com.ss.android.ugc.aweme.R;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class GiftNitaViewInfo implements InterfaceC277280An5 {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GiftNitaViewInfo[] $VALUES;
    public static final GiftNitaViewInfo TTLIVE_VIEW_GIFT_NORMAL_V2_LANDSCAPE_SPLIT;
    public static final GiftNitaViewInfo TTLIVE_VIEW_GIFT_NORMAL_V3;
    public static final GiftNitaViewInfo TTLIVE_VIEW_GIFT_NORMAL_V3_PK;

    public static EnumEntries<GiftNitaViewInfo> getEntries() {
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

    public static GiftNitaViewInfo[] values() {
        return (GiftNitaViewInfo[]) $VALUES.clone();
    }

    @Override // X.InterfaceC277280An5
    public int getCount() {
        int i = C1637960scJ.LIZ[ordinal()];
        if (i != 1 && i != 2) {
            if (i == 3) {
                return 1;
            }
            throw new NoWhenBranchMatchedException();
        }
        return 2;
    }

    static {
        GiftNitaViewInfo giftNitaViewInfo = new GiftNitaViewInfo("TTLIVE_VIEW_GIFT_NORMAL_V3", 0);
        TTLIVE_VIEW_GIFT_NORMAL_V3 = giftNitaViewInfo;
        GiftNitaViewInfo giftNitaViewInfo2 = new GiftNitaViewInfo("TTLIVE_VIEW_GIFT_NORMAL_V3_PK", 1);
        TTLIVE_VIEW_GIFT_NORMAL_V3_PK = giftNitaViewInfo2;
        GiftNitaViewInfo giftNitaViewInfo3 = new GiftNitaViewInfo("TTLIVE_VIEW_GIFT_NORMAL_V2_LANDSCAPE_SPLIT", 2);
        TTLIVE_VIEW_GIFT_NORMAL_V2_LANDSCAPE_SPLIT = giftNitaViewInfo3;
        GiftNitaViewInfo[] giftNitaViewInfoArr = {giftNitaViewInfo, giftNitaViewInfo2, giftNitaViewInfo3};
        $VALUES = giftNitaViewInfoArr;
        $ENTRIES = EnumEntriesKt.enumEntries(giftNitaViewInfoArr);
    }

    @Override // X.InterfaceC277280An5
    public int getResId() {
        int i = C1637960scJ.LIZ[ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return R.layout.__res_0x7f0d4240;
                }
                throw new NoWhenBranchMatchedException();
            }
            return R.layout.__res_0x7f0d4242;
        }
        return R.layout.__res_0x7f0d4241;
    }

    public static GiftNitaViewInfo valueOf(String str) {
        return (GiftNitaViewInfo) Enum.valueOf(GiftNitaViewInfo.class, str);
    }

    public GiftNitaViewInfo(String str, int i) {
    }
}
