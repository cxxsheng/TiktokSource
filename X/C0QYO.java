package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.poi.service.IPoiMediaManageService;
import com.ss.android.ugc.aweme.poi.services.PoiMediaManageService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPackMode;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.PoiInfo;
import com.ss.ugc.aweme.poi.POIModel;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0QYO, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QYO {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(CreationData creationData, List packDataList) {
        String albumWithCamera;
        IPoiMediaManageService iPoiMediaManageServiceLIZJ;
        String albumWithCamera2;
        BizData bizData;
        PoiInfo poi;
        Intrinsics.checkNotNullParameter(packDataList, "packDataList");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        if (!C01GL.LIZ()) {
            POIModel pOIModel = creationData.getPOIModel();
            if (pOIModel != null) {
                albumWithCamera = pOIModel.getAlbumWithCamera();
            } else {
                albumWithCamera = null;
            }
            if (!Intrinsics.areEqual(albumWithCamera, ProfileManager.VERSION)) {
                Creation creation = creationData.getCreation();
                if (creation != null && (bizData = creation.getBizData()) != null && (poi = bizData.getPoi()) != null) {
                    albumWithCamera2 = poi.getAlbumWithCamera();
                } else {
                    albumWithCamera2 = null;
                }
                if (!Intrinsics.areEqual(albumWithCamera2, ProfileManager.VERSION)) {
                    return;
                }
            }
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPoiMediaManageService.class, false);
            if (serviceFromMap != null) {
                iPoiMediaManageServiceLIZJ = (IPoiMediaManageService) serviceFromMap;
            } else {
                iPoiMediaManageServiceLIZJ = PoiMediaManageService.LIZJ();
            }
            if (iPoiMediaManageServiceLIZJ == null) {
                return;
            }
            iPoiMediaManageServiceLIZJ.clear();
            Iterator it = packDataList.iterator();
            while (it.hasNext()) {
                InfiniPackData infiniPackData = (InfiniPackData) it.next();
                InfiniClipOriginalData infiniClipOriginalData = (InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) infiniPackData.getOriginDataList());
                String originResourcePath = infiniClipOriginalData.getOriginResourcePath();
                if (infiniPackData.getMode() == InfiniPackMode.SINGLE_VIDEO && StringsKt__StringsJVMKt.startsWith$default(originResourcePath, "/data/", false, 2, null) && !InfiniPackDataReviewerExtKt.LJJJJLL(infiniPackData)) {
                    iPoiMediaManageServiceLIZJ.LIZ(infiniClipOriginalData, originResourcePath);
                }
            }
        }
    }
}
