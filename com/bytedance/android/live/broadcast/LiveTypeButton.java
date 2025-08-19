package com.bytedance.android.live.broadcast;

import X.AbstractC1444290nZw;
import X.C1444300nZx;
import X.C1444310nZy;
import X.C1444320nZz;
import X.C1444340na1;
import X.C1444350na2;
import X.C1444360na3;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.ss.android.ugc.aweme.R;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes25.dex */
public final class LiveTypeButton {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LiveTypeButton[] $VALUES;
    public static final LiveTypeButton AUDIO;
    public static final LiveTypeButton DAILY;
    public static final LiveTypeButton MEDIA;
    public static final LiveTypeButton SCREEN_SHOT;
    public static final LiveTypeButton THIRD_PARTY;
    public static final LiveTypeButton VIDEO;
    public final LiveMode liveMode;
    public String remoteTitle;
    public final int selectedDrawableId;
    public final int titleId;
    public final AbstractC1444290nZw titleType;
    public final int unselectedDrawableId;

    public LiveTypeButton() {
        throw null;
    }

    public static EnumEntries<LiveTypeButton> getEntries() {
        return $ENTRIES;
    }

    public final LiveMode getLiveMode() {
        return this.liveMode;
    }

    public final String getRemoteTitle() {
        return this.remoteTitle;
    }

    public final int getSelectedDrawableId() {
        return this.selectedDrawableId;
    }

    public final int getTitleId() {
        return this.titleId;
    }

    public final AbstractC1444290nZw getTitleType() {
        return this.titleType;
    }

    public final int getUnselectedDrawableId() {
        return this.unselectedDrawableId;
    }

    public static LiveTypeButton[] values() {
        return (LiveTypeButton[]) $VALUES.clone();
    }

    static {
        LiveMode liveMode = LiveMode.VIDEO;
        LiveTypeButton liveTypeButton = new LiveTypeButton("DAILY", 0, liveMode, C1444350na2.LIZJ, R.drawable.__res_0x7f086625, R.drawable.__res_0x7f086626, R.string.__res_0x7f11a7ba, null, 32, null);
        DAILY = liveTypeButton;
        LiveTypeButton liveTypeButton2 = new LiveTypeButton("VIDEO", 1, liveMode, C1444360na3.LIZJ, R.drawable.__res_0x7f086625, R.drawable.__res_0x7f086626, R.string.__res_0x7f11b222, null, 32, null);
        VIDEO = liveTypeButton2;
        LiveTypeButton liveTypeButton3 = new LiveTypeButton("MEDIA", 2, LiveMode.MEDIA, C1444320nZz.LIZJ, R.drawable.__res_0x7f086625, R.drawable.__res_0x7f086626, R.string.__res_0x7f11b222, null, 32, null);
        MEDIA = liveTypeButton3;
        LiveTypeButton liveTypeButton4 = new LiveTypeButton("AUDIO", 3, LiveMode.AUDIO, C1444340na1.LIZJ, R.drawable.__res_0x7f0865de, R.drawable.__res_0x7f0865df, R.string.__res_0x7f11906c, null, 32, null);
        AUDIO = liveTypeButton4;
        LiveTypeButton liveTypeButton5 = new LiveTypeButton("SCREEN_SHOT", 4, LiveMode.SCREEN_RECORD, C1444300nZx.LIZJ, R.drawable.__res_0x7f08661c, R.drawable.__res_0x7f08661d, R.string.__res_0x7f11aea2, null, 32, null);
        SCREEN_SHOT = liveTypeButton5;
        LiveTypeButton liveTypeButton6 = new LiveTypeButton("THIRD_PARTY", 5, LiveMode.THIRD_PARTY, C1444310nZy.LIZJ, R.drawable.__res_0x7f0865f7, R.drawable.__res_0x7f0865f8, R.string.__res_0x7f11b152, null, 32, null);
        THIRD_PARTY = liveTypeButton6;
        LiveTypeButton[] liveTypeButtonArr = {liveTypeButton, liveTypeButton2, liveTypeButton3, liveTypeButton4, liveTypeButton5, liveTypeButton6};
        $VALUES = liveTypeButtonArr;
        $ENTRIES = EnumEntriesKt.enumEntries(liveTypeButtonArr);
    }

    public final void setRemoteTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.remoteTitle = str;
    }

    public static LiveTypeButton valueOf(String str) {
        return (LiveTypeButton) Enum.valueOf(LiveTypeButton.class, str);
    }

    public LiveTypeButton(String str, int i, LiveMode liveMode, AbstractC1444290nZw abstractC1444290nZw, int i2, int i3, int i4, String str2, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        str2 = (i5 & 32) != 0 ? "" : str2;
        this.liveMode = liveMode;
        this.titleType = abstractC1444290nZw;
        this.selectedDrawableId = i2;
        this.unselectedDrawableId = i3;
        this.titleId = i4;
        this.remoteTitle = str2;
    }
}
