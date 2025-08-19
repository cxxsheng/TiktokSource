package com.bytedance.android.ec.host.api.search;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class MALLSCENE {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MALLSCENE[] $VALUES;
    public static final MALLSCENE MALLSCENE_FULL_LYNX;
    public static final MALLSCENE MALLSCENE_FULL_NATIVE;
    public static final MALLSCENE MALLSCENE_HALF_LYNX;
    public static final MALLSCENE MALLSCENE_NATIVE;
    public static final MALLSCENE MALLSCENE_ORDER_LIST;
    public static final MALLSCENE MALLSCENE_PROFILE;
    public static final MALLSCENE MALLSCENE_UNKNOWN;
    public final String value;

    public static EnumEntries<MALLSCENE> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static MALLSCENE[] values() {
        return (MALLSCENE[]) $VALUES.clone();
    }

    static {
        MALLSCENE mallscene = new MALLSCENE("MALLSCENE_NATIVE", 0, "native");
        MALLSCENE_NATIVE = mallscene;
        MALLSCENE mallscene2 = new MALLSCENE("MALLSCENE_HALF_LYNX", 1, "half_lynx");
        MALLSCENE_HALF_LYNX = mallscene2;
        MALLSCENE mallscene3 = new MALLSCENE("MALLSCENE_FULL_NATIVE", 2, "full_native");
        MALLSCENE_FULL_NATIVE = mallscene3;
        MALLSCENE mallscene4 = new MALLSCENE("MALLSCENE_FULL_LYNX", 3, "full_lynx");
        MALLSCENE_FULL_LYNX = mallscene4;
        MALLSCENE mallscene5 = new MALLSCENE("MALLSCENE_ORDER_LIST", 4, "order_list");
        MALLSCENE_ORDER_LIST = mallscene5;
        MALLSCENE mallscene6 = new MALLSCENE("MALLSCENE_PROFILE", 5, "profile");
        MALLSCENE_PROFILE = mallscene6;
        MALLSCENE mallscene7 = new MALLSCENE("MALLSCENE_UNKNOWN", 6, "unknown");
        MALLSCENE_UNKNOWN = mallscene7;
        MALLSCENE[] mallsceneArr = {mallscene, mallscene2, mallscene3, mallscene4, mallscene5, mallscene6, mallscene7};
        $VALUES = mallsceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(mallsceneArr);
    }

    public static MALLSCENE valueOf(String str) {
        return (MALLSCENE) Enum.valueOf(MALLSCENE.class, str);
    }

    public MALLSCENE(String str, int i, String str2) {
        this.value = str2;
    }
}
