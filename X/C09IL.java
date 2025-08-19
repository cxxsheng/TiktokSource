package X;

import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.lvideo.EntItemStruct;
import com.ss.android.ugc.aweme.lvideo.theater.newui.model.EntBannerItemType;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.LVideoBriefStruct;
import com.ss.ugc.aweme.SeriesStructV2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09IL, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09IL {
    public static final EntBannerItemType LIZIZ(EntItemStruct entItemStruct) {
        Intrinsics.checkNotNullParameter(entItemStruct, "<this>");
        C09IM c09im = EntBannerItemType.Companion;
        Integer itemType = entItemStruct.getItemType();
        c09im.getClass();
        return C09IM.LIZ(itemType);
    }

    public static final EntBannerItemType LIZJ(EntItemStruct entItemStruct) {
        Intrinsics.checkNotNullParameter(entItemStruct, "<this>");
        C09IM c09im = EntBannerItemType.Companion;
        Integer itemType = entItemStruct.getItemType();
        c09im.getClass();
        return C09IM.LIZ(itemType);
    }

    public static final String LIZ(EntItemStruct entItemStruct) {
        AlbumInfoStruct albumInfoStruct;
        SeriesStructV2 seriesStructV2LIZ;
        Intrinsics.checkNotNullParameter(entItemStruct, "<this>");
        int i = C09IJ.LIZ[LIZIZ(entItemStruct).ordinal()];
        Long lValueOf = null;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return null;
                }
                ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
                if (iLiveOuterServiceLLLLLLIL != null) {
                    iLiveOuterServiceLLLLLLIL.LJZL();
                    lValueOf = Long.valueOf(C941340aUj.LIZ.getLiveSpuId(entItemStruct));
                }
                return String.valueOf(lValueOf);
            }
            C09IZ seriesStruct = entItemStruct.getSeriesStruct();
            if (seriesStruct == null || (seriesStructV2LIZ = seriesStruct.LIZ()) == null) {
                return null;
            }
            return seriesStructV2LIZ.seriesId;
        }
        LVideoBriefStruct lVideoBriefStruct = entItemStruct.getLVideoBriefStruct();
        if (lVideoBriefStruct == null || (albumInfoStruct = lVideoBriefStruct.albumInfo) == null) {
            return null;
        }
        return albumInfoStruct.albumId;
    }
}
