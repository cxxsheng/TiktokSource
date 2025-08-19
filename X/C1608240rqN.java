package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.data.TemplatePhotoJumpDetail;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.likeegg.imagepreview.LikeEggTemplatePreviewDialog;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rqN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1608240rqN {
    public static void LIZ(Context context, C268590AXu msg, Function2 saveAction, Function2 pickAction, int i, DataCenter dataCenter) {
        List<TemplatePhotoJumpDetail.TemplateInfo> listEmptyList;
        IImageModel iImageModel;
        TemplatePhotoJumpDetail templatePhotoJumpDetail;
        TemplatePhotoJumpDetail templatePhotoJumpDetail2;
        TemplatePhotoJumpDetail templatePhotoJumpDetail3;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(saveAction, "saveAction");
        Intrinsics.checkNotNullParameter(pickAction, "pickAction");
        ALogger.d("LikeEggTemplatePreviewDialog", "start launch");
        LikeEggTemplatePreviewDialog likeEggTemplatePreviewDialog = new LikeEggTemplatePreviewDialog(context);
        List<TemplatePhotoJumpDetail.TemplateInfo> list = likeEggTemplatePreviewDialog.mImages;
        C0AKA c0aka = msg.g;
        if (c0aka == null || (templatePhotoJumpDetail3 = c0aka.c) == null || (listEmptyList = templatePhotoJumpDetail3.getValidTemplates()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        list.addAll(listEmptyList);
        likeEggTemplatePreviewDialog.mSaveAction = saveAction;
        likeEggTemplatePreviewDialog.mPickAction = pickAction;
        C0AKA c0aka2 = msg.g;
        String str = null;
        if (c0aka2 != null && (templatePhotoJumpDetail2 = c0aka2.c) != null) {
            iImageModel = templatePhotoJumpDetail2.bgPhoto;
        } else {
            iImageModel = null;
        }
        likeEggTemplatePreviewDialog.mBackground = iImageModel;
        if (c0aka2 != null && (templatePhotoJumpDetail = c0aka2.c) != null) {
            str = templatePhotoJumpDetail.templatePanelTitle;
        }
        likeEggTemplatePreviewDialog.mTitle = str;
        likeEggTemplatePreviewDialog.mCurrentImageIndex = i;
        likeEggTemplatePreviewDialog.dataCenter = dataCenter;
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(likeEggTemplatePreviewDialog);
    }
}
