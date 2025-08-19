package com.bytedance.android.gamecp.base.core.service.depend;

import X.C1791210wbU;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes30.dex */
public final class GameRelatePackageSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GameRelatePackageSource[] $VALUES;
    public static final GameRelatePackageSource CLOUD_GAME;
    public static final C1791210wbU Companion;
    public static final GameRelatePackageSource IN_PROMOTE_ICON;
    public static final GameRelatePackageSource OUT_PROMOTE_ICON;
    public static final GameRelatePackageSource PROMOTE_DETAIL;
    public static final GameRelatePackageSource VIDEO_ANCHOR;
    public final String source;

    public static EnumEntries<GameRelatePackageSource> getEntries() {
        return $ENTRIES;
    }

    public final String getSource() {
        return this.source;
    }

    public static GameRelatePackageSource[] values() {
        return (GameRelatePackageSource[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0wbU] */
    static {
        GameRelatePackageSource gameRelatePackageSource = new GameRelatePackageSource("VIDEO_ANCHOR", 0, "anchor_show");
        VIDEO_ANCHOR = gameRelatePackageSource;
        GameRelatePackageSource gameRelatePackageSource2 = new GameRelatePackageSource("OUT_PROMOTE_ICON", 1, "out_promote_icon");
        OUT_PROMOTE_ICON = gameRelatePackageSource2;
        GameRelatePackageSource gameRelatePackageSource3 = new GameRelatePackageSource("IN_PROMOTE_ICON", 2, "in_promote_icon");
        IN_PROMOTE_ICON = gameRelatePackageSource3;
        GameRelatePackageSource gameRelatePackageSource4 = new GameRelatePackageSource("PROMOTE_DETAIL", 3, "promote_detail");
        PROMOTE_DETAIL = gameRelatePackageSource4;
        GameRelatePackageSource gameRelatePackageSource5 = new GameRelatePackageSource("CLOUD_GAME", 4, "cloud_game");
        CLOUD_GAME = gameRelatePackageSource5;
        GameRelatePackageSource[] gameRelatePackageSourceArr = {gameRelatePackageSource, gameRelatePackageSource2, gameRelatePackageSource3, gameRelatePackageSource4, gameRelatePackageSource5};
        $VALUES = gameRelatePackageSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(gameRelatePackageSourceArr);
        Companion = new Object() { // from class: X.0wbU
        };
    }

    public static GameRelatePackageSource valueOf(String str) {
        return (GameRelatePackageSource) Enum.valueOf(GameRelatePackageSource.class, str);
    }

    public GameRelatePackageSource(String str, int i, String str2) {
        this.source = str2;
    }
}
