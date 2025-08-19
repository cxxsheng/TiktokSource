package X;

import com.bytedance.android.ec.hybrid.data.entity.ECHybridNetworkVO;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.shopping.api.mall.model.HomePageBffDTO;
import com.bytedance.android.shopping.api.mall.model.HomePageDTO;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS143S1200000_14;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Moa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C583970Moa extends AbstractC583960MoZ<HomePageDTO> {
    public static final /* synthetic */ int LJIIIZ = 0;

    public C583970Moa() {
        super(HomePageDTO.class);
    }

    @Override // X.AbstractC583960MoZ
    public final HomePageDTO LIZJ(List dataList) {
        HomePageBffDTO bff;
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        Lazy lazy = ECMallLogUtil.LIZ;
        C588560Mvz c588560Mvz = C588560Mvz.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECMallHomepageChunkedDataProcessor#mergeChunkedData()@");
        sb.append(hashCode());
        sb.append(", start");
        ECMallLogUtil.LIZLLL(c588560Mvz, StringBuilderCache.release(sb));
        List<HomePageDTO> listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(dataList);
        if (!listFilterNotNull.isEmpty()) {
            if (listFilterNotNull.size() != 2) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("ECMallHomepageChunkedDataProcessor#mergeChunkedData(), chunkedDataList#size = ");
                sb2.append(listFilterNotNull.size());
                EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb2));
            }
            HomePageDTO homePageDTO = null;
            HomePageDTO homePageDTO2 = null;
            for (HomePageDTO homePageDTO3 : listFilterNotNull) {
                if (homePageDTO == null && Intrinsics.areEqual(homePageDTO3.getChunkedSection(), "rendering_data") && (bff = homePageDTO3.getBff()) != null && bff.getFeed() != null) {
                    homePageDTO = homePageDTO3;
                }
                if (homePageDTO2 == null && Intrinsics.areEqual(homePageDTO3.getChunkedSection(), "tracking_data") && homePageDTO3.getChunkDataList() != null) {
                    homePageDTO2 = homePageDTO3;
                }
            }
            if (homePageDTO == null) {
                EnsureManager.ensureNotReachHere("ECMallHomepageChunkedDataProcessor#mergeChunkedData(), draw data is null ");
            } else {
                C583560Mnv.LIZ(homePageDTO, homePageDTO2);
                return homePageDTO;
            }
        }
        return null;
    }

    @Override // X.AbstractC583960MoZ
    public final Object LIZIZ(ECHybridNetworkVO networkVO, Object obj, String result) {
        HomePageDTO homePageDTO = (HomePageDTO) obj;
        Intrinsics.checkNotNullParameter(networkVO, "networkVO");
        Intrinsics.checkNotNullParameter(result, "result");
        if (homePageDTO == null) {
            return null;
        }
        C5643021u.LIZIZ(new ALambdaS143S1200000_14(networkVO, result, homePageDTO, 19));
        return homePageDTO;
    }
}
