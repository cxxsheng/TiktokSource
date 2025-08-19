package X;

import android.app.Activity;
import android.content.Intent;
import android.os.Parcelable;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.singlecreation.ab.SCreationConfig;
import com.ss.android.ugc.aweme.adaptation.singlecreation.util.CallResult;
import com.ss.android.ugc.aweme.adaptation.singlecreation.util.SingleCreativeCallScope;
import com.ss.android.ugc.aweme.common.ShareContext;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.flow.RefactorStage;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.im.service.shoot.IImPublishShareService;
import com.ss.android.ugc.aweme.property.FixComposerRetakeRecreateRecordActivity;
import com.ss.android.ugc.aweme.property.ToolVideoRecordFragment;
import com.ss.android.ugc.aweme.publish.PublishPageAnimation;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.recording.IRecordPageFragmentService;
import com.ss.android.ugc.aweme.services.video.IAVPublishService;
import com.ss.android.ugc.aweme.shortvideo.PublishNoLandingStack;
import com.ss.android.ugc.aweme.shortvideo.RetakeVideoContext;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.LiveResponseModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VEVideoPublishEditActivity;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.MainBusinessContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.helper.SaveLocalExtendedKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniShootModel;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import com.ss.android.ugc.aweme.shortvideo.tc21.RedPacketInfo;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.ugc.aweme.creative.RecordModel;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.greenrobot.eventbus.EventBus;

