package X;

import Y.AObjectS25S1000000_18;
import Y.AObjectS304S0100000_13;
import Y.ARunnableS155S0200000_18;
import Y.ARunnableS39S0400000_42;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.component.EventActivityComponent;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.out.AVServiceImpl;
import com.ss.android.ugc.aweme.port.internal.MainActivityCallback;
import com.ss.android.ugc.aweme.port.internal.VideoRecordPreferences;
import com.ss.android.ugc.aweme.publish.event.VideoPublishEvent;
import com.ss.android.ugc.aweme.scheduler.PublishScheduler;
import com.ss.android.ugc.aweme.scheduler.PublishTask;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.publish.IPublishService;
import com.ss.android.ugc.aweme.services.video.IAVPublishService;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.CreateAwemeResponse;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.publish.RealStartPublishServiceFrom;
import com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld;
import com.ss.ugc.aweme.commerce.Anchor;
import com.ss.ugc.aweme.creative.PublishModel;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import org.greenrobot.eventbus.EventBus;

/* renamed from: X.0TMa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C749650TMa {
    public static final C749650TMa LIZ = new C749650TMa();

    /* JADX WARN: Removed duplicated region for block: B:291:0x06b7  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x06e2  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x0759  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0235  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LJIIIIZZ(com.ss.android.ugc.aweme.shortvideo.publish.RealStartPublishServiceFrom r30, androidx.fragment.app.FragmentActivity r31, android.os.Bundle r32, java.lang.String r33, java.util.List r34) {
        /*
            Method dump skipped, instructions count: 2079
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C749650TMa.LJIIIIZZ(com.ss.android.ugc.aweme.shortvideo.publish.RealStartPublishServiceFrom, androidx.fragment.app.FragmentActivity, android.os.Bundle, java.lang.String, java.util.List):java.lang.String");
    }

    public static String LJFF() {
        String uploadRecoverPath = ((VideoRecordPreferences) new C841800WtT().LIZ(C2317371Fga.LIZ, VideoRecordPreferences.class)).getUploadRecoverPath();
        C0GHI c0ghi = C0GHI.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showUploadRecoverIfNeed getUploadRecoverPath path:");
        sb.append(uploadRecoverPath);
        C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb));
        return uploadRecoverPath;
    }

    public static void LIZIZ(String str) {
        CreativeMonitorExperiment.LJII("publish_service_cancel", new AObjectS25S1000000_18(str, 0));
        PublishScheduler.cancelPrePublish("", str);
    }

    public static void LJ(final IPublishService.OnGetRecoverDraftCallback onGetRecoverDraftCallback) {
        final String strLJFF = LJFF();
        if (!TextUtils.isEmpty(strLJFF) && !TextUtils.equals(strLJFF, "check_point") && !TextUtils.equals(strLJFF, "pre_publish")) {
            AVServiceImpl.LIZIZ().draftService().LJI().execute(new Runnable() { // from class: X.0TMb
                @Override // java.lang.Runnable
                public final void run() {
                    String str = strLJFF;
                    IPublishService.OnGetRecoverDraftCallback onGetRecoverDraftCallback2 = onGetRecoverDraftCallback;
                    C2268221DjV.LIZ().LJJIIZ();
                    C1301720jrz.LIZ(new ARunnableS155S0200000_18(DraftServiceOld.LIZ.LJIJI(str), onGetRecoverDraftCallback2, 0));
                }
            });
        } else {
            onGetRecoverDraftCallback.onFail();
        }
    }

    public static void LJIIJ(String str) {
        C0GHI c0ghi = C0GHI.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showUploadRecoverIfNeed setUploadRecoverPath path:");
        sb.append(str);
        C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb));
        ((VideoRecordPreferences) new C841800WtT().LIZ(C2317371Fga.LIZ, VideoRecordPreferences.class)).setUploadRecoverPath(str);
    }

    public static void LIZLLL(AwemeDraft awemeDraft) {
        try {
            C545560LLb c545560LLb = C545560LLb.LIZJ;
            c545560LLb.LJIIJ("genCreateRoomTopic currentTimeMillis start" + System.currentTimeMillis() + " PublishStartLive.isEnable() = " + ABManager.getInstance().getBooleanValue(true, "enable_publish_start_live", 31744, true));
            if (ABManager.getInstance().getBooleanValue(true, "enable_publish_start_live", 31744, true) && awemeDraft != null) {
                PublishModel publishModelLJLJLJ = awemeDraft.LJLJLJ();
                if (publishModelLJLJLJ == null) {
                    c545560LLb.LJIIJ("genCreateRoomTopic PublishModel == null");
                    return;
                }
                HashMap map = new HashMap();
                map.put("creation_id", awemeDraft.LJJIII());
                map.put(MiPushMessage.KEY_TITLE, publishModelLJLJLJ.getTitle());
                map.put("text", publishModelLJLJLJ.getText());
                if (awemeDraft.LJJIJ() != null && awemeDraft.LJJIJ().getCommerce() != null && awemeDraft.LJJIJ().getCommerce().getAnchor() != null) {
                    map.put("anchor_id", awemeDraft.LJJIJ().getCommerce().getAnchor().getId());
                    map.put("anchor_type", String.valueOf(awemeDraft.LJJIJ().getCommerce().getAnchor().getType()));
                    map.put("anchor_tag", awemeDraft.LJJIJ().getCommerce().getAnchor().getTag());
                    map.put("anchor_content", awemeDraft.LJJIJ().getCommerce().getAnchor().getContent());
                    map.put("anchor_title", awemeDraft.LJJIJ().getCommerce().getAnchor().getTitle());
                }
                ArrayList<Map<String, String>> arrayList = new ArrayList<>();
                for (TextExtraStruct textExtraStruct : publishModelLJLJLJ.getTextExtra()) {
                    if (textExtraStruct != null) {
                        HashMap map2 = new HashMap();
                        map2.put("start", String.valueOf(textExtraStruct.getStart()));
                        map2.put("end", String.valueOf(textExtraStruct.getEnd()));
                        map2.put("hashtag_name", textExtraStruct.getHashTagName());
                        map2.put("acc_type", String.valueOf(textExtraStruct.getType()));
                        map2.put("acc_subtype", String.valueOf(textExtraStruct.getSubtype()));
                        map2.put("length", String.valueOf(textExtraStruct.getCustomizeIconLength()));
                        map2.put("user_id", textExtraStruct.getUserId());
                        map2.put("follow_status", String.valueOf(textExtraStruct.getUserFollowStatus()));
                        arrayList.add(map2);
                    }
                }
                LiveOuterService.LLLLLLIL().genCreateRoomTopic(map, arrayList);
                return;
            }
            c545560LLb.LJIIJ("genCreateRoomTopic draft == null或开关关闭");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pu.pub44", "genCreateRoomTopic", "java/lang/Exception", ProfileManager.VERSION);
            C545560LLb.LIZJ.LJIIJ("genCreateRoomTopic currentTimeMillis exception" + System.currentTimeMillis());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static boolean LJII(Activity activity, BaseShortVideoContext baseShortVideoContext) {
        if (baseShortVideoContext != null && baseShortVideoContext.getEditReportModel().getPublishNoLanding() && baseShortVideoContext.getEditReportModel().getPublishNoLandingStack() != null && baseShortVideoContext.getEditReportModel().getPublishNoLandingStack().processActivityStack(true, new AObjectS304S0100000_13(activity, 3))) {
            return true;
        }
        return false;
    }

    public static boolean LJI(FragmentActivity fragmentActivity, Intent intent) {
        IAVPublishService iAVPublishServicePublishService;
        String lastTaskId;
        com.ss.android.ugc.aweme.shortvideo.publish.PublishModel publishModel;
        C20844016ah c20844016ah = (C20844016ah) C2317371Fga.LJIILLIIL;
        c20844016ah.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PublishServiceImpl process publish intent:");
        sb.append(intent.getExtras());
        CrashlyticsWrapper.log(4, "Tools-Client", StringBuilderCache.release(sb));
        Aweme aweme = (Aweme) intent.getSerializableExtra("aweme");
        CreateAwemeResponse createAwemeResponse = (CreateAwemeResponse) intent.getSerializableExtra("aweme_response");
        if (aweme != null) {
            CrashlyticsWrapper.log("processPublish.processPublish()");
            EventActivityComponent.LIZJ(fragmentActivity, createAwemeResponse, new ARunnableS39S0400000_42(c20844016ah, aweme, fragmentActivity, createAwemeResponse, 0));
            return true;
        }
        if (intent.hasExtra("com.ss.android.ugc.aweme.intent.extra.EXTRA_AWEME_DRAFT")) {
            CrashlyticsWrapper.log("processPublish. EXTRA_AWEME_DRAFT ");
            return true;
        }
        C21588319Ty.LIZIZ.init();
        if (intent.hasExtra("multi_publish_id") && !intent.getBooleanExtra("enter_record_from_other_platform", false)) {
            return new MainActivityCallback(fragmentActivity, intent.getStringArrayListExtra("multi_publish_id")).isBindSuccess;
        }
        if (intent.getBooleanExtra("enable_main_always_bind_publish", false) && (publishModel = iAVPublishServicePublishService.getPublishModel((lastTaskId = (iAVPublishServicePublishService = IExternalService.Companion.getOrDefault().publishService()).getLastTaskId()))) != null && publishModel.getPrePublishType() == 0 && iAVPublishServicePublishService.isPublishing() && !TextUtils.equals(publishModel.getShootWay(), "close_friends_moment")) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(lastTaskId);
            return new MainActivityCallback(fragmentActivity, arrayList).isBindSuccess;
        }
        return false;
    }

    public static Intent LIZJ(RealStartPublishServiceFrom realStartPublishServiceFrom, Bundle bundle, AwemeDraft awemeDraft) {
        Intent intent = new Intent();
        intent.putExtra("publish_bundle", bundle);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PublishServiceImpl_createPublishIntent_");
        sb.append(realStartPublishServiceFrom.name());
        intent.putExtra("route_cid", StringBuilderCache.release(sb));
        String strStartPreStartTask = PublishScheduler.startPreStartTask(realStartPublishServiceFrom, bundle, awemeDraft);
        if (TextUtils.isEmpty(strStartPreStartTask)) {
            C545560LLb.LIZJ.LJIIJ("PublishServiceImpl  pre publish fail ，go generic publish");
            strStartPreStartTask = PublishScheduler.addPublishTask(realStartPublishServiceFrom, bundle, awemeDraft);
            PublishScheduler.startCacheTask(true);
        }
        if (strStartPreStartTask == null) {
            C1G59.LJI(C0GHI.LIZIZ, "Already In publish, can not start new");
            return null;
        }
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add(strStartPreStartTask);
        intent.putStringArrayListExtra("multi_publish_id", arrayList);
        return intent;
    }

    public static void LJIIIZ(Bundle bundle, String str, boolean z) {
        boolean z2;
        VideoPublishEvent videoPublishEvent = new VideoPublishEvent(z);
        if (str == null) {
            str = "";
        }
        com.ss.android.ugc.aweme.shortvideo.publish.PublishModel publishModel = PublishScheduler.getPublishModel(str);
        if (publishModel != null) {
            videoPublishEvent.setCreationId(publishModel.getCreationId());
            Anchor anchor = publishModel.getEditModel().getCommerceModel().getAnchor();
            if (anchor != null && !TextUtils.isEmpty(anchor.getContent())) {
                z2 = true;
            } else {
                z2 = false;
            }
            videoPublishEvent.setHasAnchorAttach(z2);
        }
        videoPublishEvent.setUsedStickerId(bundle.getString("extra_sticker_id"));
        videoPublishEvent.setShareBgmMusicId(bundle.getString("miniapp_share_douyin_bgm_music", ""));
        videoPublishEvent.setShareBgmStatusCode(bundle.getInt("miniapp_share_douyin_bgm_status_code"));
        videoPublishEvent.setIsPrivateShare(bundle.getBoolean("extra_privateType", false));
        EventBus.getDefault().post(videoPublishEvent);
    }

    public static PublishTask LIZ(final String str, final String str2, boolean z, boolean z2) {
        CreativeMonitorExperiment.LJII("publish_service_cancel", new Function1() { // from class: X.0TMc
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                String str3 = str;
                String str4 = str2;
                EventMapBuilder eventMapBuilder = (EventMapBuilder) obj;
                eventMapBuilder.appendParam("invoke_type", "cancelSynthetise");
                eventMapBuilder.appendParam(Scene.SCENE_SERVICE, str3);
                eventMapBuilder.appendParam(MiPushCommandMessage.KEY_REASON, str4);
                return null;
            }
        });
        PublishTask publishTaskCancelPrePublish = PublishScheduler.cancelPrePublish("", str2);
        if (z) {
            PublishScheduler.deletePrePublishTaskDraftDB(publishTaskCancelPrePublish, z2);
        }
        return publishTaskCancelPrePublish;
    }

    public static String LJIILIIL(RealStartPublishServiceFrom realStartPublishServiceFrom, FragmentActivity fragmentActivity, Bundle bundle, AwemeDraft awemeDraft) {
        boolean z;
        C1G59.LJIILIIL(C0GHI.LIZIZ, "PublishServiceImpl startPublish publish");
        ArrayList arrayList = new ArrayList();
        arrayList.add(awemeDraft);
        String strLJIIIIZZ = LJIIIIZZ(realStartPublishServiceFrom, fragmentActivity, bundle, null, arrayList);
        if (strLJIIIIZZ != null) {
            z = true;
        } else {
            z = false;
        }
        LJIIIZ(bundle, strLJIIIIZZ, z);
        LIZLLL(awemeDraft);
        return strLJIIIIZZ;
    }

    public static void LJIIL(RealStartPublishServiceFrom realStartPublishServiceFrom, FragmentActivity fragmentActivity, Bundle bundle, List list) {
        boolean z;
        C1G59.LJIILIIL(C0GHI.LIZIZ, "PublishServiceImpl startPublish publish");
        String strLJIIIIZZ = LJIIIIZZ(realStartPublishServiceFrom, fragmentActivity, bundle, null, list);
        if (strLJIIIIZZ != null) {
            z = true;
        } else {
            z = false;
        }
        LJIIIZ(bundle, strLJIIIIZZ, z);
        if (list.size() > 0) {
            LIZLLL((AwemeDraft) list.get(0));
        }
    }

    public static void LJIIJJI(RealStartPublishServiceFrom realStartPublishServiceFrom, FragmentActivity fragmentActivity, Bundle bundle, String str, AwemeDraft awemeDraft) {
        boolean z;
        C1G59.LJIILIIL(C0GHI.LIZIZ, "PublishServiceImpl startPublish publish");
        ArrayList arrayList = new ArrayList();
        arrayList.add(awemeDraft);
        if (LJIIIIZZ(realStartPublishServiceFrom, fragmentActivity, bundle, str, arrayList) != null) {
            z = true;
        } else {
            z = false;
        }
        LJIIIZ(bundle, str, z);
        LIZLLL(awemeDraft);
    }
}
