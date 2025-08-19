package com.bytedance.android.live.revlink.impl.pk.service;

import com.bytedance.android.live.revlink.impl.audience.SeiLoadPkSource;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes39.dex */
public interface IPkAudienceLoadService {
    void reset();

    void rz0(String str, SeiLoadPkSource seiLoadPkSource);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class LoadType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ LoadType[] $VALUES;
        public static final LoadType MessageLoad;
        public static final LoadType OTHER;
        public static final LoadType RoomSyncLoad;
        public static final LoadType SEILoad;
        public final String type;

        public static EnumEntries<LoadType> getEntries() {
            return $ENTRIES;
        }

        public final String getType() {
            return this.type;
        }

        public static LoadType[] values() {
            return (LoadType[]) $VALUES.clone();
        }

        static {
            LoadType loadType = new LoadType("MessageLoad", 0, "MessageLoad");
            MessageLoad = loadType;
            LoadType loadType2 = new LoadType("RoomSyncLoad", 1, "RoomSyncLoad");
            RoomSyncLoad = loadType2;
            LoadType loadType3 = new LoadType("SEILoad", 2, "SEILoad");
            SEILoad = loadType3;
            LoadType loadType4 = new LoadType("OTHER", 3, "Other");
            OTHER = loadType4;
            LoadType[] loadTypeArr = {loadType, loadType2, loadType3, loadType4};
            $VALUES = loadTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(loadTypeArr);
        }

        public static LoadType valueOf(String str) {
            return (LoadType) Enum.valueOf(LoadType.class, str);
        }

        public LoadType(String str, int i, String str2) {
            this.type = str2;
        }
    }
}
