package X;

import com.bytedance.ug.sdk.luckydog.api.settings.ILuckyDogCommonSettingsService;

/* renamed from: X.1513, reason: invalid class name */
/* loaded from: classes37.dex */
public final /* synthetic */ class AnonymousClass1513 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ILuckyDogCommonSettingsService.Channel.values().length];
        LIZ = iArr;
        iArr[ILuckyDogCommonSettingsService.Channel.STATIC.ordinal()] = 1;
        iArr[ILuckyDogCommonSettingsService.Channel.DYNAMIC.ordinal()] = 2;
        iArr[ILuckyDogCommonSettingsService.Channel.POLL.ordinal()] = 3;
    }
}
