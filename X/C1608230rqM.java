package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.data.TemplatePhotoJumpDetail;
import com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.likeegg.CompositeImagePreviewDialog;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rqM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1608230rqM {
    public static CompositeImagePreviewDialog LIZ(Context context, C268590AXu msg, DataCenter dataCenter) {
        IImageModel iImageModel;
        TemplatePhotoJumpDetail templatePhotoJumpDetail;
        TemplatePhotoJumpDetail templatePhotoJumpDetail2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(msg, "msg");
        CompositeImagePreviewDialog compositeImagePreviewDialog = new CompositeImagePreviewDialog(context);
        C0AKA c0aka = msg.g;
        String str = null;
        if (c0aka != null && (templatePhotoJumpDetail2 = c0aka.c) != null) {
            iImageModel = templatePhotoJumpDetail2.bgPhoto;
        } else {
            iImageModel = null;
        }
        compositeImagePreviewDialog.backGround = iImageModel;
        if (c0aka != null && (templatePhotoJumpDetail = c0aka.c) != null) {
            str = templatePhotoJumpDetail.photoPanelTitle;
        }
        compositeImagePreviewDialog.title = str;
        compositeImagePreviewDialog.dataCenter = dataCenter;
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(compositeImagePreviewDialog);
        return compositeImagePreviewDialog;
    }
}
