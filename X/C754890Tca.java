package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.common.ShareContext;
import com.ss.android.ugc.aweme.shortvideo.AVNationalTask;
import com.ss.android.ugc.aweme.shortvideo.AVUploadMiscInfoStruct;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.MainBusinessContext;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.ugc.aweme.creative.PublishModel;
import java.util.ArrayList;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tca, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C754890Tca {
    public static final ArrayList<Runnable> LIZ = new ArrayList<>();

    @JvmStatic
    public static final void LIZ(VideoPublishEditModel mModel, AVNationalTask avNationalTask) {
        String string;
        ShareContext shareContext;
        Bundle shareRequestBundle;
        Bundle bundle;
        Intrinsics.checkNotNullParameter(mModel, "mModel");
        Intrinsics.checkNotNullParameter(avNationalTask, "avNationalTask");
        mModel.setCommerceModel(C2268221DjV.LIZ().getCommerceService().appendNationalTaskInfoForCommerceModel(mModel.getCommerceModel(), avNationalTask));
        AVUploadMiscInfoStruct aVUploadMiscInfoStruct = new AVUploadMiscInfoStruct();
        MainBusinessContext mainBusinessContext = mModel.getMainBusinessContext();
        if (mainBusinessContext != null && (shareContext = mainBusinessContext.getShareContext()) != null && (shareRequestBundle = shareContext.getShareRequestBundle()) != null && (bundle = shareRequestBundle.getBundle("_bytedance_params_extra")) != null) {
            string = bundle.getString("template_id");
        } else {
            string = null;
        }
        aVUploadMiscInfoStruct.mvThemeId = string;
        aVUploadMiscInfoStruct.mvType = 1;
        mModel.uploadMiscInfoStruct = aVUploadMiscInfoStruct;
        mModel.nationalTaskId = avNationalTask.getId();
        PublishModel publishModel = mModel.getPublishModel();
        Intrinsics.checkNotNullExpressionValue(publishModel, "getPublishModel(...)");
        C755540Tdd c755540Tdd = new C755540Tdd(publishModel);
        c755540Tdd.LJ(mModel.microAppModel);
        c755540Tdd.LIZJ(null, C1346730l2a.LIZ(avNationalTask.getChallengeNames()));
        c755540Tdd.LJFF(avNationalTask.getMentionedUsers());
        mModel.setPublishModel(c755540Tdd.LIZ());
    }

    @JvmStatic
    public static final void LIZIZ(CreationData creationData, AVNationalTask avNationalTask) {
        String string;
        ShareContext shareContext;
        Bundle shareRequestBundle;
        Bundle bundle;
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(avNationalTask, "avNationalTask");
        creationData.setCommerceModel(C2268221DjV.LIZ().getCommerceService().appendNationalTaskInfoForCommerceModel(creationData.getCommerceModel(), avNationalTask));
        AVUploadMiscInfoStruct aVUploadMiscInfoStruct = new AVUploadMiscInfoStruct();
        MainBusinessContext mainBusinessContext = creationData.getMainBusinessContext();
        if (mainBusinessContext != null && (shareContext = mainBusinessContext.getShareContext()) != null && (shareRequestBundle = shareContext.getShareRequestBundle()) != null && (bundle = shareRequestBundle.getBundle("_bytedance_params_extra")) != null) {
            string = bundle.getString("template_id");
        } else {
            string = null;
        }
        aVUploadMiscInfoStruct.mvThemeId = string;
        aVUploadMiscInfoStruct.mvType = 1;
        creationData.getPassThroughData().setUploadMiscInfoStruct(aVUploadMiscInfoStruct);
        creationData.nationalTaskId = avNationalTask.getId();
        PublishModel publishModel = creationData.getPublishModel();
        Intrinsics.checkNotNullExpressionValue(publishModel, "getPublishModel(...)");
        C755540Tdd c755540Tdd = new C755540Tdd(publishModel);
        c755540Tdd.LJ(creationData.getMiniAppModel().getMicroAppModel());
        c755540Tdd.LIZJ(null, C1346730l2a.LIZ(avNationalTask.getChallengeNames()));
        c755540Tdd.LJFF(avNationalTask.getMentionedUsers());
        creationData.setPublishModel(c755540Tdd.LIZ());
    }
}
