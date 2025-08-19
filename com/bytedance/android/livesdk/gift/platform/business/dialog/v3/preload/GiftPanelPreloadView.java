package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.preload;

import X.C1646760sqV;
import X.C1650210sw4;
import X.C1650880sx9;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: classes27.dex */
public final class GiftPanelPreloadView {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GiftPanelPreloadView[] $VALUES;
    public static final GiftPanelPreloadView ComboViewOpt;
    public static final C1650880sx9 Companion;
    public static final GiftPanelPreloadView GiftActivityTopView;
    public static final GiftPanelPreloadView GiftBuffCardTopView;
    public static final GiftPanelPreloadView GiftComboView;
    public static final GiftPanelPreloadView GiftCustomBarTopView;
    public static final GiftPanelPreloadView GiftDIYTopView;
    public static final GiftPanelPreloadView GiftDefaultTopView;
    public static final GiftPanelPreloadView GiftDetailTopView;
    public static final GiftPanelPreloadView GiftDynamicPanel;
    public static final GiftPanelPreloadView GiftGroupTopView;
    public static final GiftPanelPreloadView GiftGuideViewHolderItem;
    public static final GiftPanelPreloadView GiftLynxCarnivalTopView;
    public static final GiftPanelPreloadView GiftLynxGrowthTouchView;
    public static final GiftPanelPreloadView GiftMarketingTopView;
    public static final GiftPanelPreloadView GiftMinorsNoticeView;
    public static final GiftPanelPreloadView GiftMostlyUsedHeaderViewHolderItem;
    public static final GiftPanelPreloadView GiftOnlineReceiverView;
    public static final GiftPanelPreloadView GiftOnlineReceiverViewOld;
    public static final GiftPanelPreloadView GiftRechargeView;
    public static final GiftPanelPreloadView GiftSearchView;
    public static final GiftPanelPreloadView GiftSeriesTopView;
    public static final GiftPanelPreloadView GiftTabView;
    public static final GiftPanelPreloadView GiftTopView;
    public static final GiftPanelPreloadView GiftVerticalListView;
    public static final GiftPanelPreloadView GridViewHolderItem;
    public static final GiftPanelPreloadView GroupLiveView;
    public static final GiftPanelPreloadView SendGiftView;
    public static final GiftPanelPreloadView TabViewHolder;
    public static final GiftPanelPreloadView TopicViewPageItem;
    public static final GiftPanelPreloadView VerticalPageItem;
    public static final Lazy<List<GiftPanelPreloadView>> allViews$delegate;
    public int count;
    public final boolean hasParent;
    public final boolean isGiftItemView;
    public final boolean isPanelView;
    public final int layoutId;
    public final int maxCount;
    public final boolean onlyTouchDown;
    public final boolean supportTouchDown;

    public GiftPanelPreloadView() {
        throw null;
    }

    public static EnumEntries<GiftPanelPreloadView> getEntries() {
        return $ENTRIES;
    }

    public final int getCount() {
        return this.count;
    }

    public final boolean getHasParent() {
        return this.hasParent;
    }

    public final int getLayoutId() {
        return this.layoutId;
    }

    public final int getMaxCount() {
        return this.maxCount;
    }

    public final boolean getOnlyTouchDown() {
        return this.onlyTouchDown;
    }

    public final boolean getSupportTouchDown() {
        return this.supportTouchDown;
    }

    public final boolean isGiftItemView() {
        return this.isGiftItemView;
    }

    public final boolean isPanelView() {
        return this.isPanelView;
    }

