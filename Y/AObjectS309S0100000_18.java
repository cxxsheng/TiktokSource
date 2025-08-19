package Y;

import O.O;
import X.C0SAL;
import X.C0TEQ;
import X.C0TH7;
import X.C0THC;
import X.C0TID;
import X.C0U4E;
import X.C1301720jrz;
import X.C20832416Xf;
import X.C2317371Fga;
import X.C420420GTt;
import X.C430240GnD;
import X.C545560LLb;
import X.C701360RWh;
import X.C745070T4k;
import X.C746240T8x;
import X.C747690TEm;
import X.C751140TRt;
import X.C756580TfJ;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.pitaya.PublishPitayaHelper;
import com.ss.android.ugc.aweme.port.in.recommend.RecommendCoverBean;
import com.ss.android.ugc.aweme.port.in.recommend.RecommendCoverElementBean;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.services.publish.GoodsPublishModel;
import com.ss.android.ugc.aweme.services.publish.HotSpotTagPublishModel;
import com.ss.android.ugc.aweme.services.publish.LiveRecordChannelPublishModel;
import com.ss.android.ugc.aweme.services.publish.PoiPublishModel;
import com.ss.android.ugc.aweme.setting.RecommendCoverExperiment2;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPreviewInfo;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCheck;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCheckModel;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishDeclareModel;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishExtKt;
import com.ss.android.ugc.aweme.shortvideo.ui.PermissionSettingItem;
import com.ss.android.ugc.aweme.shortvideo.ui.UserAutonomyStatementDialog;
import com.ss.android.ugc.aweme.shortvideo.ui.VideoPublishActivity;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.shortvideo.util.PublishMobHelper;
import com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.android.ugc.effectmanager.common.utils.CollectionUtil;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.creative.NewCoverMobParams;
import com.ss.ugc.aweme.live.LiveModel;
import com.xiaomi.mipush.sdk.Constants;
import dmt.av.video.SynthesisSettingsResolverKt;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public class AObjectS309S0100000_18 implements Function1 {
    public final int $t;
    public Object l0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            case 18:
                return invoke$18(this, obj);
            case 19:
                return invoke$19(this, obj);
            case 20:
                return invoke$20(this, obj);
            case 21:
                return invoke$21(this, obj);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj);
            case 24:
                return invoke$24(this, obj);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj);
            case 26:
                return invoke$26(this, obj);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj);
            case 28:
                return invoke$28(this, obj);
            case 29:
                return invoke$29(this, obj);
            case 30:
                return invoke$30(this, obj);
            case 31:
                return invoke$31(this, obj);
            case 32:
                return invoke$32(this, obj);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this, obj);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this, obj);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this, obj);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this, obj);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this, obj);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this, obj);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this, obj);
            default:
                return null;
        }
    }

    public AObjectS309S0100000_18(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object invoke$2(AObjectS309S0100000_18 aObjectS309S0100000_18, Object obj) {
        C747690TEm c747690TEm = (C747690TEm) obj;
        C0TID c0tid = ((C0THC) aObjectS309S0100000_18.l0).LJ;
        if (c0tid != null) {
            c0tid.LIZ(c747690TEm);
            return null;
        }
        return null;
    }

    public static final Object invoke$23(AObjectS309S0100000_18 aObjectS309S0100000_18, Object obj) {
        ((EventMapBuilder) obj).appendParam(((EventMapBuilder) aObjectS309S0100000_18.l0).builder());
        return null;
    }

    public static final Object invoke$3(AObjectS309S0100000_18 aObjectS309S0100000_18, Object obj) {
        PublishExtKt.LJIIIZ((AwemeDraft) obj, ((C0TH7) aObjectS309S0100000_18.l0).F);
        return null;
    }

    public static final Object invoke$30(AObjectS309S0100000_18 aObjectS309S0100000_18, Object obj) {
        ((EventMapBuilder) obj).appendParam(((EventMapBuilder) aObjectS309S0100000_18.l0).builder());
        return null;
    }

    public static final Object invoke$0(AObjectS309S0100000_18 aObjectS309S0100000_18, Object obj) {
        CallScope callScope = (CallScope) obj;
        callScope.on(3, new ARunnableS354S0100000_18((List) aObjectS309S0100000_18.l0, 0));
        return callScope.onDefault(new ARunnableS147S0000000_10(11));
    }

    public static final Object invoke$10(AObjectS309S0100000_18 aObjectS309S0100000_18, Object obj) {
        ((EventMapBuilder) obj).appendParam("local_preference", ((VideoPublishActivity) aObjectS309S0100000_18.l0).f.nearbyModel.getDouyinNearbyPublishMode());
        return null;
    }

    public static final Object invoke$13(AObjectS309S0100000_18 aObjectS309S0100000_18, Object obj) {
        C0TH7 c0th7 = (C0TH7) aObjectS309S0100000_18.l0;
        GoodsPublishModel goodsPublishModel = (GoodsPublishModel) obj;
        c0th7.getClass();
        if (!TextUtils.isEmpty(goodsPublishModel.getGoodsDraftId())) {
            c0th7.F.shopDraftId = goodsPublishModel.getGoodsDraftId();
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$15(AObjectS309S0100000_18 aObjectS309S0100000_18, Object obj) {
        C0TH7 c0th7 = (C0TH7) aObjectS309S0100000_18.l0;
        CallScope callScope = (CallScope) obj;
        c0th7.getClass();
        callScope.on(2, new AObjectS498S0100000_18(c0th7, 25));
        return callScope.onDefault(new ARunnableS150S0000000_18(0));
    }

    public static final Object invoke$16(AObjectS309S0100000_18 aObjectS309S0100000_18, Object obj) {
        PermissionSettingItem permissionSettingItem = (PermissionSettingItem) aObjectS309S0100000_18.l0;
        permissionSettingItem.getClass();
        CreativeLoginDSLKt.LJ((C420420GTt) obj, new C430240GnD(permissionSettingItem.getContext(), "video_post_page", "permission_setting", (Bundle) null));
        return Unit.INSTANCE;
    }

    public static final Object invoke$24(AObjectS309S0100000_18 aObjectS309S0100000_18, Object obj) {
        VideoPublishActivity videoPublishActivity = (VideoPublishActivity) aObjectS309S0100000_18.l0;
        int i = VideoPublishActivity.f12579t;
        videoPublishActivity.getClass();
        CreativeLoginDSLKt.LJII((C420420GTt) obj, new AObjectS498S0100000_18(videoPublishActivity, 18));
        return Unit.INSTANCE;
    }

    public static final Object invoke$28(AObjectS309S0100000_18 aObjectS309S0100000_18, Object obj) {
        C746240T8x c746240T8x = (C746240T8x) aObjectS309S0100000_18.l0;
        c746240T8x.getClass();
        C2317371Fga.LJJIII.LJJIIZ();
        DraftServiceOld draftServiceOld = DraftServiceOld.LIZ;
        C756580TfJ.LIZ.execute(new ARunnableS155S0200000_18(c746240T8x, (AwemeDraft) obj, 3));
        return null;
    }

    public static final Object invoke$29(AObjectS309S0100000_18 aObjectS309S0100000_18, Object obj) {
        ((C0TH7) aObjectS309S0100000_18.l0).F.setPOIModel(((PoiPublishModel) obj).getPoiModel());
        return Unit.INSTANCE;
    }

    public static final Object invoke$31(AObjectS309S0100000_18 aObjectS309S0100000_18, Object obj) {
        C0TH7 c0th7 = (C0TH7) aObjectS309S0100000_18.l0;
        CallScope callScope = (CallScope) obj;
        c0th7.getClass();
        callScope.on(2, new AObjectS498S0100000_18(c0th7, 15));
        return callScope.onDefault(new ARunnableS150S0000000_18(0));
    }

    public static final Object invoke$32(AObjectS309S0100000_18 aObjectS309S0100000_18, Object obj) {
        C0TH7 c0th7 = (C0TH7) aObjectS309S0100000_18.l0;
        CallScope callScope = (CallScope) obj;
        c0th7.getClass();
        callScope.on(2, new AObjectS498S0100000_18(c0th7, 13));
        return callScope.onDefault(new ARunnableS150S0000000_18(0));
    }

    public static final Object invoke$34(AObjectS309S0100000_18 aObjectS309S0100000_18, Object obj) {
        CallScope callScope = (CallScope) obj;
        callScope.on(2, new AObjectS498S0100000_18((AtomicBoolean) aObjectS309S0100000_18.l0, 35));
        return callScope.onDefault(new ARunnableS147S0000000_10(11));
    }

    public static final Object invoke$35(AObjectS309S0100000_18 aObjectS309S0100000_18, Object obj) {
        C701360RWh c701360RWh = (C701360RWh) aObjectS309S0100000_18.l0;
        EventMapBuilder eventMapBuilder = (EventMapBuilder) obj;
        eventMapBuilder.appendParam("toast_type", "10");
        eventMapBuilder.appendParam("task_id", c701360RWh.LIZ);
        eventMapBuilder.appendParam("business_type", c701360RWh.LJIILJJIL);
        return null;
    }

    public static final Object invoke$36(AObjectS309S0100000_18 aObjectS309S0100000_18, Object obj) {
        C701360RWh c701360RWh = (C701360RWh) aObjectS309S0100000_18.l0;
        EventMapBuilder eventMapBuilder = (EventMapBuilder) obj;
        eventMapBuilder.appendParam("toast_type", "10");
        eventMapBuilder.appendParam("task_id", c701360RWh.LIZ);
        eventMapBuilder.appendParam("business_type", c701360RWh.LJIILJJIL);
        return null;
    }

    public static final Object invoke$37(AObjectS309S0100000_18 aObjectS309S0100000_18, Object obj) {
        C701360RWh c701360RWh = (C701360RWh) aObjectS309S0100000_18.l0;
        EventMapBuilder eventMapBuilder = (EventMapBuilder) obj;
        eventMapBuilder.appendParam("toast_type", GeckoXAdapter.DEFAULT_BUCKET_ID);
        eventMapBuilder.appendParam("task_id", c701360RWh.LIZ);
        eventMapBuilder.appendParam("business_type", c701360RWh.LJIILJJIL);
        return null;
    }

    public static final Object invoke$39(AObjectS309S0100000_18 aObjectS309S0100000_18, Object obj) {
        C0U4E c0u4e = (C0U4E) aObjectS309S0100000_18.l0;
        CallScope callScope = (CallScope) obj;
        c0u4e.getClass();
        callScope.on(4, new ARunnableS354S0100000_18(c0u4e, 11));
        return callScope.onDefault(new ARunnableS354S0100000_18(c0u4e, 12));
    }

    public static final Object invoke$9(AObjectS309S0100000_18 aObjectS309S0100000_18, Object obj) {
        int liveRecordPublishChannel;
        LiveRecordChannelPublishModel liveRecordChannelPublishModel = (LiveRecordChannelPublishModel) obj;
        VideoPublishEditModel videoPublishEditModel = ((C0TH7) aObjectS309S0100000_18.l0).F;
        LiveModel liveModel = videoPublishEditModel.livePublishModel;
        if (liveModel != null) {
            if (videoPublishEditModel.fromDraft()) {
                liveRecordPublishChannel = 0;
            } else {
                liveRecordPublishChannel = liveRecordChannelPublishModel.getLiveRecordPublishChannel();
            }
            liveModel.setPublishChannel(liveRecordPublishChannel);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS309S0100000_18 aObjectS309S0100000_18, Object obj) throws JSONException {
        C745070T4k c745070T4k = (C745070T4k) aObjectS309S0100000_18.l0;
        JSONObject jSONObject = (JSONObject) obj;
        c745070T4k.getClass();
        try {
            jSONObject.put("fileInfo", c745070T4k.LIZ.toString());
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.syn9", "lam5err4", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static final Object invoke$14(AObjectS309S0100000_18 aObjectS309S0100000_18, Object obj) {
        C0TH7 c0th7 = (C0TH7) aObjectS309S0100000_18.l0;
        HotSpotTagPublishModel hotSpotTagPublishModel = (HotSpotTagPublishModel) obj;
        c0th7.F.hotSpotTag = hotSpotTagPublishModel.getTag();
        c0th7.F.hotSpotSentence = hotSpotTagPublishModel.getId();
        c0th7.F.sentenceId = hotSpotTagPublishModel.getId();
        return Unit.INSTANCE;
    }

    public static final Object invoke$17(AObjectS309S0100000_18 aObjectS309S0100000_18, Object obj) {
        EventMapBuilder eventMapBuilder = (EventMapBuilder) obj;
        eventMapBuilder.appendParam("creation_id", ((C0TH7) aObjectS309S0100000_18.l0).F.getEditContextModel().getCreationId());
        eventMapBuilder.appendParam("user_id", C2317371Fga.LJIJI.getCurrentUser().getUid());
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object invoke$18(AObjectS309S0100000_18 aObjectS309S0100000_18, Object obj) {
        T tInvoke;
        C0TH7 c0th7 = (C0TH7) aObjectS309S0100000_18.l0;
        C420420GTt c420420GTt = (C420420GTt) obj;
        c0th7.getClass();
        CreativeLoginDSLKt.LJII(c420420GTt, new AObjectS498S0100000_18(c0th7, 16));
        AObjectS498S0100000_18 aObjectS498S0100000_18 = new AObjectS498S0100000_18(c0th7, 17);
        Intrinsics.checkNotNullParameter(c420420GTt, "<this>");
        if (c420420GTt.LIZ) {
            tInvoke = aObjectS498S0100000_18.invoke();
        } else {
            tInvoke = 0;
        }
        c420420GTt.LIZIZ = tInvoke;
        return Unit.INSTANCE;
    }

    public static final Object invoke$21(AObjectS309S0100000_18 aObjectS309S0100000_18, Object obj) {
        C0TH7 c0th7 = (C0TH7) aObjectS309S0100000_18.l0;
        EventMapBuilder eventMapBuilder = (EventMapBuilder) obj;
        eventMapBuilder.appendParam("publish_action_trace_id", c0th7.v1);
        eventMapBuilder.appendParam(Scene.SCENE_SERVICE, "video_publish_page");
        eventMapBuilder.appendParam("is_enter_cover", c0th7.I ? 1 : 0);
        eventMapBuilder.appendParam("content_type", VideoPublishEditModelExtKt.LJIL(c0th7.F));
        eventMapBuilder.appendParam("publish_content_type", VideoPublishEditModelExtKt.LJJJJIZL(c0th7.F));
        return null;
    }

    public static final Object invoke$22(AObjectS309S0100000_18 aObjectS309S0100000_18, Object obj) throws JSONException {
        C0TH7 c0th7 = (C0TH7) aObjectS309S0100000_18.l0;
        JSONObject jSONObject = (JSONObject) obj;
        c0th7.getClass();
        try {
            jSONObject.put("video_type", 0);
            jSONObject.put("retry_publish", 0);
            jSONObject.put("video_upload_type", c0th7.g1 ? 1 : 0);
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.vid12", "lambda$mobPerformancePublish$82", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static final Object invoke$27(AObjectS309S0100000_18 aObjectS309S0100000_18, Object obj) {
        C0TH7 c0th7 = (C0TH7) aObjectS309S0100000_18.l0;
        String str = (String) obj;
        if (str == null) {
            FragmentActivity activity = c0th7.getActivity();
            if (activity != null) {
                CreativeStyleToastFactory.LIZJ(activity, activity.getString(R.string.__res_0x7f111fb2));
                return null;
            }
            return null;
        }
        c0th7.u.setImageBitmap(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(str));
        c0th7.oW();
        return null;
    }

    public static final Object invoke$33(AObjectS309S0100000_18 aObjectS309S0100000_18, Object obj) {
        C0TH7 c0th7 = (C0TH7) aObjectS309S0100000_18.l0;
        c0th7.getClass();
        C1301720jrz.LIZ(new ARunnableS354S0100000_18(c0th7, 8));
        C545560LLb.LIZJ.LJIIJ("tryStartPrePublish save draft failed");
        c0th7.b4 = false;
        c0th7.P3.onNext(Boolean.valueOf(c0th7.b4));
        return null;
    }

    public static final Object invoke$4(AObjectS309S0100000_18 aObjectS309S0100000_18, Object obj) {
        EventMapBuilder eventMapBuilder = (EventMapBuilder) obj;
        eventMapBuilder.appendParam("creation_id", ((C0TH7) aObjectS309S0100000_18.l0).F.getEditContextModel().getCreationId());
        eventMapBuilder.appendParam("user_id", C2317371Fga.LJIJI.getCurrentUser().getUid());
        return null;
    }

    public static final Object invoke$5(AObjectS309S0100000_18 aObjectS309S0100000_18, Object obj) {
        C0TH7 c0th7 = (C0TH7) aObjectS309S0100000_18.l0;
        PoiPublishModel poiPublishModel = (PoiPublishModel) obj;
        c0th7.getClass();
        if (poiPublishModel.getPoiModel() != null && !C20832416Xf.LJFF(poiPublishModel.getPoiModel())) {
            c0th7.V1.set(true);
            Keva.getRepo("poi_publish_guide").storeBoolean("has_publish_with_poi", true);
        } else {
            c0th7.V1.set(false);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$6(AObjectS309S0100000_18 aObjectS309S0100000_18, Object obj) {
        C0TH7 c0th7 = (C0TH7) aObjectS309S0100000_18.l0;
        c0th7.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("videoPublish result ");
        sb.append(obj);
        PublishPitayaHelper.LIZ(StringBuilderCache.release(sb));
        c0th7.V3.onNext(obj);
        return null;
    }

    public static final Object invoke$7(AObjectS309S0100000_18 aObjectS309S0100000_18, Object obj) {
        DuxPopupNotice duxPopupNotice;
        C0TH7 c0th7 = (C0TH7) aObjectS309S0100000_18.l0;
        c0th7.getClass();
        if (((Boolean) obj).booleanValue() && (duxPopupNotice = c0th7.Q) != null && duxPopupNotice.isShowing()) {
            PublishCheck.LJFF(2);
            c0th7.Q.hide();
            return null;
        }
        return null;
    }

    public static final Object invoke$8(AObjectS309S0100000_18 aObjectS309S0100000_18, Object obj) throws JSONException {
        C0TH7 c0th7 = (C0TH7) aObjectS309S0100000_18.l0;
        JSONObject jSONObject = (JSONObject) obj;
        c0th7.getClass();
        try {
            jSONObject.put("stay_time", System.currentTimeMillis() - c0th7.P);
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.vid12", "lambda$toPublish$73", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static final Object invoke$11(AObjectS309S0100000_18 aObjectS309S0100000_18, Object obj) throws Resources.NotFoundException {
        final String title;
        final C0TH7 c0th7 = (C0TH7) aObjectS309S0100000_18.l0;
        final PublishDeclareModel publishDeclareModel = (PublishDeclareModel) obj;
        if (publishDeclareModel != null) {
            c0th7.getClass();
            if (publishDeclareModel.getData() != null && c0th7.isAdded()) {
                c0th7.h.setVisibility(0);
                PublishMobHelper.LJJII();
                if (publishDeclareModel.getData().getTitle() == null) {
                    title = c0th7.getResources().getString(R.string.__res_0x7f1171e3);
                } else {
                    title = publishDeclareModel.getData().getTitle();
                }
                c0th7.dW(c0th7.h, title, "");
                c0th7.h.LJIILJJIL(R.drawable.__res_0x7f08345e, c0th7.FV(publishDeclareModel));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c0th7.h, new View.OnClickListener() { // from class: X.0TAp
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        final C0TH7 c0th72 = c0th7;
                        final PublishDeclareModel publishDeclareModel2 = publishDeclareModel;
                        final String str = title;
                        UserAutonomyStatementDialog.show(c0th72.getActivity().getSupportFragmentManager(), c0th72.F, publishDeclareModel2, "video_post_page", new Function2() { // from class: X.0TAq
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj2, Object obj3) {
                                C0TH7 c0th73 = c0th72;
                                String str2 = str;
                                PublishDeclareModel publishDeclareModel3 = publishDeclareModel2;
                                c0th73.dW(c0th73.h, str2, (String) obj3);
                                c0th73.h.LJIILJJIL(R.drawable.__res_0x7f08345e, c0th73.FV(publishDeclareModel3));
                                return null;
                            }
                        });
                    }
                });
                return null;
            }
        }
        c0th7.h.setVisibility(8);
        return null;
    }

    public static final Object invoke$12(AObjectS309S0100000_18 aObjectS309S0100000_18, Object obj) {
        DuxPopupNotice duxPopupNoticeLJIIIIZZ;
        C0TH7 c0th7 = (C0TH7) aObjectS309S0100000_18.l0;
        PublishCheckModel publishCheckModel = (PublishCheckModel) obj;
        c0th7.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("detect finish response-> ");
        sb.append(publishCheckModel);
        PublishCheck.LJII(StringBuilderCache.release(sb));
        if ((c0th7.f2283m.getValue() != null && PrivacyPermissionService.LIZIZ.LJJIII(Integer.valueOf(c0th7.f2283m.getValue().getFirst().getPermission()))) || !publishCheckModel.LJJLIIIJLLLLLLLZ() || !publishCheckModel.LJJLJLI() || c0th7.getActivity() == null || c0th7.getActivity().isFinishing() || (duxPopupNoticeLJIIIIZZ = PublishCheck.LJIIIIZZ(c0th7.getActivity(), publishCheckModel.LJJLIIIJLJLI(), publishCheckModel.LJJLJ())) == null) {
            return null;
        }
        c0th7.Q = duxPopupNoticeLJIIIIZZ;
        return null;
    }

    public static final Object invoke$19(AObjectS309S0100000_18 aObjectS309S0100000_18, Object obj) {
        long jCurrentTimeMillis;
        int size;
        VideoPublishActivity videoPublishActivity = (VideoPublishActivity) aObjectS309S0100000_18.l0;
        EventMapBuilder eventMapBuilder = (EventMapBuilder) obj;
        int i = VideoPublishActivity.f12579t;
        long longExtra = videoPublishActivity.Z3().getLongExtra("draft_to_edit_start_time", -1L);
        if (longExtra == -1) {
            jCurrentTimeMillis = -1;
        } else {
            jCurrentTimeMillis = System.currentTimeMillis() - longExtra;
        }
        long longExtra2 = videoPublishActivity.Z3().getLongExtra("draft_modify_time", -1L);
        long longExtra3 = videoPublishActivity.Z3().getLongExtra("draft_file_size", -1L);
        EditPreviewInfo previewInfo = videoPublishActivity.f.getPreviewInfo();
        if (previewInfo != null) {
            size = previewInfo.getVideoList().size();
        } else {
            size = 1;
        }
        eventMapBuilder.appendParam("duration", jCurrentTimeMillis);
        eventMapBuilder.appendParam("video_size", longExtra3);
        eventMapBuilder.appendParam("video_count", size);
        eventMapBuilder.appendParam("music_id", videoPublishActivity.f.musicId);
        eventMapBuilder.appendParam("modify_time", longExtra2);
        return null;
    }

    public static final Object invoke$26(AObjectS309S0100000_18 aObjectS309S0100000_18, Object obj) {
        C0TH7 c0th7 = (C0TH7) aObjectS309S0100000_18.l0;
        PoiPublishModel poiPublishModel = (PoiPublishModel) obj;
        VideoPublishEditModel videoPublishEditModel = c0th7.F;
        if (videoPublishEditModel != null && videoPublishEditModel.livePublishModel != null && !videoPublishEditModel.fromDraft() && c0th7.F.livePublishModel.getPublishChannel() == 2) {
            c0th7.F.setPOIModel(null);
        } else {
            c0th7.F.setPOIModel(poiPublishModel.getPoiModel());
        }
        c0th7.F.latitude = poiPublishModel.getLatitude();
        c0th7.F.longitude = poiPublishModel.getLongitude();
        if (poiPublishModel.getPoiModel() == null || c0th7.F.poiIndirect == null || !TextUtils.equals(poiPublishModel.getPoiModel().getSelectPoiId(), c0th7.F.poiIndirect.getPoiId())) {
            c0th7.F.poiIndirect = null;
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$38(AObjectS309S0100000_18 aObjectS309S0100000_18, Object obj) throws JSONException {
        C751140TRt c751140TRt = (C751140TRt) aObjectS309S0100000_18.l0;
        JSONObject jSONObject = (JSONObject) obj;
        c751140TRt.getClass();
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(c751140TRt.LIZ);
            sb.append("*");
            sb.append(c751140TRt.LIZIZ);
            jSONObject.put("resolution", StringBuilderCache.release(sb));
            jSONObject.put("bitrate", new BigDecimal(c751140TRt.LIZJ).longValue());
            jSONObject.put("frame_rate", new BigDecimal(c751140TRt.LIZLLL).longValue());
            jSONObject.put("is_hardcode", c751140TRt.LJ);
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.per39", "lam32", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static final Object invoke$20(AObjectS309S0100000_18 aObjectS309S0100000_18, Object obj) {
        String contentType;
        C0TH7 c0th7 = (C0TH7) aObjectS309S0100000_18.l0;
        EventMapBuilder eventMapBuilder = (EventMapBuilder) obj;
        eventMapBuilder.appendParam("creation_id", c0th7.F.getEditContextModel().getCreationId());
        eventMapBuilder.appendParam("shoot_way", c0th7.F.getEditReportModel().getShootWay());
        if (c0th7.F.isImageEditMode()) {
            contentType = "multi_photo";
        } else {
            contentType = c0th7.getContentType();
        }
        eventMapBuilder.appendParam("content_type", contentType);
        eventMapBuilder.appendParam("video_type", 0);
        eventMapBuilder.appendParam(Scene.SCENE_SERVICE, "video_publish_page");
        eventMapBuilder.appendParam("memory_total_size_mb", (int) ((C0SAL.LIZ(c0th7.getActivity()) / 1024) / 1024));
        eventMapBuilder.appendParam("retry_publish", 0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c0th7.F.getVideoCoverStartTimeInSeconds());
        sb.append("");
        eventMapBuilder.appendParam("cover_time", StringBuilderCache.release(sb));
        eventMapBuilder.appendParam("pre_publish_type", c0th7.x1);
        eventMapBuilder.appendParam("publish_action_trace_id", c0th7.v1);
        eventMapBuilder.appendParam("is_hd_video", SynthesisSettingsResolverKt.LJFF(new C0TEQ(c0th7.F).LIZIZ(0)));
        eventMapBuilder.appendParam("video_upload_type", c0th7.g1 ? 1 : 0);
        return null;
    }

    public static final Object invoke$25(AObjectS309S0100000_18 aObjectS309S0100000_18, Object obj) throws JSONException {
        JSONObject jSONObject;
        C0TH7 c0th7 = (C0TH7) aObjectS309S0100000_18.l0;
        RecommendCoverBean recommendCoverBean = (RecommendCoverBean) obj;
        if (RecommendCoverExperiment2.INSTANCE.isOpen() && recommendCoverBean != null && c0th7.F != null && !CollectionUtil.isListEmpty(recommendCoverBean.getCoverList())) {
            ArrayList arrayList = new ArrayList();
            Iterator<RecommendCoverElementBean> it = recommendCoverBean.getCoverList().iterator();
            while (it.hasNext()) {
                arrayList.add(String.valueOf(it.next().getTimeStampMs()));
            }
            String strC = O.C("[", TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, arrayList), "]");
            if (c0th7.F.getNleCoverEditDraftModel().getNewCoverMobParams() == null) {
                c0th7.F.getNleCoverEditDraftModel().setNewCoverMobParams(new NewCoverMobParams());
            }
            c0th7.F.getNleCoverEditDraftModel().getNewCoverMobParams().setRecommendCoverTimestamp(strC);
            String coverToolsInfo = c0th7.F.getPublishModel().getCoverToolsInfo();
            try {
                if (TextUtils.isEmpty(coverToolsInfo)) {
                    jSONObject = new JSONObject();
                } else {
                    jSONObject = new JSONObject(coverToolsInfo);
                }
            } catch (JSONException e) {
                e = e;
                jSONObject = null;
            }
            try {
                jSONObject.put("recommend_timestamp", strC);
            } catch (JSONException e2) {
                e = e2;
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.vid12", "urec2cov", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                if (jSONObject != null) {
                    c0th7.F.getPublishModel().setCoverToolsInfo(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                }
                return null;
            }
            c0th7.F.getPublishModel().setCoverToolsInfo(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        }
        return null;
    }
}
