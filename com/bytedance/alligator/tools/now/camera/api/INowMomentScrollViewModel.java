package com.bytedance.alligator.tools.now.camera.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes22.dex */
public interface INowMomentScrollViewModel {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class FloorType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ FloorType[] $VALUES;
        public static final FloorType AGGREGATION;
        public static final FloorType CAMERA;
        public static final FloorType FEED;

        public static EnumEntries<FloorType> getEntries() {
            return $ENTRIES;
        }

        public static FloorType[] values() {
            return (FloorType[]) $VALUES.clone();
        }

        static {
            FloorType floorType = new FloorType("CAMERA", 0);
            CAMERA = floorType;
            FloorType floorType2 = new FloorType("FEED", 1);
            FEED = floorType2;
            FloorType floorType3 = new FloorType("AGGREGATION", 2);
            AGGREGATION = floorType3;
            FloorType[] floorTypeArr = {floorType, floorType2, floorType3};
            $VALUES = floorTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(floorTypeArr);
        }

        public static FloorType valueOf(String str) {
            return (FloorType) Enum.valueOf(FloorType.class, str);
        }

        public FloorType(String str, int i) {
        }
    }
}
