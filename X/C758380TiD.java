package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.property.EnableLargeTransaction;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.RequestToken;
import com.ss.android.ugc.aweme.setting.CoverFusionExperiment;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.newcover.InfiniCoverEditData;
import com.ss.android.ugc.aweme.shortvideo.newcover.NCChooseEditActivityParams;
import com.ss.android.ugc.tools.large.transaction.LargeTransaction;
import com.ss.ugc.aweme.creative.CoverClipParams;
import com.ss.ugc.aweme.creative.NleCoverEditDraftModel;
import com.ss.ugc.aweme.creative.PublishModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TiD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C758380TiD {
    public static final C758380TiD LIZ = new C758380TiD();

    public static boolean LIZ(VideoPublishEditModel mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        if (mode.isImageEditMode() || C2268221DjV.LIZ().LJIIZILJ().LJJJJ(mode, false)) {
            return false;
        }
        return true;
    }

    public static void LJFF(Context context, CreationData creationData, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        if (context instanceof Activity) {
            C756900Tfp.LIZ().LJJIIZI((Activity) context, creationData, str, RequestToken.MIDDLE_VIDEO_CHOOSE_COVER_NEW.getUniqueCode());
        }
    }

    public final void LIZIZ(VideoPublishEditModel model, Context context, int i, String enterFrom) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        LIZLLL(this, context, model, null, i, enterFrom, false, null, 0, false, false, false, 2016);
    }

    public final void LJ(Context context, int i, boolean z, InfiniCoverEditData creationData, int i2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        LIZLLL(this, context, null, creationData.getCreationData(), i2, "video_post_page", true, "edit_slides_cover", i, z, false, false, 1536);
    }

    public static void LJI(int i, Context context, String path, String desc, String title, boolean z) {
        Activity activity;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(desc, "desc");
        Intrinsics.checkNotNullParameter(title, "title");
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//cover/preview");
        smartRouteBuildRoute.withParam("preview_path", path);
        smartRouteBuildRoute.withParam("is_vertical", z);
        smartRouteBuildRoute.withParam("desc", desc);
        smartRouteBuildRoute.withParam("init_index", i);
        smartRouteBuildRoute.withParam(MiPushMessage.KEY_TITLE, title);
        Intent intentBuildIntent = smartRouteBuildRoute.buildIntent();
        if ((context instanceof Activity) && (activity = (Activity) context) != null) {
            if (EnableLargeTransaction.LIZ()) {
                LargeTransaction largeTransaction = LargeTransaction.LIZ;
                Intrinsics.checkNotNull(intentBuildIntent);
                largeTransaction.getClass();
                LargeTransaction.LJIIJ(1, activity, intentBuildIntent, false);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intentBuildIntent, 1);
            }
            ((Activity) context).overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
        }
    }

    public static void LIZJ(Context context, CreationData creationData, int i, String enterFrom, boolean z, boolean z2, boolean z3, int i2) {
        boolean z4 = z3;
        boolean z5 = z2;
        boolean z6 = z;
        C758380TiD c758380TiD = LIZ;
        if ((i2 & 16) != 0) {
            z6 = false;
        }
        if ((i2 & 32) != 0) {
            z5 = false;
        }
        if ((i2 & 64) != 0) {
            z4 = false;
        }
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        LIZLLL(c758380TiD, context, null, creationData, i, enterFrom, z6, null, 0, false, z5, z4, 448);
    }

    public static void LIZLLL(C758380TiD c758380TiD, Context context, VideoPublishEditModel videoPublishEditModel, CreationData creationData, int i, String str, boolean z, String str2, int i2, boolean z2, boolean z3, boolean z4, int i3) {
        boolean z5;
        PublishModel publishModel;
        boolean z6;
        CoverClipParams coverClipParams;
        PublishModel publishModel2;
        NleCoverEditDraftModel nleCoverEditDraftModel;
        Activity activity;
        NleCoverEditDraftModel nleCoverEditDraftModel2;
        int i4;
        String coverUrl;
        PublishModel publishModel3;
        boolean z7 = z4;
        boolean z8 = z2;
        int i5 = i2;
        String str3 = str2;
        if ((i3 & 32) != 0) {
            z = false;
        }
        if ((i3 & 64) != 0) {
            str3 = "default";
        }
        if ((i3 & 128) != 0) {
            i5 = 0;
        }
        if ((i3 & 256) != 0) {
            z8 = false;
        }
        if ((i3 & 512) != 0) {
            z3 = false;
        }
        if ((i3 & 1024) != 0) {
            z7 = false;
        }
        c758380TiD.getClass();
        if ((videoPublishEditModel != null && (publishModel3 = videoPublishEditModel.getPublishModel()) != null && publishModel3.isCoverImageEdited()) || (creationData != null && (publishModel = creationData.getPublishModel()) != null && publishModel.isCoverImageEdited())) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (CoverFusionExperiment.INSTANCE.enable() && !z && z3 && creationData != null) {
            List<InfiniPackData> packData = creationData.getEditorData().getPackData();
            if (i5 == -1) {
                i4 = 0;
            } else {
                i4 = i5;
            }
            InfiniPackData infiniPackData = packData.get(i4);
            if (C2268221DjV.LIZ().LJJIIJ().LJJII(infiniPackData) || C0TJ2.LJ(creationData)) {
                if (C0TJ2.LJ(creationData) && ((coverUrl = infiniPackData.getCoverUrl()) == null || coverUrl.length() == 0)) {
                    infiniPackData.setCoverUrl(creationData.getPublishModel().getCoverImagePath());
                }
                LJFF(context, creationData, str);
                return;
            }
        }
        if (z5 && !z) {
            if (z3 && creationData != null) {
                LJFF(context, creationData, str);
                return;
            }
            NCChooseEditActivityParams nCChooseEditActivityParams = new NCChooseEditActivityParams(null, null, false, false, "", "", -1, 0, false, false, false);
            if (videoPublishEditModel == null || (nleCoverEditDraftModel2 = videoPublishEditModel.getNleCoverEditDraftModel()) == null || (coverClipParams = nleCoverEditDraftModel2.getCoverClipParams()) == null) {
                if (creationData != null && (publishModel2 = creationData.getPublishModel()) != null && (nleCoverEditDraftModel = publishModel2.getNleCoverEditDraftModel()) != null) {
                    coverClipParams = nleCoverEditDraftModel.getCoverClipParams();
                } else {
                    coverClipParams = null;
                }
            }
            nCChooseEditActivityParams.setCoverClipParams(coverClipParams);
            Intrinsics.checkNotNullParameter(context, "context");
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//cover/edit");
            smartRouteBuildRoute.withParam("intent_params_model", (Serializable) nCChooseEditActivityParams);
            if (videoPublishEditModel != null) {
                smartRouteBuildRoute.withParam("intent_publish_edit_model", (Serializable) videoPublishEditModel);
            } else if (creationData != null) {
                smartRouteBuildRoute.withParam("intent_publish_creation_data", (Serializable) creationData);
            }
            Intent intentBuildIntent = smartRouteBuildRoute.buildIntent();
            if (!(context instanceof Activity) || (activity = (Activity) context) == null) {
                return;
            }
            if (EnableLargeTransaction.LIZ()) {
                LargeTransaction largeTransaction = LargeTransaction.LIZ;
                Intrinsics.checkNotNull(intentBuildIntent);
                largeTransaction.getClass();
                LargeTransaction.LJIIJ(i, activity, intentBuildIntent, false);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intentBuildIntent, i);
            }
            ((Activity) context).overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
            return;
        }
        SmartRoute smartRouteBuildRoute2 = SmartRouter.buildRoute(context, "//cover/choose");
        if (creationData != null && CreationReviewerExtKt.H0(creationData)) {
            z6 = true;
        } else {
            z6 = false;
        }
        smartRouteBuildRoute2.withParam("intent_params_model", (Serializable) new NCChooseEditActivityParams(null, str, false, false, str3, "", -1, i5, z8, z6, z7));
        if (videoPublishEditModel != null) {
            smartRouteBuildRoute2.withParam("intent_publish_edit_model", (Serializable) videoPublishEditModel);
        } else if (creationData != null) {
            smartRouteBuildRoute2.withParam("intent_publish_creation_data", (Serializable) creationData);
        }
        smartRouteBuildRoute2.withParam("request_code", i);
        Intent intentBuildIntent2 = smartRouteBuildRoute2.buildIntent();
        if (!(context instanceof Activity)) {
            return;
        }
        if (EnableLargeTransaction.LIZ()) {
            LargeTransaction largeTransaction2 = LargeTransaction.LIZ;
            Intrinsics.checkNotNull(intentBuildIntent2);
            largeTransaction2.getClass();
            LargeTransaction.LJIIJ(i, (Activity) context, intentBuildIntent2, false);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult((Activity) context, intentBuildIntent2, i);
        }
        ((Activity) context).overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
    }
}
