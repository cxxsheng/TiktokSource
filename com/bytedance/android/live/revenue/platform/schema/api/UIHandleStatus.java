package com.bytedance.android.live.revenue.platform.schema.api;

import X.C21125717f2;
import X.C21125817f3;
import X.InterfaceC21125117ew;
import X.InterfaceC21126017f5;
import X.InterfaceC21248317yo;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public interface UIHandleStatus extends InterfaceC21248317yo<InterfaceC21125117ew> {
    public static final C21125717f2 LJLJJL = C21125717f2.LIZ;

    @JsonAdapter(FlexModelTypeAdapterFactory.class)
    public interface HybridStatus extends InterfaceC21248317yo<HybridStatus> {
        public static final C21125817f3 LJLJJI = C21125817f3.LIZ;

        int getType();

        void setFailedInfo(InterfaceC21126017f5 interfaceC21126017f5);

        void setType(int i);

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        public static final class HybridStatusType {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ HybridStatusType[] $VALUES;
            public static final HybridStatusType LOADED;
            public static final HybridStatusType LOADING;
            public static final HybridStatusType LOAD_FAILED;
            public static final HybridStatusType RELEASED;
            public final int tag;

            public static EnumEntries<HybridStatusType> getEntries() {
                return $ENTRIES;
            }

            public final int getTag() {
                return this.tag;
            }

            public static HybridStatusType[] values() {
                return (HybridStatusType[]) $VALUES.clone();
            }

            static {
                HybridStatusType hybridStatusType = new HybridStatusType("LOADING", 0, 0);
                LOADING = hybridStatusType;
                HybridStatusType hybridStatusType2 = new HybridStatusType("LOADED", 1, 1);
                LOADED = hybridStatusType2;
                HybridStatusType hybridStatusType3 = new HybridStatusType("LOAD_FAILED", 2, 2);
                LOAD_FAILED = hybridStatusType3;
                HybridStatusType hybridStatusType4 = new HybridStatusType("RELEASED", 3, 3);
                RELEASED = hybridStatusType4;
                HybridStatusType[] hybridStatusTypeArr = {hybridStatusType, hybridStatusType2, hybridStatusType3, hybridStatusType4};
                $VALUES = hybridStatusTypeArr;
                $ENTRIES = EnumEntriesKt.enumEntries(hybridStatusTypeArr);
            }

            public static HybridStatusType valueOf(String str) {
                return (HybridStatusType) Enum.valueOf(HybridStatusType.class, str);
            }

            public HybridStatusType(String str, int i, int i2) {
                this.tag = i2;
            }
        }
    }

    HybridStatus getHybridStatus();

    void setHybridStatus(HybridStatus hybridStatus);
}
