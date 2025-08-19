package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.services.IAVMobService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.publish.ExtensionMisc;
import com.ss.android.ugc.aweme.services.publish.IExtensionEditModelDelegate;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16YX, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16YX {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(List list, ExtensionMisc extensionMisc) {
        int type;
        BaseShortVideoContext editModel;
        EditReportModel editReportModel;
        String contentSource;
        Intrinsics.checkNotNullParameter(extensionMisc, "extensionMisc");
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C1032070cr4 c1032070cr4 = (C1032070cr4) it.next();
                IAVMobService iAVMobServiceProvideMobService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).monitorService().provideMobService();
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                String creationId = extensionMisc.getMobParam().getCreationId();
                String str = "";
                if (creationId == null) {
                    creationId = "";
                }
                eventMapBuilderNewBuilder.appendParam("creation_id", creationId);
                String shootWay = extensionMisc.getMobParam().getShootWay();
                if (shootWay == null) {
                    shootWay = "";
                }
                eventMapBuilderNewBuilder.appendParam("shoot_way", shootWay);
                eventMapBuilderNewBuilder.appendParam("content_type", extensionMisc.getContentType());
                IExtensionEditModelDelegate modelDelegate = extensionMisc.getModelDelegate();
                if (modelDelegate != null && (editModel = modelDelegate.getEditModel()) != null && (editReportModel = editModel.getEditReportModel()) != null && (contentSource = editReportModel.getContentSource()) != null) {
                    str = contentSource;
                }
                eventMapBuilderNewBuilder.appendParam("content_source", str);
                eventMapBuilderNewBuilder.appendParam("is_shoot_postion_recommend", ProfileManager.VERSION);
                eventMapBuilderNewBuilder.appendParam("enter_from", "video_post_page");
                Integer numLJI = c1032070cr4.LJI();
                if (numLJI != null) {
                    type = numLJI.intValue();
                } else {
                    type = AnchorBusinessType.NO_TYPE.getTYPE();
                }
                eventMapBuilderNewBuilder.appendParam("label_type", type);
                iAVMobServiceProvideMobService.onEventV3("shoot_position_anchor_show", eventMapBuilderNewBuilder.builder());
            }
        }
    }
}
