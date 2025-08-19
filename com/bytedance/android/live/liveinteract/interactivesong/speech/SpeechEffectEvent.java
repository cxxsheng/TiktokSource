package com.bytedance.android.live.liveinteract.interactivesong.speech;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class SpeechEffectEvent {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SpeechEffectEvent[] $VALUES;
    public static final SpeechEffectEvent TYPE_DEFAULT;
    public final int value = 0;

    public static EnumEntries<SpeechEffectEvent> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static SpeechEffectEvent[] values() {
        return (SpeechEffectEvent[]) $VALUES.clone();
    }

    static {
        SpeechEffectEvent speechEffectEvent = new SpeechEffectEvent();
        TYPE_DEFAULT = speechEffectEvent;
        SpeechEffectEvent[] speechEffectEventArr = {speechEffectEvent};
        $VALUES = speechEffectEventArr;
        $ENTRIES = EnumEntriesKt.enumEntries(speechEffectEventArr);
    }

    public static SpeechEffectEvent valueOf(String str) {
        return (SpeechEffectEvent) Enum.valueOf(SpeechEffectEvent.class, str);
    }
}
