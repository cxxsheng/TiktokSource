package com.bytedance.alligator.tools.now.camera.enums;

import X.C1769760w2t;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes30.dex */
public final class NowCameraFacing {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NowCameraFacing[] $VALUES;
    public static final C1769760w2t Companion;
    public static final NowCameraFacing Front;
    public static final NowCameraFacing Rear;
    public static final NowCameraFacing RearWide;
    public final int code;
    public final boolean isBack;
    public final String mobDesc;

    public static EnumEntries<NowCameraFacing> getEntries() {
        return $ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }

    public final String getMobDesc() {
        return this.mobDesc;
    }

    public final boolean isBack() {
        return this.isBack;
    }

    public static NowCameraFacing[] values() {
        return (NowCameraFacing[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0w2t] */
    static {
        NowCameraFacing nowCameraFacing = new NowCameraFacing(0, 0, "Rear", "back", true);
        Rear = nowCameraFacing;
        NowCameraFacing nowCameraFacing2 = new NowCameraFacing(1, 1, "Front", "front", false);
        Front = nowCameraFacing2;
        NowCameraFacing nowCameraFacing3 = new NowCameraFacing(2, 2, "RearWide", "back", true);
        RearWide = nowCameraFacing3;
        NowCameraFacing[] nowCameraFacingArr = {nowCameraFacing, nowCameraFacing2, nowCameraFacing3};
        $VALUES = nowCameraFacingArr;
        $ENTRIES = EnumEntriesKt.enumEntries(nowCameraFacingArr);
        Companion = new Object() { // from class: X.0w2t
        };
    }

    public static NowCameraFacing valueOf(String str) {
        return (NowCameraFacing) Enum.valueOf(NowCameraFacing.class, str);
    }

    public NowCameraFacing(int i, int i2, String str, String str2, boolean z) {
        this.code = i2;
        this.isBack = z;
        this.mobDesc = str2;
    }
}
