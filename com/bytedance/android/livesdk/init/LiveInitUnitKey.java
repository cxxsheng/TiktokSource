package com.bytedance.android.livesdk.init;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes25.dex */
public final class LiveInitUnitKey {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LiveInitUnitKey[] $VALUES;
    public static final LiveInitUnitKey LivePreinitUnit = new LiveInitUnitKey("LivePreinitUnit", 0);
    public static final LiveInitUnitKey LiveBaseinitUnit = new LiveInitUnitKey("LiveBaseinitUnit", 1);
    public static final LiveInitUnitKey LivePlayerInitUnit = new LiveInitUnitKey("LivePlayerInitUnit", 2);
    public static final LiveInitUnitKey LiveCommunityInitUnit = new LiveInitUnitKey("LiveCommunityInitUnit", 3);
    public static final LiveInitUnitKey LiveInteractInitUnit = new LiveInitUnitKey("LiveInteractInitUnit", 4);
    public static final LiveInitUnitKey LiveMultiLinkInitUnit = new LiveInitUnitKey("LiveMultiLinkInitUnit", 5);
    public static final LiveInitUnitKey LiveOpenPlatformInitUnit = new LiveInitUnitKey("LiveOpenPlatformInitUnit", 6);
    public static final LiveInitUnitKey LiveRevenueInitUnit = new LiveInitUnitKey("LiveRevenueInitUnit", 7);
    public static final LiveInitUnitKey LiveOtherInitUnit = new LiveInitUnitKey("LiveOtherInitUnit", 8);
    public static final LiveInitUnitKey LiveOtherLazyInitUnit = new LiveInitUnitKey("LiveOtherLazyInitUnit", 9);
    public static final LiveInitUnitKey LiveBroadcastInitUnit = new LiveInitUnitKey("LiveBroadcastInitUnit", 10);
    public static final LiveInitUnitKey LiveCompleteAfterInitUnit = new LiveInitUnitKey("LiveCompleteAfterInitUnit", 11);
    public static final LiveInitUnitKey LivesdkInitUnit = new LiveInitUnitKey("LivesdkInitUnit", 12);
    public static final LiveInitUnitKey LiveInitLazyTaskUnit = new LiveInitUnitKey("LiveInitLazyTaskUnit", 13);
    public static final LiveInitUnitKey LiveInitLazyTaskUnit_V2 = new LiveInitUnitKey("LiveInitLazyTaskUnit_V2", 14);
    public static final LiveInitUnitKey LiveRevenueLazyInitUnit = new LiveInitUnitKey("LiveRevenueLazyInitUnit", 15);
    public static final LiveInitUnitKey LiveInitLiveIOTask = new LiveInitUnitKey("LiveInitLiveIOTask", 16);
    public static final LiveInitUnitKey LiveEnsureLazyUnit = new LiveInitUnitKey("LiveEnsureLazyUnit", 17);

    public static final /* synthetic */ LiveInitUnitKey[] $values() {
        return new LiveInitUnitKey[]{LivePreinitUnit, LiveBaseinitUnit, LivePlayerInitUnit, LiveCommunityInitUnit, LiveInteractInitUnit, LiveMultiLinkInitUnit, LiveOpenPlatformInitUnit, LiveRevenueInitUnit, LiveOtherInitUnit, LiveOtherLazyInitUnit, LiveBroadcastInitUnit, LiveCompleteAfterInitUnit, LivesdkInitUnit, LiveInitLazyTaskUnit, LiveInitLazyTaskUnit_V2, LiveRevenueLazyInitUnit, LiveInitLiveIOTask, LiveEnsureLazyUnit};
    }

    public static EnumEntries<LiveInitUnitKey> getEntries() {
        return $ENTRIES;
    }

    public static LiveInitUnitKey[] values() {
        return (LiveInitUnitKey[]) $VALUES.clone();
    }

    static {
        LiveInitUnitKey[] liveInitUnitKeyArr$values = $values();
        $VALUES = liveInitUnitKeyArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(liveInitUnitKeyArr$values);
    }

    public static LiveInitUnitKey valueOf(String str) {
        return (LiveInitUnitKey) Enum.valueOf(LiveInitUnitKey.class, str);
    }

    public LiveInitUnitKey(String str, int i) {
    }
}
