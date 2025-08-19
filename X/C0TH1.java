package X;

import X.C502410JgK;
import X.C520050KKy;
import X.C763590Tqc;
import android.app.Activity;
import android.os.Bundle;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.scheduler.PublishScheduler;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.publish.EndResult;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.shortvideo.publish.State;
import com.ss.android.ugc.aweme.shortvideo.ui.update.EditAwemeModel;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.ugc.aweme.EditAwemeBarInfo;
import java.io.Serializable;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TH1, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TH1 {
    /* JADX WARN: Multi-variable type inference failed */
    public static final void LIZ(final Aweme aweme, final Activity activity, final BaseShortVideoContext shortVideoContext, final EditAwemeModel editAwemeModel) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (editAwemeModel != null && !editAwemeModel.isContentChanged(shortVideoContext)) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("shoot_way", shortVideoContext.getEditReportModel().getShootWay());
        if (shortVideoContext instanceof VideoPublishEditModel) {
            bundle.putSerializable("extra_video_publish_args", (Serializable) shortVideoContext);
        } else if (shortVideoContext instanceof CreationData) {
            bundle.putParcelable("extra_infini_publish_args", shortVideoContext);
        }
        if (editAwemeModel != null) {
            bundle.putSerializable("extra_video_edit_aweme_model", editAwemeModel);
        }
        PublishScheduler.addCallback(new PublishCallback() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.update.EditAwemeEndUtilsKt$postEditAweme$1
            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public String getTag() {
                return "EditAweme";
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public void onNoClickProgress(int i, PublishModel publishModel) {
                PublishCallback.DefaultImpls.onNoClickProgress(this, i, publishModel);
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public void onProgress(int i, PublishModel publishModel) {
                PublishCallback.DefaultImpls.onProgress(this, i, publishModel);
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public void onStageUpdateV2(String str, float f) {
                PublishCallback.DefaultImpls.onStageUpdateV2(this, str, f);
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public void onFinish(EndResult result, PublishModel model) {
                EditAwemeBarInfo editAwemeBarInfo;
                Intrinsics.checkNotNullParameter(result, "result");
                Intrinsics.checkNotNullParameter(model, "model");
                PublishCallback.DefaultImpls.onFinish(this, result, model);
                if (result instanceof C502410JgK) {
                    if (((C502410JgK) result).LIZ.status_code == 0) {
                        new C763590Tqc(activity, aweme, shortVideoContext, editAwemeModel, true).LJ();
                        AwemeStatus status = aweme.getStatus();
                        if (status != null && (editAwemeBarInfo = status.awemeEditInfo) != null) {
                            Activity activity2 = activity;
                            editAwemeBarInfo.buttonStatus = 1;
                            editAwemeBarInfo.buttonToast = activity2.getString(R.string.__res_0x7f1129c4);
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (!(result instanceof C520050KKy)) {
                    return;
                }
                if (Intrinsics.areEqual(((C520050KKy) result).LIZ.LIZ, "3005010")) {
                    Activity activity3 = activity;
                    CreativeStyleToastFactory.LIZLLL(activity3, activity3.getString(R.string.__res_0x7f1129c5), CreativeStyleToastFactory.ToastScene.PUBLISH);
                } else {
                    new C763590Tqc(activity, aweme, shortVideoContext, editAwemeModel, false).LJ();
                }
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            @Deprecated(message = "请使用onStageUpdateV2")
            public void onStageUpdate(String str, State state, PublishModel publishModel, Object obj) {
                PublishCallback.DefaultImpls.onStageUpdate(this, str, state, publishModel, obj);
            }
        }, PublishScheduler.addEditAwemeTask(bundle));
        PublishScheduler.startCacheTask(true);
    }
}
