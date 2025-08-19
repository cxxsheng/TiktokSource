package com.bytedance.android.live.broadcast.model;

import X.C1443650nYu;
import X.C1443780nZ7;
import X.C1443790nZ8;
import java.util.Iterator;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes25.dex */
public final class AudioInteractMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AudioInteractMode[] $VALUES;
    public static final AudioInteractMode Chat;
    public static final AudioInteractMode Chorus;
    public static final C1443790nZ8 Companion;
    public static final AudioInteractMode KTV;
    public static final AudioInteractMode Radio;
    public static final AudioInteractMode VideoChat;
    public final int id;
    public final int linkMicScene;

    public static EnumEntries<AudioInteractMode> getEntries() {
        return $ENTRIES;
    }

    public final int getId() {
        return this.id;
    }

    public final int getLinkMicScene() {
        return this.linkMicScene;
    }

    public static AudioInteractMode[] values() {
        return (AudioInteractMode[]) $VALUES.clone();
    }

    static {
        AudioInteractMode audioInteractMode = new AudioInteractMode("Radio", 0, 1, 0);
        Radio = audioInteractMode;
        AudioInteractMode audioInteractMode2 = new AudioInteractMode("Chat", 1, 2, 5);
        Chat = audioInteractMode2;
        AudioInteractMode audioInteractMode3 = new AudioInteractMode("KTV", 2, 3, 9);
        KTV = audioInteractMode3;
        AudioInteractMode audioInteractMode4 = new AudioInteractMode("Chorus", 3, 4, 9);
        Chorus = audioInteractMode4;
        AudioInteractMode audioInteractMode5 = new AudioInteractMode("VideoChat", 4, 5, 12);
        VideoChat = audioInteractMode5;
        AudioInteractMode[] audioInteractModeArr = {audioInteractMode, audioInteractMode2, audioInteractMode3, audioInteractMode4, audioInteractMode5};
        $VALUES = audioInteractModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(audioInteractModeArr);
        Companion = new C1443790nZ8();
    }

    public final Challenge getChallenge() {
        Object next;
        Iterator<T> it = C1443650nYu.LIZ.getValue().LIZ().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((C1443780nZ7) next).LIZLLL() == this.id) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C1443780nZ7 c1443780nZ7 = (C1443780nZ7) next;
        if (c1443780nZ7 == null || c1443780nZ7.LIZ() <= 0) {
            return null;
        }
        return new Challenge(String.valueOf(c1443780nZ7.LIZ()), c1443780nZ7.LIZIZ(), c1443780nZ7.LIZJ());
    }

    public static AudioInteractMode valueOf(String str) {
        return (AudioInteractMode) Enum.valueOf(AudioInteractMode.class, str);
    }

    public AudioInteractMode(String str, int i, int i2, int i3) {
        this.id = i2;
        this.linkMicScene = i3;
    }
}