    public static GiftPanelPreloadView[] values() {
        return (GiftPanelPreloadView[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [X.0sx9] */
    static {
        int i;
        int i2;
        int i3;
        GiftPanelPreloadView giftPanelPreloadView = new GiftPanelPreloadView("GiftOnlineReceiverView", 0, R.layout.__res_0x7f0d3aad, 1, false, false, false, false, false, 0, 252, null);
        GiftOnlineReceiverView = giftPanelPreloadView;
        GiftPanelPreloadView giftPanelPreloadView2 = new GiftPanelPreloadView("GiftOnlineReceiverViewOld", 1, R.layout.__res_0x7f0d3aae, 1, false, false, false, false, false, 0, 252, null);
        GiftOnlineReceiverViewOld = giftPanelPreloadView2;
        GiftPanelPreloadView giftPanelPreloadView3 = new GiftPanelPreloadView("GroupLiveView", 2, R.layout.__res_0x7f0d3985, 1, false, false, false, false, false, 0, 252, null);
        GroupLiveView = giftPanelPreloadView3;
        GiftPanelPreloadView giftPanelPreloadView4 = new GiftPanelPreloadView("GiftComboView", 3, R.layout.__res_0x7f0d3815, 1, false, false, false, false, false, 2, 124, null);
        GiftComboView = giftPanelPreloadView4;
        GiftPanelPreloadView giftPanelPreloadView5 = new GiftPanelPreloadView("ComboViewOpt", 4, R.layout.__res_0x7f0d3813, 1, false, false, false, false, false, 2, 124, null);
        ComboViewOpt = giftPanelPreloadView5;
        if (C1646760sqV.LIZLLL()) {
            i = R.layout.__res_0x7f0d3fb4;
        } else {
            i = R.layout.__res_0x7f0d3fb3;
        }
        GiftPanelPreloadView giftPanelPreloadView6 = new GiftPanelPreloadView("GiftVerticalListView", 5, i, 1, false, false, false, false, false, 0, 252, null);
        GiftVerticalListView = giftPanelPreloadView6;
        if (C1646760sqV.LIZLLL()) {
            i2 = R.layout.__res_0x7f0d3824;
        } else {
            i2 = R.layout.__res_0x7f0d3823;
        }
        GiftPanelPreloadView giftPanelPreloadView7 = new GiftPanelPreloadView("GiftTabView", 6, i2, 1, false, !C1646760sqV.LIZLLL(), false, false, false, 0, 244, null);
        GiftTabView = giftPanelPreloadView7;
        GiftPanelPreloadView giftPanelPreloadView8 = new GiftPanelPreloadView("GiftRechargeView", 7, R.layout.__res_0x7f0d381e, 1, false, true, false, false, false, 0, 244, null);
        GiftRechargeView = giftPanelPreloadView8;
        GiftPanelPreloadView giftPanelPreloadView9 = new GiftPanelPreloadView("GiftTopView", 8, R.layout.__res_0x7f0d3826, 1, false, false, false, false, false, 0, 252, null);
        GiftTopView = giftPanelPreloadView9;
        if (C1646760sqV.LIZLLL()) {
            i3 = R.layout.__res_0x7f0d3c1f;
        } else {
            i3 = R.layout.__res_0x7f0d3c1e;
        }
        GiftPanelPreloadView giftPanelPreloadView10 = new GiftPanelPreloadView("GiftActivityTopView", 9, i3, 1, false, false, false, false, false, 0, 252, null);
        GiftActivityTopView = giftPanelPreloadView10;
        GiftPanelPreloadView giftPanelPreloadView11 = new GiftPanelPreloadView("GiftCustomBarTopView", 10, R.layout.__res_0x7f0d38fd, 1, false, false, false, false, false, 0, 252, null);
        GiftCustomBarTopView = giftPanelPreloadView11;
        GiftPanelPreloadView giftPanelPreloadView12 = new GiftPanelPreloadView("GiftDetailTopView", 11, R.layout.__res_0x7f0d3abc, 1, false, false, false, false, false, 0, 252, null);
        GiftDetailTopView = giftPanelPreloadView12;
        GiftPanelPreloadView giftPanelPreloadView13 = new GiftPanelPreloadView("GiftDIYTopView", 12, R.layout.__res_0x7f0d41bf, 1, false, false, false, false, false, 0, 252, null);
        GiftDIYTopView = giftPanelPreloadView13;
        GiftPanelPreloadView giftPanelPreloadView14 = new GiftPanelPreloadView("GiftGroupTopView", 13, R.layout.__res_0x7f0d41c1, 1, false, false, false, false, false, 0, 252, null);
        GiftGroupTopView = giftPanelPreloadView14;
        GiftPanelPreloadView giftPanelPreloadView15 = new GiftPanelPreloadView("GiftLynxGrowthTouchView", 14, R.layout.__res_0x7f0d3c3b, 1, false, false, false, false, false, 0, 248, null);
        GiftLynxGrowthTouchView = giftPanelPreloadView15;
        GiftPanelPreloadView giftPanelPreloadView16 = new GiftPanelPreloadView("GiftMarketingTopView", 15, R.layout.__res_0x7f0d41c2, 1, false, false, false, false, false, 0, 248, null);
        GiftMarketingTopView = giftPanelPreloadView16;
        GiftPanelPreloadView giftPanelPreloadView17 = new GiftPanelPreloadView("GiftMinorsNoticeView", 16, R.layout.__res_0x7f0d438a, 1, false, false, false, false, false, 0, 252, null);
        GiftMinorsNoticeView = giftPanelPreloadView17;
        GiftPanelPreloadView giftPanelPreloadView18 = new GiftPanelPreloadView("GiftSeriesTopView", 17, R.layout.__res_0x7f0d41c3, 1, false, false, false, false, false, 0, 248, null);
        GiftSeriesTopView = giftPanelPreloadView18;
        GiftPanelPreloadView giftPanelPreloadView19 = new GiftPanelPreloadView("GiftBuffCardTopView", 18, R.layout.__res_0x7f0d41bb, 1, false, false, false, false, false, 0, 248, null);
        GiftBuffCardTopView = giftPanelPreloadView19;
        GiftPanelPreloadView giftPanelPreloadView20 = new GiftPanelPreloadView("GiftLynxCarnivalTopView", 19, R.layout.__res_0x7f0d41bc, 1, false, false, false, false, false, 0, 248, null);
        GiftLynxCarnivalTopView = giftPanelPreloadView20;
        GiftPanelPreloadView giftPanelPreloadView21 = new GiftPanelPreloadView("GiftDefaultTopView", 20, R.layout.__res_0x7f0d41b8, 1, false, false, false, false, false, 0, 252, null);
        GiftDefaultTopView = giftPanelPreloadView21;
        GiftPanelPreloadView giftPanelPreloadView22 = new GiftPanelPreloadView("VerticalPageItem", 21, R.layout.__res_0x7f0d3fb5, 2, false, false, false, false, false, 0, 252, null);
        VerticalPageItem = giftPanelPreloadView22;
        GiftPanelPreloadView giftPanelPreloadView23 = new GiftPanelPreloadView("TabViewHolder", 22, R.layout.__res_0x7f0d3c23, 5, false, false, false, false, false, 7, 44, null);
        TabViewHolder = giftPanelPreloadView23;
        C1650210sw4.LIZ.getClass();
        GiftPanelPreloadView giftPanelPreloadView24 = new GiftPanelPreloadView("GridViewHolderItem", 23, R.layout.__res_0x7f0d3828, 12, false, false, false, true, false, C1650210sw4.LIZLLL.LJ(), 76, null);
        GridViewHolderItem = giftPanelPreloadView24;
        GiftPanelPreloadView giftPanelPreloadView25 = new GiftPanelPreloadView("TopicViewPageItem", 24, R.layout.__res_0x7f0d3fb6, 1, false, false, false, false, false, 0, 252, null);
        TopicViewPageItem = giftPanelPreloadView25;
        GiftPanelPreloadView giftPanelPreloadView26 = new GiftPanelPreloadView("GiftSearchView", 25, R.layout.__res_0x7f0d3820, 1, false, false, false, false, false, 0, 252, null);
        GiftSearchView = giftPanelPreloadView26;
        GiftPanelPreloadView giftPanelPreloadView27 = new GiftPanelPreloadView("GiftGuideViewHolderItem", 26, R.layout.__res_0x7f0d3c2a, 1, false, false, false, false, false, 0, 252, null);
        GiftGuideViewHolderItem = giftPanelPreloadView27;
        GiftPanelPreloadView giftPanelPreloadView28 = new GiftPanelPreloadView("GiftMostlyUsedHeaderViewHolderItem", 27, R.layout.__res_0x7f0d382b, 1, false, false, false, false, false, 0, 252, null);
        GiftMostlyUsedHeaderViewHolderItem = giftPanelPreloadView28;
        GiftPanelPreloadView giftPanelPreloadView29 = new GiftPanelPreloadView("GiftDynamicPanel", 28, R.layout.__res_0x7f0d3c27, 1, false, false, false, false, false, 0, 252, null);
        GiftDynamicPanel = giftPanelPreloadView29;
        GiftPanelPreloadView giftPanelPreloadView30 = new GiftPanelPreloadView("SendGiftView", 29, R.layout.__res_0x7f0d3832, 1, false, false, false, false, false, 0, 252, null);
        SendGiftView = giftPanelPreloadView30;
        GiftPanelPreloadView[] giftPanelPreloadViewArr = {giftPanelPreloadView, giftPanelPreloadView2, giftPanelPreloadView3, giftPanelPreloadView4, giftPanelPreloadView5, giftPanelPreloadView6, giftPanelPreloadView7, giftPanelPreloadView8, giftPanelPreloadView9, giftPanelPreloadView10, giftPanelPreloadView11, giftPanelPreloadView12, giftPanelPreloadView13, giftPanelPreloadView14, giftPanelPreloadView15, giftPanelPreloadView16, giftPanelPreloadView17, giftPanelPreloadView18, giftPanelPreloadView19, giftPanelPreloadView20, giftPanelPreloadView21, giftPanelPreloadView22, giftPanelPreloadView23, giftPanelPreloadView24, giftPanelPreloadView25, giftPanelPreloadView26, giftPanelPreloadView27, giftPanelPreloadView28, giftPanelPreloadView29, giftPanelPreloadView30};
        $VALUES = giftPanelPreloadViewArr;
        $ENTRIES = EnumEntriesKt.enumEntries(giftPanelPreloadViewArr);
        Companion = new Object() { // from class: X.0sx9
        };
        allViews$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(130));
    }

    public final void setCount(int i) {
        this.count = i;
    }

    public static GiftPanelPreloadView valueOf(String str) {
        return (GiftPanelPreloadView) Enum.valueOf(GiftPanelPreloadView.class, str);
    }

    public GiftPanelPreloadView(String str, int i, int i2, int i3, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        z = (i5 & 4) != 0 ? true : z;
        z2 = (i5 & 8) != 0 ? false : z2;
        z3 = (i5 & 16) != 0 ? true : z3;
        z4 = (i5 & 32) != 0 ? false : z4;
        z5 = (i5 & 64) != 0 ? true : z5;
        i4 = (i5 & 128) != 0 ? i3 : i4;
        this.layoutId = i2;
        this.count = i3;
        this.supportTouchDown = z;
        this.onlyTouchDown = z2;
        this.isPanelView = z3;
        this.isGiftItemView = z4;
        this.hasParent = z5;
        this.maxCount = i4;
    }
}
