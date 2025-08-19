package X;

import com.ss.android.ugc.aweme.aigc.AIGCResourceMapKey;
import com.ss.android.ugc.aweme.aigc.model.monitor.AIGCBusinessMobParams;
import com.ss.android.ugc.aweme.aigc.model.monitor.AIGCMobParams;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcMediaEnum;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcResource;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GJq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C417790GJq {
    public static void LIZ(AIGCMobParams mobParams, AigcProcessResponse aigcProcessResponse) {
        AigcMediaEnum aigcMediaEnum;
        List<AigcResource> list;
        Map<String, List<AigcResource>> resourceMapImpl;
        int size;
        List<AigcResource> list2;
        Map<String, List<AigcResource>> resourceMapImpl2;
        List<AigcResource> list3;
        List<AigcResource> list4;
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        if (aigcProcessResponse != null) {
            AIGCBusinessMobParams businessMobParams = mobParams.getBusinessMobParams();
            Map<String, List<AigcResource>> resourceMapImpl3 = aigcProcessResponse.getResourceMapImpl();
            int size2 = 0;
            if (resourceMapImpl3 != null && (list4 = resourceMapImpl3.get(AIGCResourceMapKey.LIVE_PHOTOS.getValue())) != null && (!list4.isEmpty())) {
                aigcMediaEnum = AigcMediaEnum.LivePhoto;
            } else {
                Map<String, List<AigcResource>> resourceMapImpl4 = aigcProcessResponse.getResourceMapImpl();
                if (resourceMapImpl4 != null && (list = resourceMapImpl4.get(AIGCResourceMapKey.VIDEOS.getValue())) != null && (!list.isEmpty())) {
                    aigcMediaEnum = AigcMediaEnum.Video;
                } else {
                    aigcMediaEnum = AigcMediaEnum.Image;
                }
            }
            businessMobParams.setAigcMediaEnum(aigcMediaEnum);
            Map<String, List<AigcResource>> resourceMapImpl5 = aigcProcessResponse.getResourceMapImpl();
            if ((resourceMapImpl5 != null && (list2 = resourceMapImpl5.get(AIGCResourceMapKey.VIDEOS.getValue())) != null) || ((resourceMapImpl = aigcProcessResponse.getResourceMapImpl()) != null && (list2 = resourceMapImpl.get(AIGCResourceMapKey.LIVE_PHOTOS.getValue())) != null)) {
                size = list2.size();
            } else {
                size = 0;
            }
            businessMobParams.setVideoCnt(size);
            Map<String, List<AigcResource>> resourceMapImpl6 = aigcProcessResponse.getResourceMapImpl();
            if ((resourceMapImpl6 != null && (list3 = resourceMapImpl6.get(AIGCResourceMapKey.IMAGES.getValue())) != null) || ((resourceMapImpl2 = aigcProcessResponse.getResourceMapImpl()) != null && (list3 = resourceMapImpl2.get(AIGCResourceMapKey.LIVE_PHOTOS.getValue())) != null)) {
                size2 = list3.size();
            }
            businessMobParams.setPicCnt(size2);
        }
    }
}
