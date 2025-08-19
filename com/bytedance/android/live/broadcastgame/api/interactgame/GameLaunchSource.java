package com.bytedance.android.live.broadcastgame.api.interactgame;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes25.dex */
public final class GameLaunchSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GameLaunchSource[] $VALUES;
    public static final GameLaunchSource GamePromote;
    public static final GameLaunchSource Invite;
    public static final GameLaunchSource Panel;
    public static final GameLaunchSource Scan;
    public final long source;

    public static EnumEntries<GameLaunchSource> getEntries() {
        return $ENTRIES;
    }

    public final long getSource() {
        return this.source;
    }

    public static GameLaunchSource[] values() {
        return (GameLaunchSource[]) $VALUES.clone();
    }

    static {
        GameLaunchSource gameLaunchSource = new GameLaunchSource("Panel", 0, 1L);
        Panel = gameLaunchSource;
        GameLaunchSource gameLaunchSource2 = new GameLaunchSource("Scan", 1, 2L);
        Scan = gameLaunchSource2;
        GameLaunchSource gameLaunchSource3 = new GameLaunchSource("GamePromote", 2, 3L);
        GamePromote = gameLaunchSource3;
        GameLaunchSource gameLaunchSource4 = new GameLaunchSource("Invite", 3, 9L);
        Invite = gameLaunchSource4;
        GameLaunchSource[] gameLaunchSourceArr = {gameLaunchSource, gameLaunchSource2, gameLaunchSource3, gameLaunchSource4};
        $VALUES = gameLaunchSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(gameLaunchSourceArr);
    }

    public static GameLaunchSource valueOf(String str) {
        return (GameLaunchSource) Enum.valueOf(GameLaunchSource.class, str);
    }

    public GameLaunchSource(String str, int i, long j) {
        this.source = j;
    }
}