/* renamed from: X.0S8H, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0S8H extends RefactorStage {
    public static final C0S8H LIZ = new C0S8H();

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZIZ(Activity activity) {
        boolean z;
        InterfaceC2273981Dsn interfaceC2273981Dsn;
        AbstractC2274071Dsw abstractC2274071DswLLZLL;
        Lazy lazy = SCreationConfig.LIZ;
        if (SCreationConfig.LJIIIZ() && (activity instanceof C0R65) && ((C0R65) activity).LJJJJZI()) {
            z = true;
        } else {
            z = false;
        }
        SingleCreativeCallScope singleCreativeCallScope = new SingleCreativeCallScope(z);
        if (singleCreativeCallScope.getEnable()) {
            CallResult callResult = singleCreativeCallScope.getCallResult();
            Unit unit = null;
            if ((activity instanceof InterfaceC2273981Dsn) && (interfaceC2273981Dsn = (InterfaceC2273981Dsn) activity) != null && (abstractC2274071DswLLZLL = interfaceC2273981Dsn.LLZLL()) != null) {
                abstractC2274071DswLLZLL.finish();
                unit = Unit.INSTANCE;
            }
            callResult.setValue(unit);
        }
        if (!singleCreativeCallScope.getEnable()) {
            CallResult callResult2 = singleCreativeCallScope.getCallResult();
            activity.finish();
            callResult2.setValue(Unit.INSTANCE);
        }
        if (singleCreativeCallScope.getCallResult().getValue() != null) {
            return;
        }
        "single_creation , singleCreationRecordEditMerge call value is null !!!".toString();
        throw new IllegalStateException("single_creation , singleCreationRecordEditMerge call value is null !!!");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v174, types: [X.0RZF] */
    /* JADX WARN: Type inference failed for: r0v176, types: [X.0RZF] */
    /* JADX WARN: Type inference failed for: r0v197, types: [X.0RZF] */
    /* JADX WARN: Type inference failed for: r6v1, types: [android.app.Activity] */
    /* JADX WARN: Type inference failed for: r7v3, types: [X.0S8B] */
    public static void LIZ(final AbstractC720410S7o pageAction) {
        PublishNoLandingStack publishNoLandingStack;
        InterfaceC765020Tsv interfaceC765020TsvLIZ;
        IRecordPageFragmentService iRecordPageFragmentServiceLJJIFFI;
        RedPacketInfo redPacketInfoBn;
        RecordModel recordModelHq;
        EditReportModel editReportModel;
        Intrinsics.checkNotNullParameter(pageAction, "pageAction");
        boolean z = false;
        C0S8B c0s8b = null;
        PublishPageAnimation publishPageAnimationLIZJ = null;
        shootWay = null;
        String shootWay = null;
        VideoPublishEditModel videoPublishEditModel = null;
        if (pageAction instanceof C0S88) {
            C0S88 c0s88 = (C0S88) pageAction;
            boolean z2 = c0s88.LIZ;
            boolean z3 = c0s88.LIZIZ;
            Activity activity = c0s88.LIZJ;
            Intent intent = c0s88.LIZLLL;
            if (ABManager.getInstance().getIntValue(true, "publish_page_animation", 31744, 0) == 1) {
                publishPageAnimationLIZJ = new PublishPageAnimation(null, null);
            } else if (ABManager.getInstance().getIntValue(true, "publish_page_animation", 31744, 0) == 2) {
                publishPageAnimationLIZJ = C0S9H.LIZJ();
            }
            if (z2) {
                C756900Tfp.LIZ().LJIIL(activity, intent, 1002, publishPageAnimationLIZJ);
                return;
            } else if (z3) {
                C756900Tfp.LIZ().LJIIL(activity, intent, 8, publishPageAnimationLIZJ);
                return;
            } else {
                AVPerformance.a.step("av_video_publish_first_frame", "openVideoPublishPageStart");
                C756900Tfp.LIZ().LJII(activity, intent, publishPageAnimationLIZJ);
                return;
            }
        }
        if (pageAction instanceof C720460S7t) {
            C720460S7t c720460S7t = (C720460S7t) pageAction;
            ?? r6 = c720460S7t.LIZ;
            InterfaceC744940T3x interfaceC744940T3x = c720460S7t.LIZJ;
            Intent intent2 = c720460S7t.LIZIZ;
            r6.overridePendingTransition(0, 0);
            intent2.putExtra("translation_type", 0);
            if (Intrinsics.areEqual(interfaceC744940T3x.Hq().isFromFragmentRecordPage(), Boolean.TRUE) && ToolVideoRecordFragment.LIZ() && ActivityStack.getMainActivity() != null && C2317371Fga.LJJIJIL) {
                C756900Tfp.LIZ().LJI(r6, intent2);
            } else {
                if (FixComposerRetakeRecreateRecordActivity.LIZ() && interfaceC744940T3x.LJIJ()) {
                    C2268221DjV.LIZ().LJJLL();
                    C0TQ4 c0tq4 = C0TQ4.LIZ;
                    C2268221DjV.LIZ().LJJLL();
                    if (Intrinsics.areEqual(c0tq4.LIZJ(C19781212Kx.LIZ, null), "album_panel")) {
                        InfiniShootModel infiniShootModelTl = interfaceC744940T3x.Tl();
                        if (infiniShootModelTl != null) {
                            infiniShootModelTl.setHasRetakeRestartShootPage(true);
                        }
                        EventBus.getDefault().post(new C0RIJ(true));
                    }
                }
                Lazy lazy = SCreationConfig.LIZ;
                if (SCreationConfig.LJIIIZ() && (r6 instanceof C0R65) && ((C0R65) r6).LJJJJZI()) {
                    z = true;
                }
                SingleCreativeCallScope singleCreativeCallScope = new SingleCreativeCallScope(z);
                if (singleCreativeCallScope.getEnable()) {
                    CallResult callResult = singleCreativeCallScope.getCallResult();
                    C756900Tfp.LIZ().LJIIJJI(r6, intent2);
                    callResult.setValue(Unit.INSTANCE);
                }
                if (!singleCreativeCallScope.getEnable()) {
                    CallResult callResult2 = singleCreativeCallScope.getCallResult();
                    C756900Tfp.LIZ().LJJIJIIJI(r6, intent2);
                    callResult2.setValue(Unit.INSTANCE);
                }
                if (singleCreativeCallScope.getCallResult().getValue() == null) {
                    "single_creation , singleCreationRecordEditMerge call value is null !!!".toString();
                    throw new IllegalStateException("single_creation , singleCreationRecordEditMerge call value is null !!!");
                }
            }
            C701580RXd.LIZ = interfaceC744940T3x.getRecordChallenge();
            C701690RXo.LJ().LIZLLL = null;
            C701690RXo.LJ().LJ = null;
            C701690RXo.LJ().LJFF = null;
            return;
        }
        if (pageAction instanceof C720450S7s) {
            C2268221DjV.LIZ().LJJJJJ().clearCheckPoint();
            LIZIZ(((C720450S7s) pageAction).LIZ);
            return;
        }
        if (pageAction instanceof C0S89) {
            C0S89 c0s89 = (C0S89) pageAction;
            Activity activity2 = c0s89.LIZ;
            RetakeVideoContext retakeVideoContext = c0s89.LIZIZ;
            Intent intent3 = new Intent();
            intent3.putExtra("retake_video", retakeVideoContext);
            intent3.putExtra("retake_shoot_mode", 1);
            InterfaceC744940T3x interfaceC744940T3x2 = c0s89.LIZJ;
            if (interfaceC744940T3x2 != null) {
                redPacketInfoBn = interfaceC744940T3x2.Bn();
            } else {
                redPacketInfoBn = null;
            }
            if (!(redPacketInfoBn instanceof Parcelable)) {
                redPacketInfoBn = null;
            }
            intent3.putExtra("red_packet_video_info", (Parcelable) redPacketInfoBn);
            InterfaceC744940T3x interfaceC744940T3x3 = c0s89.LIZJ;
            if (interfaceC744940T3x3 != null && (editReportModel = interfaceC744940T3x3.getEditReportModel()) != null) {
                shootWay = editReportModel.getShootWay();
            }
            C702250RZs.LIZ(intent3, shootWay);
            InterfaceC744940T3x interfaceC744940T3x4 = c0s89.LIZJ;
            if (interfaceC744940T3x4 != null && (recordModelHq = interfaceC744940T3x4.Hq()) != null && Intrinsics.areEqual(recordModelHq.isFromFragmentRecordPage(), Boolean.TRUE) && ToolVideoRecordFragment.LIZ() && ActivityStack.getMainActivity() != null && C2317371Fga.LJJIJIL) {
                C756900Tfp.LIZ().LJI(activity2, intent3);
                return;
            } else {
                C756900Tfp.LIZ().LJIIJJI(activity2, intent3);
                activity2.overridePendingTransition(0, 0);
                return;
            }
        }
        if (pageAction instanceof C0S8D) {
            IAVPublishService iAVPublishServicePublishService = ((IExternalService) ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).ensureReady()).publishService();
            C0S8D c0s8d = (C0S8D) pageAction;
            VideoPublishEditModel videoPublishEditModel2 = c0s8d.LIZJ;
            String enterFrom = videoPublishEditModel2.getEditReportModel().getEnterFrom();
            FragmentActivity fragmentActivity = c0s8d.LIZ;
            Intent intent4 = c0s8d.LIZIZ;
            if (!VideoPublishEditModelExtKt.LJJLIIIJLJLI(videoPublishEditModel2) || !Intrinsics.areEqual(videoPublishEditModel2.getEditReportModel().getShootWay(), "others_share") || enterFrom == null) {
                enterFrom = "video_edit_page";
            }
            iAVPublishServicePublishService.quickPublish(fragmentActivity, intent4, enterFrom);
            return;
        }
        if (pageAction instanceof C0S87) {
            C0S87 c0s87 = (C0S87) pageAction;
            Serializable serializableExtra = c0s87.LIZIZ.getSerializableExtra("args");
            if (serializableExtra instanceof VideoPublishEditModel) {
                videoPublishEditModel = (VideoPublishEditModel) serializableExtra;
            }
            IAVPublishService iAVPublishServicePublishService2 = ((IExternalService) ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).ensureReady()).publishService();
            if (videoPublishEditModel != null) {
                if (!VideoPublishEditModelExtKt.LJJLIIIJLJLI(videoPublishEditModel)) {
                    videoPublishEditModel.getSaveLocalModel().setSaveLocalType("no_block");
                    SaveLocalExtendedKt.LJ(0, c0s87.LIZLLL, c0s87.LIZ, videoPublishEditModel);
                    return;
                } else {
                    videoPublishEditModel.getSaveLocalModel().setSaveLocalType("block");
                    iAVPublishServicePublishService2.saveEditVideoToLocal(c0s87.LIZ, c0s87.LIZIZ, c0s87.LIZJ);
                    return;
                }
            }
            CreativeStyleToastFactory.LIZJ(C2268221DjV.LIZIZ(), C2268221DjV.LIZIZ().getString(R.string.__res_0x7f11656e));
            return;
        }
        if (pageAction instanceof C720480S7v) {
            C720480S7v c720480S7v = (C720480S7v) pageAction;
            Serializable serializableExtra2 = c720480S7v.LIZIZ.getSerializableExtra("args");
            Intrinsics.checkNotNull(serializableExtra2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel");
            VideoPublishEditModel videoPublishEditModel3 = (VideoPublishEditModel) serializableExtra2;
            ((IExternalService) ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).ensureReady()).publishService();
            videoPublishEditModel3.getSaveLocalModel().setSaveLocalType("no_block");
            SaveLocalExtendedKt.LJ(3, c720480S7v.LIZLLL, c720480S7v.LIZ, videoPublishEditModel3);
            return;
        }
        if (pageAction instanceof C0S8A) {
            C0S8A c0s8a = (C0S8A) pageAction;
            c0s8a.LIZIZ.getEditContextModel().setVideoType(7);
            if (Intrinsics.areEqual(c0s8a.LIZJ, Boolean.TRUE)) {
                c0s8b = new IImPublishShareService.IPublishShareCallBack<Boolean>() { // from class: X.0S8B
                    @Override // com.ss.android.ugc.aweme.im.service.shoot.IImPublishShareService.IPublishShareCallBack
                    public final void callBack(Boolean bool) {
                        boolean zBooleanValue = bool.booleanValue();
                        if (zBooleanValue) {
                            IAVPublishService iAVPublishServicePublishService3 = ((IExternalService) ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).ensureReady()).publishService();
                            Intent intent5 = ((C0S8A) pageAction).LIZLLL;
                            if (intent5 != null) {
                                intent5.putExtra("is_sync_daily", zBooleanValue);
                            }
                            Activity activity3 = ((C0S8A) pageAction).LIZ;
                            Intrinsics.checkNotNull(activity3, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                            iAVPublishServicePublishService3.quickPublish((FragmentActivity) activity3, ((C0S8A) pageAction).LIZLLL, "video_edit_page");
                        }
                    }
                };
            }
            ((C0S6X) ServiceManager.get().getService(C0S6X.class)).LJIIIIZZ(c0s8a.LIZ, c0s8a.LIZIZ, c0s8b);
            return;
        }
        if (pageAction instanceof C0S8C) {
            C2268221DjV.LIZ().LJJJJJ().clearCheckPoint();
            C701690RXo.LJ().LJI(null, false);
            C0S8C c0s8c = (C0S8C) pageAction;
            Activity activity3 = c0s8c.LIZ;
            VideoPublishEditModel videoPublishEditModel4 = c0s8c.LIZIZ;
            AwemeDraft awemeDraft = c0s8c.LJ;
            if (activity3 == null || videoPublishEditModel4 == null) {
                return;
            }
            if (VideoPublishEditModelExtKt.LJJLIIJ(videoPublishEditModel4) && !videoPublishEditModel4.isRealDraft()) {
                CreativeStyleToastFactory.LIZJ(activity3, activity3.getString(R.string.__res_0x7f11658b));
                LIZIZ(activity3);
                return;
            }
            Intent intent5 = activity3.getIntent();
            if (intent5 != null && intent5.getBooleanExtra("extra_enter_from_live", false)) {
                Intent intent6 = new Intent();
                if (videoPublishEditModel4.publishFromLiveHighLight()) {
                    LiveResponseModel liveResponseModel = new LiveResponseModel();
                    liveResponseModel.setCode(1);
                    liveResponseModel.setType("highlight");
                    liveResponseModel.setStatus("draft");
                    intent6.putExtra("live_highlight_responce", liveResponseModel);
                } else if (videoPublishEditModel4.publishFromLiveScreenCapture()) {
                    intent6.putExtra("live_capture_responce", "draft");
                }
                if (!LIZLLL(videoPublishEditModel4, "live") && (videoPublishEditModel4.isQuickSaveDraft() || (videoPublishEditModel4.isQuickSaveDraftFromBegForStay() && !videoPublishEditModel4.publishFromLive()))) {
                    CreativeStyleToastFactory.LIZJ(activity3, activity3.getString(R.string.__res_0x7f11658b));
                }
                activity3.setResult(9, intent6);
                C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Save for Live, quickSaveType: ");
                sb.append(videoPublishEditModel4.getQuickSaveType());
                C1G59.LIZJ(c1776250wDM, StringBuilderCache.release(sb));
                LIZIZ(activity3);
                return;
            }
            if (!c0s8c.LIZJ && !videoPublishEditModel4.isFromCreatorWeekly && !videoPublishEditModel4.getEditReportModel().getPublishNoLanding()) {
                Intent intent7 = new Intent();
                intent7.putExtra("com.ss.android.ugc.aweme.intent.extra.EXTRA_AWEME_DRAFT", true);
                videoPublishEditModel4.setMainBusinessData(MainBusinessContext.updateSDKShareContextWhenSaveOrPost(videoPublishEditModel4.isRealDraft(), videoPublishEditModel4.getMainBusinessData()));
                ShareContext shareContext = (ShareContext) GsonProtectorUtils.fromJson(C2317371Fga.LIZIZ, MainBusinessContext.getShareContext(videoPublishEditModel4.getMainBusinessContext()), ShareContext.class);
                if (shareContext != null && !videoPublishEditModel4.isRealDraft()) {
                    intent7.putExtra("com.ss.android.ugc.aweme.intent.extra.EXTRA_SHOW_OPEN_SHARE_DIALOG", shareContext);
                }
                boolean zLJII = ((C20786516Fo) C2268221DjV.LIZ().getApplicationService()).LJII();
                C1776250wDM c1776250wDM2 = C1776250wDM.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("SaveDraft publishContainerActivityClassAlive:");
                sb2.append(zLJII);
                C1G59.LIZJ(c1776250wDM2, StringBuilderCache.release(sb2));
                if (!zLJII) {
                    intent7.putExtra("enable_optimize_main_not_in_stack", true);
                }
                if (videoPublishEditModel4.isRealDraft()) {
                    C428370GkC.LIZ(new C0QZ9());
                    if (!LIZLLL(videoPublishEditModel4, null) && videoPublishEditModel4.isQuickSaveDraft() && videoPublishEditModel4.isQuickSaveDraft()) {
                        EventBus.getDefault().postSticky(new C0S8N(videoPublishEditModel4.getQuickSaveType(), awemeDraft));
                    }
                    LIZIZ(activity3);
                } else {
                    if (videoPublishEditModel4.isQuickSaveDraftFromBegForStay() || videoPublishEditModel4.isQuickSaveDraft()) {
                        if (Intrinsics.areEqual(videoPublishEditModel4.getEditReportModel().getShootWay(), "comment_share") && StringUtilsKt.isNonNullOrEmpty(videoPublishEditModel4.getEditReportModel().getImageCommentId())) {
                            LIZIZ(activity3);
                            return;
                        }
                        C2268221DjV.LIZ().LJJLL();
                        C0TQ4 c0tq42 = C0TQ4.LIZ;
                        if (c0tq42.LJII(videoPublishEditModel4, shareContext)) {
                            CreativeStyleToastFactory.LIZJ(activity3, activity3.getString(R.string.__res_0x7f11658b));
                            Function0<Unit> function0 = c0s8c.LJFF;
                            if (function0 != null) {
                                function0.invoke();
                            }
                            EventBus.getDefault().post(new C0S8O());
                            C2268221DjV.LIZ().LJJLL();
                            c0tq42.LJIIIZ(activity3, awemeDraft, videoPublishEditModel4, 1);
                            return;
                        }
                    }
                    intent7.addFlags(335544320);
                    if (Intrinsics.areEqual(videoPublishEditModel4.getRecordModel().isFromFragmentRecordPage(), Boolean.TRUE) && (interfaceC765020TsvLIZ = C2268221DjV.LIZ()) != null && (iRecordPageFragmentServiceLJJIFFI = interfaceC765020TsvLIZ.LJJIFFI()) != null) {
                        iRecordPageFragmentServiceLJJIFFI.exitRecordFragment(false, false);
                    }
                    if (!LIZLLL(videoPublishEditModel4, null) && videoPublishEditModel4.isQuickSaveDraftFromBegForStay()) {
                        CreativeStyleToastFactory.LIZJ(activity3, activity3.getString(R.string.__res_0x7f11658b));
                    }
                    intent7.setClass(activity3, ((C20786516Fo) C2268221DjV.LIZ().getApplicationService()).LJ());
                    GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity3, intent7);
                }
                activity3.overridePendingTransition(0, R.anim.bottom_out);
                return;
            }
            if (videoPublishEditModel4.isQuickSaveDraft() || videoPublishEditModel4.isQuickSaveDraftFromBegForStay()) {
                CreativeStyleToastFactory.LIZJ(activity3, activity3.getString(R.string.__res_0x7f11658b));
            }
            if (videoPublishEditModel4.getEditReportModel().getPublishNoLanding() && (publishNoLandingStack = videoPublishEditModel4.getEditReportModel().getPublishNoLandingStack()) != null && publishNoLandingStack.processActivityStack(true, new ALambdaS885S0100000_1(activity3, 335))) {
                C1G59.LJIILIIL(C0TIA.LIZIZ, "EditStage quitAction processActivityStack");
                return;
            }
            if (c0s8c.LIZLLL) {
                C428370GkC.LIZ(new C0QZ9());
            }
            C1G59.LIZJ(C1776250wDM.LIZIZ, "SaveDraft to OtherPlatform");
            LIZIZ(activity3);
            return;
        }
        if (pageAction instanceof C720470S7u) {
            C720470S7u c720470S7u = (C720470S7u) pageAction;
            c720470S7u.LIZIZ.getEditContextModel().setVideoType(7);
            ((C0S6X) ServiceManager.get().getService(C0S6X.class)).LJII(c720470S7u.LIZ, c720470S7u.LIZIZ);
            return;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static C709060Rkr LIZJ(FragmentActivity activity, Intent intent) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(intent, "intent");
        C709060Rkr c709060RkrJ4 = VEVideoPublishEditActivity.J4(activity, intent);
        Intrinsics.checkNotNullExpressionValue(c709060RkrJ4, "genEditModel(...)");
        return c709060RkrJ4;
    }

    public static boolean LIZLLL(VideoPublishEditModel videoPublishEditModel, String str) {
        if (videoPublishEditModel.isQuickSaveDraft()) {
            C2268221DjV.LIZ().LJJIIZ();
            if (DraftServiceOld.LIZ.LJIILLIIL(videoPublishEditModel)) {
                IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).draftService().consumeReShootGuideIfAny(str);
                return true;
            }
            return false;
        }
        return false;
    }
}
