package X;

import com.bytedance.android.livesdk.gift.model.SeriesGiftsInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AIr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C264660AIr {
    public static final boolean LIZ(SeriesGiftsInfo seriesGiftsInfo, SeriesGiftsInfo seriesGiftsInfo2) {
        Intrinsics.checkNotNullParameter(seriesGiftsInfo, "<this>");
        if (seriesGiftsInfo == seriesGiftsInfo2) {
            return true;
        }
        if ((seriesGiftsInfo2 instanceof SeriesGiftsInfo) && Intrinsics.areEqual(seriesGiftsInfo.getName(), seriesGiftsInfo2.getName()) && seriesGiftsInfo.getFullSend() == seriesGiftsInfo2.getFullSend() && Intrinsics.areEqual(seriesGiftsInfo.getSeriesGiftList(), seriesGiftsInfo2.getSeriesGiftList())) {
            return true;
        }
        return false;
    }
}
