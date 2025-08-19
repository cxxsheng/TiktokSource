package X;

import android.app.Activity;
import android.text.TextUtils;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.setting.PublishVideoTitleExperiment;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.PublishExternalModel;
import com.ss.android.ugc.aweme.shortvideo.edit.MicroAppModel;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageParams;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.MicroAppData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.MobData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataPublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.EditModelPublishData;
import com.ss.android.ugc.aweme.shortvideo.upload.UploadSpeedInfo;
import com.ss.android.ugc.aweme.shortvideo.upload.speedprobe.UploadSpeedProbe;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.ugc.aweme.creative.PublishModel;
import com.ss.ugc.aweme.live.LiveModel;
import java.util.regex.Pattern;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0T93, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0T93 extends LogicComponent<C0T95> implements C0T95, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] d;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final String c;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.c;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.PUBLISH_PAGE;
    }

    public final PublishData s0() {
        return ((PublishPageParams) this.b.getValue(this, d[0])).a;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C0T93.class, "pageParams", "getPageParams()Lcom/ss/android/ugc/aweme/shortvideo/publish/pageparams/PublishPageParams;", 0);
        Reflection.property1(propertyReference1Impl);
        d = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        super.onResume();
        if (s0().getFromData().isFromDraft()) {
            PublishData publishDataS0 = s0();
            C0T4E businessType = publishDataS0.getBusinessType();
            if (businessType instanceof C0T52) {
                publishDataS0.getBusinessType().getClass();
                DraftMonitorLog.LJIILL(s0().getCreationId(), "INIP");
            } else if (businessType instanceof C0T4G) {
                publishDataS0.getBusinessType().getClass();
                DraftMonitorLog.LJIILL(s0().getCreationId(), "INSVP");
            } else {
                if (businessType instanceof C0T53) {
                    publishDataS0.getBusinessType().getClass();
                    DraftMonitorLog.LJIILL(s0().getCreationId(), "INSP");
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        String appId;
        super.onCreate();
        C0TH2.LIZJ(s0());
        PublishData publishDataS0 = s0();
        C0T4E businessType = publishDataS0.getBusinessType();
        if (businessType instanceof C0T52) {
            publishDataS0.getBusinessType().getClass();
        } else {
            String appId2 = null;
            if (businessType instanceof C0T4G) {
                publishDataS0.getBusinessType().getClass();
                MobData mobData = s0().getMobData();
                if (s0().getFromData().isFromDraft()) {
                    mobData.getEditReportModel().setEnterFrom("personal_homepage");
                } else if (Intrinsics.areEqual("vicut_export_popup", mobData.getEditReportModel().getShootWay()) && !TextUtils.isEmpty(mobData.getEditReportModel().getEnterFrom())) {
                    mobData.getEditReportModel().setEnterFrom(mobData.getEditReportModel().getEnterFrom());
                } else {
                    mobData.getEditReportModel().setEnterFrom("video_edit_page");
                }
                MicroAppModel microAppModel = s0().getMicroAppData().getMicroAppModel();
                if (microAppModel != null && (appId = microAppModel.getAppId()) != null && StringUtilsKt.isNonNullOrEmpty(appId)) {
                    MicroAppData microAppData = s0().getMicroAppData();
                    MicroAppModel microAppModel2 = s0().getMicroAppData().getMicroAppModel();
                    if (microAppModel2 != null) {
                        appId2 = microAppModel2.getAppId();
                    }
                    microAppData.setMicroAppId(appId2);
                }
                PublishData publishDataS02 = s0();
                UploadSpeedInfo uploadSpeedInfoLIZIZ = UploadSpeedProbe.LIZIZ();
                Intrinsics.checkNotNullParameter(publishDataS02, "<this>");
                if (publishDataS02 instanceof EditModelPublishData) {
                    ((EditModelPublishData) publishDataS02).getEditModel().uploadSpeedInfo = uploadSpeedInfoLIZIZ;
                } else if (publishDataS02 instanceof CreationDataPublishData) {
                    ((CreationDataPublishData) publishDataS02).getCreationData().getPublishMobData().setUploadSpeedInfo(uploadSpeedInfoLIZIZ);
                } else {
                    throw new IllegalStateException();
                }
                LiveModel liveModel = s0().getLiveModel();
                if (liveModel != null) {
                    C718210Rzc.LIZ(s0()).setType(C748290TGu.LIZIZ(liveModel));
                }
                BaseShortVideoContext baseShortVideoContextLIZ = C718210Rzc.LIZ(s0());
                PublishExternalModel publishExternalModel = C718210Rzc.LIZ(s0()).publishExternalModel;
                if (publishExternalModel == null) {
                    publishExternalModel = new PublishExternalModel(null, null, null, null, null, null, null, 0, null, null, false, null, null, null, 0, 0, null, null, null, false, false, null);
                }
                publishExternalModel.setEnterPublishPageCount(publishExternalModel.getEnterPublishPageCount() + 1);
                baseShortVideoContextLIZ.publishExternalModel = publishExternalModel;
            } else if (businessType instanceof C0T53) {
                publishDataS0.getBusinessType().getClass();
                if (!PublishVideoTitleExperiment.INSTANCE.isOpen() && !TextUtils.isEmpty(s0().getPublishModel().getTitle())) {
                    PublishModel publishModel = s0().getPublishModel();
                    Pattern pattern = C0TJP.LIZ;
                    publishModel.setText(C0TJP.LJ(s0().getPublishModel().getTitle(), s0().getPublishModel().getText()));
                    s0().getPublishModel().setTitle(null);
                }
            } else {
                throw new NoWhenBranchMatchedException();
            }
        }
        ToolsLogUtil.i(C1339120kqJ.LIZIZ, "QuickStory", "Story reset from enter post page BasicLogicComponent");
        s0().getPublishModel().setFromShortCutPublish(false);
        s0().getQuickStoryModel().set24Story(Boolean.FALSE);
        s0().getQuickStoryModel().setFriendPanel(0);
        PublishData publishDataS03 = s0();
        Activity context = C2274291DtI.LJ(this);
        Intrinsics.checkNotNullParameter(publishDataS03, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        if (publishDataS03 instanceof EditModelPublishData) {
            C0T94.LIZ(context, ((EditModelPublishData) publishDataS03).getEditModel());
        } else {
            if (publishDataS03 instanceof CreationDataPublishData) {
                C0T94.LIZIZ(((CreationDataPublishData) publishDataS03).getCreationData(), context);
                return;
            }
            throw new IllegalStateException();
        }
    }

    public C0T93(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, PublishPageParams.class);
        this.c = "BasicLogicComponent";
    }
}
