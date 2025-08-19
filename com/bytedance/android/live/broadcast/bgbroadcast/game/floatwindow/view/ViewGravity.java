package com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view;

import X.C1458390nwg;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes25.dex */
public final class ViewGravity {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ViewGravity[] $VALUES;
    public static final ViewGravity LEFT;
    public static final ViewGravity RIGHT;
    public final int v;

    public static EnumEntries<ViewGravity> getEntries() {
        return $ENTRIES;
    }

    public final int getV() {
        return this.v;
    }

    public static ViewGravity[] values() {
        return (ViewGravity[]) $VALUES.clone();
    }

    public final ViewGravity against() {
        int i = C1458390nwg.LIZ[ordinal()];
        if (i != 1) {
            if (i == 2) {
                return LEFT;
            }
            throw new NoWhenBranchMatchedException();
        }
        return RIGHT;
    }

    static {
        ViewGravity viewGravity = new ViewGravity("LEFT", 0, 8388611);
        LEFT = viewGravity;
        ViewGravity viewGravity2 = new ViewGravity("RIGHT", 1, 8388613);
        RIGHT = viewGravity2;
        ViewGravity[] viewGravityArr = {viewGravity, viewGravity2};
        $VALUES = viewGravityArr;
        $ENTRIES = EnumEntriesKt.enumEntries(viewGravityArr);
    }

    public static ViewGravity valueOf(String str) {
        return (ViewGravity) Enum.valueOf(ViewGravity.class, str);
    }

    public ViewGravity(String str, int i, int i2) {
        this.v = i2;
    }
}
