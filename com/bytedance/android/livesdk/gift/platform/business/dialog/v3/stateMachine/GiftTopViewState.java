package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import X.C21116717da;
import X.C21117417dh;
import X.InterfaceC21118517ds;
import X.InterfaceC21118617dt;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.anya.internal.SubStatePropertyImpl;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes27.dex */
public final class GiftTopViewState extends MVIState<GiftTopViewState> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty activityState$delegate;
    public final ReadOnlyProperty buffCardViewState$delegate;
    public final ReadOnlyProperty customBarViewState$delegate;
    public final ReadOnlyProperty diyCardViewState$delegate;
    public final ReadOnlyProperty emptySate$delegate;
    public final ReadOnlyProperty giftBannerViewState$delegate;
    public final ReadOnlyProperty giftBuffContainerViewState$delegate;
    public final ReadOnlyProperty giftCarnivalViewState$delegate;
    public final ReadOnlyProperty giftCarouselViewState$delegate;
    public final ReadOnlyProperty giftCollectionViewState$delegate;
    public final ReadOnlyProperty giftDIYContainerViewState$delegate;
    public final ReadOnlyProperty giftGroupContainerViewState$delegate;
    public final ReadOnlyProperty giftSeriesViewState$delegate;
    public final ReadOnlyProperty giftTopMarketingViewState$delegate;
    public final ReadOnlyProperty groupViewState$delegate;
    public final ReadOnlyProperty lynxGrowthTouchState$delegate;
    public final ReadOnlyProperty marketingHiddenAnim$delegate;
    public final ReadOnlyProperty mode$delegate;
    public final ReadOnlyProperty showAnim$delegate;
    public final ReadOnlyProperty showDetail$delegate;
    public final ReadOnlyProperty topDetailState$delegate;
    public final ReadOnlyProperty visibility$delegate;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Mode {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Mode[] $VALUES;
        public static final Mode Detail = new Mode("Detail", 0);
        public static final Mode FansClub = new Mode("FansClub", 1);
        public static final Mode BuffCard = new Mode("BuffCard", 2);
        public static final Mode IGift = new Mode("IGift", 3);
        public static final Mode BagEntrance = new Mode("BagEntrance", 4);
        public static final Mode CustomGiftBagEntrance = new Mode("CustomGiftBagEntrance", 5);
        public static final Mode LynxGrowthTouch = new Mode("LynxGrowthTouch", 6);
        public static final Mode Group = new Mode("Group", 7);
        public static final Mode Default = new Mode("Default", 8);
        public static final Mode DIY = new Mode("DIY", 9);
        public static final Mode Activity = new Mode("Activity", 10);
        public static final Mode AuthFusion = new Mode("AuthFusion", 11);
        public static final Mode Series = new Mode("Series", 12);
        public static final Mode Marketing = new Mode("Marketing", 13);
        public static final Mode Carnival = new Mode("Carnival", 14);
        public static final Mode BuffContainer = new Mode("BuffContainer", 15);
        public static final Mode DIYContainer = new Mode("DIYContainer", 16);
        public static final Mode GroupContainer = new Mode("GroupContainer", 17);
        public static final Mode Carousel = new Mode("Carousel", 18);
        public static final Mode Banner = new Mode("Banner", 19);
        public static final Mode Collection = new Mode("Collection", 20);

        public static final /* synthetic */ Mode[] $values() {
            return new Mode[]{Detail, FansClub, BuffCard, IGift, BagEntrance, CustomGiftBagEntrance, LynxGrowthTouch, Group, Default, DIY, Activity, AuthFusion, Series, Marketing, Carnival, BuffContainer, DIYContainer, GroupContainer, Carousel, Banner, Collection};
        }

        public static EnumEntries<Mode> getEntries() {
            return $ENTRIES;
        }

        public static Mode[] values() {
            return (Mode[]) $VALUES.clone();
        }

        static {
            Mode[] modeArr$values = $values();
            $VALUES = modeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(modeArr$values);
        }

        public static Mode valueOf(String str) {
            return (Mode) Enum.valueOf(Mode.class, str);
        }

        public Mode(String str, int i) {
        }
    }

    public final InterfaceC21118617dt<GiftTopViewState, GiftTopActivityState> getActivityState() {
        return (InterfaceC21118617dt) this.activityState$delegate.getValue(this, $$delegatedProperties[12]);
    }

    public final InterfaceC21118617dt<GiftTopViewState, GiftBuffCardViewState> getBuffCardViewState() {
        return (InterfaceC21118617dt) this.buffCardViewState$delegate.getValue(this, $$delegatedProperties[6]);
    }

    public final InterfaceC21118617dt<GiftTopViewState, GiftCustomBarViewState> getCustomBarViewState() {
        return (InterfaceC21118617dt) this.customBarViewState$delegate.getValue(this, $$delegatedProperties[11]);
    }

    public final InterfaceC21118617dt<GiftTopViewState, GiftDIYViewState> getDiyCardViewState() {
        return (InterfaceC21118617dt) this.diyCardViewState$delegate.getValue(this, $$delegatedProperties[9]);
    }

    public final InterfaceC21118617dt<GiftTopViewState, GiftTopEmptyState> getEmptySate() {
        return (InterfaceC21118617dt) this.emptySate$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final InterfaceC21118617dt<GiftTopViewState, GiftTopBannerContainerViewState> getGiftBannerViewState() {
        return (InterfaceC21118617dt) this.giftBannerViewState$delegate.getValue(this, $$delegatedProperties[20]);
    }

    public final InterfaceC21118617dt<GiftTopViewState, GiftTopBuffContainerViewState> getGiftBuffContainerViewState() {
        return (InterfaceC21118617dt) this.giftBuffContainerViewState$delegate.getValue(this, $$delegatedProperties[16]);
    }

    public final InterfaceC21118617dt<GiftTopViewState, GiftMVICarnivalViewState> getGiftCarnivalViewState() {
        return (InterfaceC21118617dt) this.giftCarnivalViewState$delegate.getValue(this, $$delegatedProperties[14]);
    }

    public final InterfaceC21118617dt<GiftTopViewState, GiftTopCarouselViewState> getGiftCarouselViewState() {
        return (InterfaceC21118617dt) this.giftCarouselViewState$delegate.getValue(this, $$delegatedProperties[19]);
    }

    public final InterfaceC21118617dt<GiftTopViewState, GiftTopCollectionViewState> getGiftCollectionViewState() {
        return (InterfaceC21118617dt) this.giftCollectionViewState$delegate.getValue(this, $$delegatedProperties[21]);
    }

    public final InterfaceC21118617dt<GiftTopViewState, GiftTopDIYContainerViewState> getGiftDIYContainerViewState() {
        return (InterfaceC21118617dt) this.giftDIYContainerViewState$delegate.getValue(this, $$delegatedProperties[17]);
    }

    public final InterfaceC21118617dt<GiftTopViewState, GiftTopGroupContainerViewState> getGiftGroupContainerViewState() {
        return (InterfaceC21118617dt) this.giftGroupContainerViewState$delegate.getValue(this, $$delegatedProperties[18]);
    }

    public final InterfaceC21118617dt<GiftTopViewState, GiftTopSeriesViewState> getGiftSeriesViewState() {
        return (InterfaceC21118617dt) this.giftSeriesViewState$delegate.getValue(this, $$delegatedProperties[13]);
    }

    public final InterfaceC21118617dt<GiftTopViewState, GiftTopMarketingViewState> getGiftTopMarketingViewState() {
        return (InterfaceC21118617dt) this.giftTopMarketingViewState$delegate.getValue(this, $$delegatedProperties[15]);
    }

    public final InterfaceC21118617dt<GiftTopViewState, GiftGroupViewState> getGroupViewState() {
        return (InterfaceC21118617dt) this.groupViewState$delegate.getValue(this, $$delegatedProperties[10]);
    }

    public final InterfaceC21118617dt<GiftTopViewState, GiftLynxGrowthTouchState> getLynxGrowthTouchState() {
        return (InterfaceC21118617dt) this.lynxGrowthTouchState$delegate.getValue(this, $$delegatedProperties[7]);
    }

    public final InterfaceC21118517ds<GiftTopViewState, Boolean> getMarketingHiddenAnim() {
        return (InterfaceC21118517ds) this.marketingHiddenAnim$delegate.getValue(this, $$delegatedProperties[4]);
    }

    public final InterfaceC21118517ds<GiftTopViewState, Mode> getMode() {
        return (InterfaceC21118517ds) this.mode$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final InterfaceC21118517ds<GiftTopViewState, Boolean> getShowAnim() {
        return (InterfaceC21118517ds) this.showAnim$delegate.getValue(this, $$delegatedProperties[3]);
    }

    public final InterfaceC21118517ds<GiftTopViewState, Boolean> getShowDetail() {
        return (InterfaceC21118517ds) this.showDetail$delegate.getValue(this, $$delegatedProperties[5]);
    }

    public final InterfaceC21118617dt<GiftTopViewState, GiftTopDetailState> getTopDetailState() {
        return (InterfaceC21118617dt) this.topDetailState$delegate.getValue(this, $$delegatedProperties[8]);
    }

    public final InterfaceC21118517ds<GiftTopViewState, Boolean> getVisibility() {
        return (InterfaceC21118517ds) this.visibility$delegate.getValue(this, $$delegatedProperties[2]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GiftTopViewState.class, "mode", "getMode()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(GiftTopViewState.class, "emptySate", "getEmptySate()Lcom/bytedance/android/anya/SubStateProperty;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(GiftTopViewState.class, "visibility", "getVisibility()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(GiftTopViewState.class, "showAnim", "getShowAnim()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(GiftTopViewState.class, "marketingHiddenAnim", "getMarketingHiddenAnim()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(GiftTopViewState.class, "showDetail", "getShowDetail()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(GiftTopViewState.class, "buffCardViewState", "getBuffCardViewState()Lcom/bytedance/android/anya/SubStateProperty;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(GiftTopViewState.class, "lynxGrowthTouchState", "getLynxGrowthTouchState()Lcom/bytedance/android/anya/SubStateProperty;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(GiftTopViewState.class, "topDetailState", "getTopDetailState()Lcom/bytedance/android/anya/SubStateProperty;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(GiftTopViewState.class, "diyCardViewState", "getDiyCardViewState()Lcom/bytedance/android/anya/SubStateProperty;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(GiftTopViewState.class, "groupViewState", "getGroupViewState()Lcom/bytedance/android/anya/SubStateProperty;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(GiftTopViewState.class, "customBarViewState", "getCustomBarViewState()Lcom/bytedance/android/anya/SubStateProperty;", 0);
        Reflection.property1(propertyReference1Impl12);
        PropertyReference1Impl propertyReference1Impl13 = new PropertyReference1Impl(GiftTopViewState.class, "activityState", "getActivityState()Lcom/bytedance/android/anya/SubStateProperty;", 0);
        Reflection.property1(propertyReference1Impl13);
        PropertyReference1Impl propertyReference1Impl14 = new PropertyReference1Impl(GiftTopViewState.class, "giftSeriesViewState", "getGiftSeriesViewState()Lcom/bytedance/android/anya/SubStateProperty;", 0);
        Reflection.property1(propertyReference1Impl14);
        PropertyReference1Impl propertyReference1Impl15 = new PropertyReference1Impl(GiftTopViewState.class, "giftCarnivalViewState", "getGiftCarnivalViewState()Lcom/bytedance/android/anya/SubStateProperty;", 0);
        Reflection.property1(propertyReference1Impl15);
        PropertyReference1Impl propertyReference1Impl16 = new PropertyReference1Impl(GiftTopViewState.class, "giftTopMarketingViewState", "getGiftTopMarketingViewState()Lcom/bytedance/android/anya/SubStateProperty;", 0);
        Reflection.property1(propertyReference1Impl16);
        PropertyReference1Impl propertyReference1Impl17 = new PropertyReference1Impl(GiftTopViewState.class, "giftBuffContainerViewState", "getGiftBuffContainerViewState()Lcom/bytedance/android/anya/SubStateProperty;", 0);
        Reflection.property1(propertyReference1Impl17);
        PropertyReference1Impl propertyReference1Impl18 = new PropertyReference1Impl(GiftTopViewState.class, "giftDIYContainerViewState", "getGiftDIYContainerViewState()Lcom/bytedance/android/anya/SubStateProperty;", 0);
        Reflection.property1(propertyReference1Impl18);
        PropertyReference1Impl propertyReference1Impl19 = new PropertyReference1Impl(GiftTopViewState.class, "giftGroupContainerViewState", "getGiftGroupContainerViewState()Lcom/bytedance/android/anya/SubStateProperty;", 0);
        Reflection.property1(propertyReference1Impl19);
        PropertyReference1Impl propertyReference1Impl20 = new PropertyReference1Impl(GiftTopViewState.class, "giftCarouselViewState", "getGiftCarouselViewState()Lcom/bytedance/android/anya/SubStateProperty;", 0);
        Reflection.property1(propertyReference1Impl20);
        PropertyReference1Impl propertyReference1Impl21 = new PropertyReference1Impl(GiftTopViewState.class, "giftBannerViewState", "getGiftBannerViewState()Lcom/bytedance/android/anya/SubStateProperty;", 0);
        Reflection.property1(propertyReference1Impl21);
        PropertyReference1Impl propertyReference1Impl22 = new PropertyReference1Impl(GiftTopViewState.class, "giftCollectionViewState", "getGiftCollectionViewState()Lcom/bytedance/android/anya/SubStateProperty;", 0);
        Reflection.property1(propertyReference1Impl22);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12, propertyReference1Impl13, propertyReference1Impl14, propertyReference1Impl15, propertyReference1Impl16, propertyReference1Impl17, propertyReference1Impl18, propertyReference1Impl19, propertyReference1Impl20, propertyReference1Impl21, propertyReference1Impl22};
    }

    public GiftTopViewState() {
        C21116717da c21116717da = new C21116717da(new C21117417dh(Mode.Default, this.propertyChangeCallback, this.propertyAddedCallback));
        KProperty<Object>[] kPropertyArr = $$delegatedProperties;
        this.mode$delegate = c21116717da.LIZ(kPropertyArr[0]);
        this.emptySate$delegate = new C21116717da(new SubStatePropertyImpl(GiftTopEmptyState.class, null, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[1]);
        this.visibility$delegate = new C21116717da(new C21117417dh(Boolean.TRUE, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[2]);
        Boolean bool = Boolean.FALSE;
        this.showAnim$delegate = new C21116717da(new C21117417dh(bool, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[3]);
        this.marketingHiddenAnim$delegate = new C21116717da(new C21117417dh(bool, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[4]);
        this.showDetail$delegate = new C21116717da(new C21117417dh(bool, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[5]);
        this.buffCardViewState$delegate = new C21116717da(new SubStatePropertyImpl(GiftBuffCardViewState.class, null, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[6]);
        this.lynxGrowthTouchState$delegate = new C21116717da(new SubStatePropertyImpl(GiftLynxGrowthTouchState.class, null, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[7]);
        this.topDetailState$delegate = new C21116717da(new SubStatePropertyImpl(GiftTopDetailState.class, null, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[8]);
        this.diyCardViewState$delegate = new C21116717da(new SubStatePropertyImpl(GiftDIYViewState.class, null, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[9]);
        this.groupViewState$delegate = new C21116717da(new SubStatePropertyImpl(GiftGroupViewState.class, null, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[10]);
        this.customBarViewState$delegate = new C21116717da(new SubStatePropertyImpl(GiftCustomBarViewState.class, null, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[11]);
        this.activityState$delegate = new C21116717da(new SubStatePropertyImpl(GiftTopActivityState.class, null, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[12]);
        this.giftSeriesViewState$delegate = new C21116717da(new SubStatePropertyImpl(GiftTopSeriesViewState.class, null, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[13]);
        this.giftCarnivalViewState$delegate = new C21116717da(new SubStatePropertyImpl(GiftMVICarnivalViewState.class, null, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[14]);
        this.giftTopMarketingViewState$delegate = new C21116717da(new SubStatePropertyImpl(GiftTopMarketingViewState.class, null, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[15]);
        this.giftBuffContainerViewState$delegate = new C21116717da(new SubStatePropertyImpl(GiftTopBuffContainerViewState.class, null, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[16]);
        this.giftDIYContainerViewState$delegate = new C21116717da(new SubStatePropertyImpl(GiftTopDIYContainerViewState.class, null, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[17]);
        this.giftGroupContainerViewState$delegate = new C21116717da(new SubStatePropertyImpl(GiftTopGroupContainerViewState.class, null, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[18]);
        this.giftCarouselViewState$delegate = new C21116717da(new SubStatePropertyImpl(GiftTopCarouselViewState.class, null, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[19]);
        this.giftBannerViewState$delegate = new C21116717da(new SubStatePropertyImpl(GiftTopBannerContainerViewState.class, null, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[20]);
        this.giftCollectionViewState$delegate = new C21116717da(new SubStatePropertyImpl(GiftTopCollectionViewState.class, null, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[21]);
    }
}
