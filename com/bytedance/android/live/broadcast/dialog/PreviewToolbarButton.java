package com.bytedance.android.live.broadcast.dialog;

import com.ss.android.ugc.aweme.R;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes25.dex */
public final class PreviewToolbarButton {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PreviewToolbarButton[] $VALUES;
    public static final PreviewToolbarButton AUDIO_THEME;
    public static final PreviewToolbarButton BEAUTY;
    public static final PreviewToolbarButton CHORUS_MODE;
    public static final PreviewToolbarButton DECORATION;
    public static final PreviewToolbarButton FANS_ENVELOPE;
    public static final PreviewToolbarButton GESTURE_MAGIC;
    public static final PreviewToolbarButton GIFT_MENU;
    public static final PreviewToolbarButton GIFT_VOTE;
    public static final PreviewToolbarButton KTV;
    public static final PreviewToolbarButton KTV_MODE;
    public static final PreviewToolbarButton LOTTERY;
    public static final PreviewToolbarButton RADIO_MODE;
    public static final PreviewToolbarButton SOUND_EFFECT;
    public static final PreviewToolbarButton STICKER;
    public static final PreviewToolbarButton TALK_ROOM_MODE;
    public static final PreviewToolbarButton WISH;
    public final int iconDrawableId;
    public final int textId;

    public static EnumEntries<PreviewToolbarButton> getEntries() {
        return $ENTRIES;
    }

    public final int getIconDrawableId() {
        return this.iconDrawableId;
    }

    public final int getTextId() {
        return this.textId;
    }

    public static PreviewToolbarButton[] values() {
        return (PreviewToolbarButton[]) $VALUES.clone();
    }

    static {
        PreviewToolbarButton previewToolbarButton = new PreviewToolbarButton("KTV", 0, R.drawable.__res_0x7f087047, R.string.__res_0x7f11aca3);
        KTV = previewToolbarButton;
        PreviewToolbarButton previewToolbarButton2 = new PreviewToolbarButton("GIFT_VOTE", 1, R.drawable.__res_0x7f087045, R.string.__res_0x7f11aca1);
        GIFT_VOTE = previewToolbarButton2;
        PreviewToolbarButton previewToolbarButton3 = new PreviewToolbarButton("LOTTERY", 2, R.drawable.__res_0x7f087048, R.string.__res_0x7f11aca7);
        LOTTERY = previewToolbarButton3;
        PreviewToolbarButton previewToolbarButton4 = new PreviewToolbarButton("WISH", 3, R.drawable.__res_0x7f087046, R.string.__res_0x7f11acaf);
        WISH = previewToolbarButton4;
        PreviewToolbarButton previewToolbarButton5 = new PreviewToolbarButton("FANS_ENVELOPE", 4, R.drawable.__res_0x7f085f76, R.string.__res_0x7f11ac9e);
        FANS_ENVELOPE = previewToolbarButton5;
        PreviewToolbarButton previewToolbarButton6 = new PreviewToolbarButton("GIFT_MENU", 5, R.drawable.__res_0x7f087044, R.string.__res_0x7f11aca0);
        GIFT_MENU = previewToolbarButton6;
        PreviewToolbarButton previewToolbarButton7 = new PreviewToolbarButton("BEAUTY", 6, R.drawable.__res_0x7f0868f4, R.string.__res_0x7f11ac98);
        BEAUTY = previewToolbarButton7;
        PreviewToolbarButton previewToolbarButton8 = new PreviewToolbarButton("STICKER", 7, R.drawable.__res_0x7f086bbe, R.string.__res_0x7f11ac9d);
        STICKER = previewToolbarButton8;
        PreviewToolbarButton previewToolbarButton9 = new PreviewToolbarButton("AUDIO_THEME", 8, R.drawable.__res_0x7f087213, R.string.__res_0x7f11ac97);
        AUDIO_THEME = previewToolbarButton9;
        PreviewToolbarButton previewToolbarButton10 = new PreviewToolbarButton("DECORATION", 9, R.drawable.__res_0x7f08693d, R.string.__res_0x7f11acad);
        DECORATION = previewToolbarButton10;
        PreviewToolbarButton previewToolbarButton11 = new PreviewToolbarButton("GESTURE_MAGIC", 10, R.drawable.__res_0x7f0869ad, R.string.__res_0x7f11ac9f);
        GESTURE_MAGIC = previewToolbarButton11;
        PreviewToolbarButton previewToolbarButton12 = new PreviewToolbarButton("SOUND_EFFECT", 11, R.drawable.__res_0x7f086bab, R.string.__res_0x7f11acac);
        SOUND_EFFECT = previewToolbarButton12;
        PreviewToolbarButton previewToolbarButton13 = new PreviewToolbarButton("TALK_ROOM_MODE", 12, R.drawable.__res_0x7f087038, R.string.__res_0x7f11acae);
        TALK_ROOM_MODE = previewToolbarButton13;
        PreviewToolbarButton previewToolbarButton14 = new PreviewToolbarButton("KTV_MODE", 13, R.drawable.__res_0x7f087036, R.string.__res_0x7f11aca4);
        KTV_MODE = previewToolbarButton14;
        PreviewToolbarButton previewToolbarButton15 = new PreviewToolbarButton("CHORUS_MODE", 14, R.drawable.__res_0x7f087035, R.string.__res_0x7f11ac99);
        CHORUS_MODE = previewToolbarButton15;
        PreviewToolbarButton previewToolbarButton16 = new PreviewToolbarButton("RADIO_MODE", 15, R.drawable.__res_0x7f087037, R.string.__res_0x7f11acaa);
        RADIO_MODE = previewToolbarButton16;
        PreviewToolbarButton[] previewToolbarButtonArr = {previewToolbarButton, previewToolbarButton2, previewToolbarButton3, previewToolbarButton4, previewToolbarButton5, previewToolbarButton6, previewToolbarButton7, previewToolbarButton8, previewToolbarButton9, previewToolbarButton10, previewToolbarButton11, previewToolbarButton12, previewToolbarButton13, previewToolbarButton14, previewToolbarButton15, previewToolbarButton16};
        $VALUES = previewToolbarButtonArr;
        $ENTRIES = EnumEntriesKt.enumEntries(previewToolbarButtonArr);
    }

    public static PreviewToolbarButton valueOf(String str) {
        return (PreviewToolbarButton) Enum.valueOf(PreviewToolbarButton.class, str);
    }

    public PreviewToolbarButton(String str, int i, int i2, int i3) {
        this.iconDrawableId = i2;
        this.textId = i3;
    }
}
