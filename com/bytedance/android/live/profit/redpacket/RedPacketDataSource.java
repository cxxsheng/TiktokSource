package com.bytedance.android.live.profit.redpacket;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class RedPacketDataSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RedPacketDataSource[] $VALUES;
    public static final RedPacketDataSource API = new RedPacketDataSource("API", 0);
    public static final RedPacketDataSource IM = new RedPacketDataSource("IM", 1);

    public static final /* synthetic */ RedPacketDataSource[] $values() {
        return new RedPacketDataSource[]{API, IM};
    }

    public static EnumEntries<RedPacketDataSource> getEntries() {
        return $ENTRIES;
    }

    public static RedPacketDataSource[] values() {
        return (RedPacketDataSource[]) $VALUES.clone();
    }

    static {
        RedPacketDataSource[] redPacketDataSourceArr$values = $values();
        $VALUES = redPacketDataSourceArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(redPacketDataSourceArr$values);
    }

    public static RedPacketDataSource valueOf(String str) {
        return (RedPacketDataSource) Enum.valueOf(RedPacketDataSource.class, str);
    }

    public RedPacketDataSource(String str, int i) {
    }
}
