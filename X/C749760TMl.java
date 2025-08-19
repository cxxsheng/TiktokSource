package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.session.pojo.SmartVideoModelSession;
import com.ss.android.ugc.aweme.session.pojo.SmartVideoModelSessionReference;
import com.ss.ugc.aweme.creative.SmartVideoModel;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TMl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C749760TMl {
    public static final SmartVideoModel LIZ(SmartVideoModelSession smartVideoModelSession) {
        Intrinsics.checkNotNullParameter(smartVideoModelSession, "<this>");
        SmartVideoModel smartVideoModel = new SmartVideoModel(new ArrayList(), new LinkedHashMap(), null, null, new ArrayList(), null, -1, false);
        smartVideoModel.setSvSelectedMedia(smartVideoModelSession.getSvSelectedMedia());
        smartVideoModel.setSvExtra(smartVideoModelSession.getSvExtra());
        String svRecommendTemplateList = smartVideoModelSession.getSvRecommendTemplateList();
        String str = "";
        if (svRecommendTemplateList == null) {
            svRecommendTemplateList = "";
        }
        smartVideoModel.setSvRecommendTemplateList(svRecommendTemplateList);
        String svSelectedTemplate = smartVideoModelSession.getSvSelectedTemplate();
        if (svSelectedTemplate == null) {
            svSelectedTemplate = "";
        }
        smartVideoModel.setSvSelectedTemplate(svSelectedTemplate);
        smartVideoModel.setSvSelectedTemplateMediaItemList(smartVideoModelSession.getSvSelectedTemplateMediaItemList());
        String svSelectedTemplateTextItemList = smartVideoModelSession.getSvSelectedTemplateTextItemList();
        if (svSelectedTemplateTextItemList != null) {
            str = svSelectedTemplateTextItemList;
        }
        smartVideoModel.setSvSelectedTemplateTextItemList(str);
        smartVideoModel.setSmartVideoType(smartVideoModelSession.getSmartVideoType());
        smartVideoModel.setSmartVideoMusicHasChanged(smartVideoModelSession.getSmartVideoMusicHasChanged());
        return smartVideoModel;
    }

    public static final void LIZIZ(SmartVideoModel smartVideoModel, String sessionId) {
        List<MediaModel> svSelectedMedia;
        Intrinsics.checkNotNullParameter(smartVideoModel, "<this>");
        if (sessionId != null && sessionId.length() != 0) {
            SmartVideoModelSessionReference smartVideoModelSessionReference = (SmartVideoModelSessionReference) C02ZG.LIZ(sessionId, SmartVideoModelSessionReference.class);
            smartVideoModelSessionReference.setSvSelectedMedia(smartVideoModel.getSvSelectedMedia());
            smartVideoModelSessionReference.setSvExtra(smartVideoModel.getSvExtra());
            String svRecommendTemplateList = smartVideoModel.getSvRecommendTemplateList();
            String str = "";
            if (svRecommendTemplateList == null) {
                svRecommendTemplateList = "";
            }
            smartVideoModelSessionReference.setSvRecommendTemplateList(svRecommendTemplateList);
            String svSelectedTemplate = smartVideoModel.getSvSelectedTemplate();
            if (svSelectedTemplate == null) {
                svSelectedTemplate = "";
            }
            smartVideoModelSessionReference.setSvSelectedTemplate(svSelectedTemplate);
            smartVideoModelSessionReference.setSvSelectedTemplateMediaItemList(smartVideoModel.getSvSelectedTemplateMediaItemList());
            String svSelectedTemplateTextItemList = smartVideoModel.getSvSelectedTemplateTextItemList();
            if (svSelectedTemplateTextItemList != null) {
                str = svSelectedTemplateTextItemList;
            }
            smartVideoModelSessionReference.setSvSelectedTemplateTextItemList(str);
            smartVideoModelSessionReference.setSmartVideoType(smartVideoModel.getSmartVideoType());
            smartVideoModelSessionReference.setSmartVideoMusicHasChanged(smartVideoModel.getSmartVideoMusicHasChanged());
            String svSelectedTemplate2 = smartVideoModel.getSvSelectedTemplate();
            if (svSelectedTemplate2 != null && svSelectedTemplate2.length() > 0 && (svSelectedMedia = smartVideoModel.getSvSelectedMedia()) != null && (!svSelectedMedia.isEmpty())) {
                Keva keva = C749780TMn.LIZ;
                Intrinsics.checkNotNullParameter(sessionId, "sessionId");
                Keva keva2 = C749780TMn.LIZ;
                keva2.storeBoolean(sessionId, true);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(sessionId);
                sb.append("_key");
                keva2.storeString(StringBuilderCache.release(sb), C2325508x8.LIZJ(smartVideoModel));
            }
        }
    }
}
