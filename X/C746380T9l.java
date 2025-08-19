package X;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.draft.base.DraftVisibility;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.port.in.ICreativeMvTemplateService;
import com.ss.android.ugc.aweme.services.draft.IDraftSaveCallback;
import com.ss.android.ugc.aweme.services.external.ui.VideoPublishConfig;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishExtKt;
import com.ss.android.ugc.aweme.shortvideo.publish.RealStartPublishServiceFrom;
import com.ss.android.ugc.aweme.shortvideo.publish.SavePhotoStickerManager;
import com.ss.android.ugc.aweme.shortvideo.publish.entrance.ExternalServicePublishEntrance$saveDraftBeforePublish$1;
import com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld;
import com.ss.android.ugc.aweme.utils.RuntimeBehaviorManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.creative.PublishModel;
import com.ss.ugc.aweme.creative.UploadSaveModel;
import dmt.av.video.router.CreativeRouterBlockManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* renamed from: X.0T9l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C746380T9l {
    public final FragmentActivity LIZ;
    public final VideoPublishEditModel LIZIZ;
    public final VideoPublishConfig LIZJ;
    public AwemeDraft LIZLLL;

    /* JADX WARN: Type inference failed for: r4v0, types: [X.0T9m, java.lang.Runnable] */
    public final void LIZ(final Function1<? super String, Unit> function1) {
        UploadSaveModel uploadSaveModelLIZ;
        AwemeDraft awemeDraft = null;
        if (this.LIZIZ.getPublishModel().isFromShortCutPublish()) {
            this.LIZIZ.getEditPermissionModel().setCommentSetting(0);
            VideoPublishEditModel videoPublishEditModel = this.LIZIZ;
            videoPublishEditModel.reactDuetSetting = 0;
            videoPublishEditModel.setPOIModel(null);
            if (!Intrinsics.areEqual(this.LIZIZ.getEditReportModel().getShootWay(), "commerce_share") && !Intrinsics.areEqual(this.LIZIZ.getEditReportModel().getShootWay(), "comment_success_page_commerce_share") && !Intrinsics.areEqual(this.LIZIZ.getEditReportModel().getShootWay(), "aweme_avatar") && !Intrinsics.areEqual(this.LIZIZ.getEditReportModel().getShootEnterFrom(), "ecommerce_list_h5_share")) {
                this.LIZIZ.setCommerceModel(null);
            }
            VideoPublishEditModel videoPublishEditModel2 = this.LIZIZ;
            videoPublishEditModel2.shopDraftId = null;
            videoPublishEditModel2.hotSpotTag = null;
            videoPublishEditModel2.hotSpotSentence = null;
            videoPublishEditModel2.sentenceId = null;
            PublishModel publishModel = videoPublishEditModel2.getPublishModel();
            C2317371Fga.LJIIL.getClass();
            if (((Boolean) new C0TCY().LIZ()).booleanValue()) {
                uploadSaveModelLIZ = C749400TLb.LIZ(this.LIZIZ.getPublishModel().getSaveModel(), 1, false);
            } else {
                uploadSaveModelLIZ = null;
            }
            publishModel.setSaveModel(uploadSaveModelLIZ);
            this.LIZIZ.appletXiguaPublishSaveInfo = null;
        }
        final ?? r4 = new Runnable() { // from class: X.0T9m
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C746380T9l c746380T9l = this.a;
                c746380T9l.getClass();
                RuntimeBehaviorManager.LIZIZ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(C746380T9l.class);
                sb.append(".gotoPublish");
                String strLJIILIIL = null;
                AwemeDraft awemeDraft2 = null;
                if (CreativeRouterBlockManager.LIZ(StringBuilderCache.release(sb), c746380T9l.LIZIZ.getEditReportModel().getShootWay())) {
                    c746380T9l.LIZIZ.music = C701690RXo.LJ().LIZ;
                    C701690RXo.LJ().LJI(null, false);
                    InterfaceC746200T8t interfaceC746200T8tLIZ = PublishExtKt.LIZ(c746380T9l.LIZIZ);
                    interfaceC746200T8tLIZ.LIZJ(false, 1, false, c746380T9l.LIZJ.getSilentPublish(), false);
                    Bundle bundleBuild = interfaceC746200T8tLIZ.build();
                    bundleBuild.putSerializable("extra_video_publish_args", c746380T9l.LIZIZ);
                    C749650TMa c749650TMa = C749650TMa.LIZ;
                    RealStartPublishServiceFrom realStartPublishServiceFrom = RealStartPublishServiceFrom.OUTER;
                    FragmentActivity fragmentActivity = c746380T9l.LIZ;
                    AwemeDraft awemeDraft3 = c746380T9l.LIZLLL;
                    if (awemeDraft3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("draft");
                    } else {
                        awemeDraft2 = awemeDraft3;
                    }
                    c749650TMa.getClass();
                    strLJIILIIL = C749650TMa.LJIILIIL(realStartPublishServiceFrom, fragmentActivity, bundleBuild, awemeDraft2);
                    if (c746380T9l.LIZIZ.isSaveLocal()) {
                        CreativeMonitorExperiment.LJII("download", new ALambdaS901S0100000_17(c746380T9l, 164));
                    }
                    if (!c746380T9l.LIZJ.getSilentPublish()) {
                        c746380T9l.LIZ.finish();
                    }
                }
                Function1<String, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(strLJIILIIL);
                }
            }
        };
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BasePublishEntrance [saveDraftBeforePublish]: creation id = ");
        sb.append(this.LIZIZ.getEditContextModel().getCreationId());
        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
        if (!C416000GCt.LIZ()) {
            AwemeDraft awemeDraftLIZIZ = PublishExtKt.LIZIZ(this.LIZIZ, "to_publish");
            this.LIZLLL = awemeDraftLIZIZ;
            C749650TMa c749650TMa = C749650TMa.LIZ;
            String strLJJIJIIJI = awemeDraftLIZIZ.LJJIJIIJI();
            c749650TMa.getClass();
            C749650TMa.LJIIJ(strLJJIJIIJI);
            DraftSaveFrom draftSaveFrom = DraftSaveFrom.PUBLISH;
            AwemeDraft awemeDraft2 = this.LIZLLL;
            if (awemeDraft2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("draft");
            } else {
                awemeDraft = awemeDraft2;
            }
            C426320Ggt<VideoPublishEditModel> c426320Ggt = new C426320Ggt<>(draftSaveFrom, awemeDraft, this.LIZIZ, DraftVisibility.VISIBLE);
            C2268221DjV.LIZ().LJJIIZ();
            DraftServiceOld.LIZ.LJIJJLI(false, c426320Ggt, new IDraftSaveCallback() { // from class: X.0GUY
                @Override // com.ss.android.ugc.aweme.services.draft.IDraftSaveCallback
                public final void onDraftSaveSuccess() {
                    ICreativeMvTemplateService.IMvThemeUtil iMvThemeUtilLIZJ = C2317371Fga.LJJIII.LJLJL().LIZJ();
                    AwemeDraft awemeDraft3 = this.LIZ.LIZLLL;
                    AwemeDraft awemeDraft4 = null;
                    if (awemeDraft3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("draft");
                        awemeDraft3 = null;
                    }
                    iMvThemeUtilLIZJ.LJ(awemeDraft3);
                    ICreativeMvTemplateService.IMvThemeUtil iMvThemeUtilLIZJ2 = C2317371Fga.LJJIII.LJLJL().LIZJ();
                    AwemeDraft awemeDraft5 = this.LIZ.LIZLLL;
                    if (awemeDraft5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("draft");
                        awemeDraft5 = null;
                    }
                    iMvThemeUtilLIZJ2.LIZ(this.LIZ.LIZ, awemeDraft5);
                    C746380T9l c746380T9l = this.LIZ;
                    FragmentActivity fragmentActivity = c746380T9l.LIZ;
                    SavePhotoStickerManager savePhotoStickerManager = new SavePhotoStickerManager(fragmentActivity, new C0GUX(fragmentActivity, c746380T9l.LIZIZ));
                    AwemeDraft awemeDraft6 = this.LIZ.LIZLLL;
                    if (awemeDraft6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("draft");
                    } else {
                        awemeDraft4 = awemeDraft6;
                    }
                    savePhotoStickerManager.LIZ(awemeDraft4);
                    r4.run();
                }

                @Override // com.ss.android.ugc.aweme.services.draft.IDraftSaveCallback
                public final void onDraftSaveFailed(String str) {
                    r4.run();
                }
            });
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new ExternalServicePublishEntrance$saveDraftBeforePublish$1(this, r4, null), 2, null);
    }

    public C746380T9l(FragmentActivity context, VideoPublishEditModel model, VideoPublishConfig videoPublishConfig) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(videoPublishConfig, "videoPublishConfig");
        this.LIZ = context;
        this.LIZIZ = model;
        this.LIZJ = videoPublishConfig;
    }
}
