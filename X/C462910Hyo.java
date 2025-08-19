package X;

import com.bytedance.user.engagement.common.settings.widget.WidgetAddAbilityType;

/* renamed from: X.0Hyo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C462910Hyo {
    public static WidgetAddAbilityType LIZ(int i) {
        WidgetAddAbilityType[] widgetAddAbilityTypeArrValues = WidgetAddAbilityType.values();
        int length = widgetAddAbilityTypeArrValues.length;
        int i2 = 0;
        while (i2 < length) {
            WidgetAddAbilityType widgetAddAbilityType = widgetAddAbilityTypeArrValues[i2];
            i2++;
            if (widgetAddAbilityType.getValue() == i) {
                return widgetAddAbilityType;
            }
        }
        return WidgetAddAbilityType.UNKNOWN;
    }
}
