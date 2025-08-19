package com.bytedance.alligator.tools.now.camera.shoot.permission;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class ViewShape {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ViewShape[] $VALUES;
    public static final ViewShape Circle;
    public static final ViewShape Rectangle;

    public static EnumEntries<ViewShape> getEntries() {
        return $ENTRIES;
    }

    public static ViewShape[] values() {
        return (ViewShape[]) $VALUES.clone();
    }

    static {
        ViewShape viewShape = new ViewShape("Circle", 0);
        Circle = viewShape;
        ViewShape viewShape2 = new ViewShape("Rectangle", 1);
        Rectangle = viewShape2;
        ViewShape[] viewShapeArr = {viewShape, viewShape2};
        $VALUES = viewShapeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(viewShapeArr);
    }

    public static ViewShape valueOf(String str) {
        return (ViewShape) Enum.valueOf(ViewShape.class, str);
    }

    public ViewShape(String str, int i) {
    }
}
