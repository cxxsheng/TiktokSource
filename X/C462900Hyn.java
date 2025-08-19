package X;

import com.bytedance.user.engagement.service.WidgetService;

/* renamed from: X.0Hyn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public /* synthetic */ class C462900Hyn {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[WidgetService.IconWidgetAbilityStatus.values().length];
        iArr[WidgetService.IconWidgetAbilityStatus.NOT_ENABLE.ordinal()] = 1;
        iArr[WidgetService.IconWidgetAbilityStatus.ICON_START_INTENT_NOT_INJECT.ordinal()] = 2;
        iArr[WidgetService.IconWidgetAbilityStatus.SETTINGS_NOT_READY.ordinal()] = 3;
        iArr[WidgetService.IconWidgetAbilityStatus.NOT_SUPPORT.ordinal()] = 4;
        LIZ = iArr;
    }
}
