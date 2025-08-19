package com.bytedance.android.ec.sdk.helper;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ECommerceScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ECommerceScene[] $VALUES;
    public static final ECommerceScene COMMENT;
    public static final ECommerceScene SHARE_DURATION_MONITOR;
    public static final ECommerceScene SHARE_VERIFY_SCHEMA;
    public static final ECommerceScene Share;
    public static final ECommerceScene WERITE_COMMENT;
    public final String tag;

    public static EnumEntries<ECommerceScene> getEntries() {
        return $ENTRIES;
    }

    public final String getTag() {
        return this.tag;
    }

    public static ECommerceScene[] values() {
        return (ECommerceScene[]) $VALUES.clone();
    }

    static {
        ECommerceScene eCommerceScene = new ECommerceScene("COMMENT", 0, "Comment");
        COMMENT = eCommerceScene;
        ECommerceScene eCommerceScene2 = new ECommerceScene("WERITE_COMMENT", 1, "WriteComment");
        WERITE_COMMENT = eCommerceScene2;
        ECommerceScene eCommerceScene3 = new ECommerceScene("SHARE_VERIFY_SCHEMA", 2, "Share_Verify_Schema");
        SHARE_VERIFY_SCHEMA = eCommerceScene3;
        ECommerceScene eCommerceScene4 = new ECommerceScene("SHARE_DURATION_MONITOR", 3, "Share_Duration_Monitor");
        SHARE_DURATION_MONITOR = eCommerceScene4;
        ECommerceScene eCommerceScene5 = new ECommerceScene("Share", 4, "Ecommerce_Share");
        Share = eCommerceScene5;
        ECommerceScene[] eCommerceSceneArr = {eCommerceScene, eCommerceScene2, eCommerceScene3, eCommerceScene4, eCommerceScene5};
        $VALUES = eCommerceSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(eCommerceSceneArr);
    }

    public static ECommerceScene valueOf(String str) {
        return (ECommerceScene) Enum.valueOf(ECommerceScene.class, str);
    }

    public ECommerceScene(String str, int i, String str2) {
        this.tag = str2;
    }
}
