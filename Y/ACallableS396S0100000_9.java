package Y;

import O.O;
import X.C09E0;
import X.C0G0L;
import X.C0G0S;
import X.C0G0T;
import X.C0G0V;
import X.C1339120kqJ;
import X.C1FEY;
import X.C1G59;
import X.C2187481AcZ;
import X.C2268221DjV;
import X.C410680Fwl;
import X.C411030FxK;
import X.C411440Fxz;
import X.C414000G5b;
import X.C429380Glp;
import X.C432040Gq7;
import X.C432100GqD;
import X.C433190Gry;
import X.C433420GsL;
import X.C530450KkS;
import X.C540660L2f;
import X.C542850LAq;
import X.C683010Qjw;
import android.app.Activity;
import android.graphics.Bitmap;
import androidx.core.view.MotionEventCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.ugc.aweme.learning.cache.LearningNewFeedCacheData;
import com.bytedance.ies.ugc.aweme.learning.manager.LearningFeedFirstDataManager;
import com.bytedance.ies.ugc.aweme.learning.model.FeedLearningResponse;
import com.bytedance.ies.ugc.aweme.learning.model.LearnAssembleResponse;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.basicmodule.selectcity.api.CityListApiManager;
import com.ss.android.ugc.aweme.detail.api.DetailApi;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.api.FeedStatsApi;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.live.LiveStatusInfo;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.history.HistoryModel;
import com.ss.android.ugc.aweme.interaction.mention.feed.bean.MentionListResponse;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.notmaintenance.staggered.feed.api.DislikeApi;
import com.ss.android.ugc.aweme.notmaintenance.staggered.feed.envelop.RedEnvelopFeedApi;
import com.ss.android.ugc.aweme.notmaintenance.staggered.feed.envelop.RedEnvelopeResponse;
import com.ss.android.ugc.aweme.profile.tab.adapter.draftbox.DraftBoxViewHolder;
import com.ss.android.ugc.aweme.profile.tab.adapter.draftbox.PrivateAndDraftViewHolder;
import com.ss.android.ugc.aweme.profile.tab.adapter.draftbox.SingleDraftBoxViewHolder;
import com.ss.android.ugc.aweme.property.WeakNetworkRecordEffectLoadConfig;
import com.ss.android.ugc.aweme.report.api.ReportApi;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.IAVDraftService;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.social.camera.text.SocialTextBgFileUtil;
import com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld;
import com.ss.android.ugc.aweme.utils.FileMetaInfoQueryManager;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.image.AVFresco;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class ACallableS396S0100000_9 implements Callable {
    public final int $t;
    public Object l0;

    public static final /* synthetic */ Object call$11(ACallableS396S0100000_9 aCallableS396S0100000_9) {
        return ((Function0) aCallableS396S0100000_9.l0).invoke();
    }

    public static final /* synthetic */ Object call$13(ACallableS396S0100000_9 aCallableS396S0100000_9) {
        return ((Function0) aCallableS396S0100000_9.l0).invoke();
    }

    public static final /* synthetic */ Object call$14(ACallableS396S0100000_9 aCallableS396S0100000_9) {
        return ((Function0) aCallableS396S0100000_9.l0).invoke();
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            case 4:
                return call$4(this);
            case 5:
                return call$5(this);
            case 6:
                return call$6(this);
            case 7:
                return call$7(this);
            case 8:
                return call$8(this);
            case 9:
                return call$9(this);
            case 10:
                return call$10(this);
            case 11:
                return call$11(this);
            case 12:
                return call$12(this);
            case 13:
                return call$13(this);
            case 14:
                return call$14(this);
            case 15:
                return call$15(this);
            case 16:
                return call$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return call$17(this);
            case 18:
                return call$18(this);
            case 19:
                return call$19(this);
            case 20:
                return call$20(this);
            case 21:
                return call$21(this);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return call$22(this);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return call$23(this);
            case 24:
                return call$24(this);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return call$25(this);
            case 26:
                return call$26(this);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return call$27(this);
            case 28:
                return call$28(this);
            case 29:
                return call$29(this);
            case 30:
                return call$30(this);
            case 31:
                return call$31(this);
            case 32:
                return call$32(this);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return call$33(this);
            default:
                return null;
        }
    }

    public static final Object call$12(ACallableS396S0100000_9 aCallableS396S0100000_9) {
        return (MentionListResponse) aCallableS396S0100000_9.l0;
    }

    public static final Object call$20(ACallableS396S0100000_9 aCallableS396S0100000_9) {
        return new C432040Gq7((AVMusic) aCallableS396S0100000_9.l0);
    }

    public static final Object call$21(ACallableS396S0100000_9 aCallableS396S0100000_9) {
        return new C432100GqD((AVMusic) aCallableS396S0100000_9.l0);
    }

    public static final Object call$25(ACallableS396S0100000_9 aCallableS396S0100000_9) {
        C0G0L c0g0l = (C0G0L) aCallableS396S0100000_9.l0;
        return CityListApiManager.LIZ(c0g0l.c, c0g0l.a, c0g0l.b);
    }

    public static final Object call$33(ACallableS396S0100000_9 aCallableS396S0100000_9) {
        return Boolean.valueOf(SocialTextBgFileUtil.LIZIZ((Activity) aCallableS396S0100000_9.l0));
    }

    public static final Object call$0(ACallableS396S0100000_9 aCallableS396S0100000_9) {
        C2268221DjV.LIZ().LJJIIZ();
        return DraftServiceOld.LIZ.queryDraft(((PublishModel) aCallableS396S0100000_9.l0).getCreationId());
    }

    public static final Object call$10(ACallableS396S0100000_9 aCallableS396S0100000_9) {
        HistoryModel historyModel = (HistoryModel) aCallableS396S0100000_9.l0;
        historyModel.LJIILIIL(historyModel.LJIIJJI(historyModel.c + 1));
        return Unit.INSTANCE;
    }

    public static final Object call$30(ACallableS396S0100000_9 aCallableS396S0100000_9) throws ExecutionException, InterruptedException {
        ReportApi reportApi = C411030FxK.a;
        Object[] objArr = (Object[]) aCallableS396S0100000_9.l0;
        reportApi.voteForCommunityDiscipline((String) objArr[0], ((Integer) objArr[1]).intValue()).get();
        return null;
    }

    public static final Object call$31(ACallableS396S0100000_9 aCallableS396S0100000_9) {
        Object obj = ((Object[]) aCallableS396S0100000_9.l0)[0];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.model.Aweme");
        return DislikeApi.LIZ((Aweme) obj);
    }

    public static final Object call$32(ACallableS396S0100000_9 aCallableS396S0100000_9) {
        for (Aweme aweme : (List) aCallableS396S0100000_9.l0) {
            aweme.setOptOcrLocation(true);
            aweme.preloadGson();
        }
        return null;
    }

    public static final Object call$9(ACallableS396S0100000_9 aCallableS396S0100000_9) {
        return GsonProtectorUtils.fromJson(C09E0.LIZ(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString((JSONObject) aCallableS396S0100000_9.l0), LiveStatusInfo.class);
    }

    public static final Object call$1(ACallableS396S0100000_9 aCallableS396S0100000_9) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(((FeedParam) aCallableS396S0100000_9.l0).getIds());
        sb.append(']');
        return DetailApi.LIZIZ.queryVideoDiaryAweme(StringBuilderCache.release(sb), "", "", "", 0, 0).execute().body();
    }

    public static final Object call$15(ACallableS396S0100000_9 aCallableS396S0100000_9) {
        IAVDraftService iAVDraftServiceDraftService;
        ((DraftBoxViewHolder) aCallableS396S0100000_9.l0).getClass();
        IExternalService orNull = IExternalService.Companion.getOrNull();
        int iQueryVisibleDraftCount$default = 0;
        if (orNull != null && (iAVDraftServiceDraftService = orNull.draftService()) != null) {
            iQueryVisibleDraftCount$default = IAVDraftService.DefaultImpls.queryVisibleDraftCount$default(iAVDraftServiceDraftService, false, 1, null);
        }
        return Integer.valueOf(iQueryVisibleDraftCount$default);
    }

    public static final Object call$16(ACallableS396S0100000_9 aCallableS396S0100000_9) {
        IAVDraftService iAVDraftServiceDraftService;
        ((PrivateAndDraftViewHolder) aCallableS396S0100000_9.l0).getClass();
        IExternalService orNull = IExternalService.Companion.getOrNull();
        int iQueryVisibleDraftCount$default = 0;
        if (orNull != null && (iAVDraftServiceDraftService = orNull.draftService()) != null) {
            iQueryVisibleDraftCount$default = IAVDraftService.DefaultImpls.queryVisibleDraftCount$default(iAVDraftServiceDraftService, false, 1, null);
        }
        return Integer.valueOf(iQueryVisibleDraftCount$default);
    }

    public static final Object call$17(ACallableS396S0100000_9 aCallableS396S0100000_9) {
        IAVDraftService iAVDraftServiceDraftService;
        ((SingleDraftBoxViewHolder) aCallableS396S0100000_9.l0).getClass();
        IExternalService orNull = IExternalService.Companion.getOrNull();
        int iQueryVisibleDraftCount$default = 0;
        if (orNull != null && (iAVDraftServiceDraftService = orNull.draftService()) != null) {
            iQueryVisibleDraftCount$default = IAVDraftService.DefaultImpls.queryVisibleDraftCount$default(iAVDraftServiceDraftService, false, 1, null);
        }
        return Integer.valueOf(iQueryVisibleDraftCount$default);
    }

    public static final Object call$19(ACallableS396S0100000_9 aCallableS396S0100000_9) {
        int iQueryVisibleDraftCount;
        IAVDraftService iAVDraftServiceDraftService;
        C433420GsL c433420GsL = ((C2187481AcZ) aCallableS396S0100000_9.l0).q;
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null && (iAVDraftServiceDraftService = orNull.draftService()) != null) {
            iQueryVisibleDraftCount = iAVDraftServiceDraftService.queryVisibleDraftCount(true);
        } else {
            iQueryVisibleDraftCount = 0;
        }
        c433420GsL.LIZ = iQueryVisibleDraftCount;
        return ((C2187481AcZ) aCallableS396S0100000_9.l0).q;
    }

    public static final Object call$2(ACallableS396S0100000_9 aCallableS396S0100000_9) {
        C411440Fxz c411440Fxz = (C411440Fxz) aCallableS396S0100000_9.l0;
        return DetailApi.LIZLLL(0, c411440Fxz.h.subList(c411440Fxz.e, c411440Fxz.f).toString(), "", "", "", "", "");
    }

    public static final Object call$22(ACallableS396S0100000_9 aCallableS396S0100000_9) {
        Iterator it = ((List) aCallableS396S0100000_9.l0).iterator();
        while (it.hasNext()) {
            String str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) ((Effect) it.next()).getIconUrl().getUrlList());
            if (str != null) {
                AVFresco aVFresco = AVFresco.INSTANCE;
                boolean zIsCoverUseCustomCache = WeakNetworkRecordEffectLoadConfig.LIZ().isCoverUseCustomCache();
                aVFresco.getClass();
                AVFresco.LIZJ(str, zIsCoverUseCustomCache);
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object call$23(ACallableS396S0100000_9 aCallableS396S0100000_9) {
        try {
            FileHelper.LJIJ(new File(((Effect) aCallableS396S0100000_9.l0).getUnzipPath()));
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.mv.OldMvTemplateDownloadHelper$startDownload$1$onSuccess$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
            C1G59.LIZJ(C433190Gry.LIZIZ, O.C("MVRes: Invalid Res Delete Failed :", ((Effect) aCallableS396S0100000_9.l0).getUnzipPath()));
            return null;
        }
    }

    public static final Object call$24(ACallableS396S0100000_9 aCallableS396S0100000_9) {
        try {
            ((RecyclerView.Adapter) aCallableS396S0100000_9.l0).notifyDataSetChanged();
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.wid2.WrapLinearLayoutManager$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
            C1G59.LJIIIIZZ(C530450KkS.LIZIZ, ((RecyclerView.Adapter) aCallableS396S0100000_9.l0).getClass().getName(), e);
            return null;
        }
    }

    public static final Object call$26(ACallableS396S0100000_9 aCallableS396S0100000_9) {
        try {
            FileHelper.LJIJ(new File(((Effect) aCallableS396S0100000_9.l0).getUnzipPath()));
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.mv.cho2.do.mv.EffectDownProcessor$removeCachedDir$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
            C1G59.LJI(C433190Gry.LIZIZ, O.C("MVRes: Invalid Res Delete Failed :", ((Effect) aCallableS396S0100000_9.l0).getUnzipPath()));
            return null;
        }
    }

    public static final Object call$29(ACallableS396S0100000_9 aCallableS396S0100000_9) {
        RedEnvelopFeedApi.RetrofitApi retrofitApi = RedEnvelopFeedApi.LIZ;
        C410680Fwl params = (C410680Fwl) aCallableS396S0100000_9.l0;
        Intrinsics.checkNotNullParameter(params, "params");
        RedEnvelopFeedApi.RetrofitApi retrofitApi2 = RedEnvelopFeedApi.LIZ;
        HashMap map = new HashMap();
        map.put("offset", String.valueOf(params.LIZ));
        map.put("count", String.valueOf(params.LIZIZ));
        ListenableFuture<RedEnvelopeResponse> listenableFutureFetchCollectionList = retrofitApi2.fetchCollectionList(map);
        if (listenableFutureFetchCollectionList != null) {
            return listenableFutureFetchCollectionList.get();
        }
        return null;
    }

    public static final Object call$3(ACallableS396S0100000_9 aCallableS396S0100000_9) {
        C411440Fxz c411440Fxz = (C411440Fxz) aCallableS396S0100000_9.l0;
        return DetailApi.LIZLLL(0, c411440Fxz.h.subList(c411440Fxz.e, c411440Fxz.f).toString(), "", "", "", "", "");
    }

    public static final Object call$4(ACallableS396S0100000_9 aCallableS396S0100000_9) {
        C411440Fxz c411440Fxz = (C411440Fxz) aCallableS396S0100000_9.l0;
        return DetailApi.LIZLLL(0, c411440Fxz.h.subList(c411440Fxz.e, c411440Fxz.f).toString(), "", "", "", "", "");
    }

    public static final Object call$5(ACallableS396S0100000_9 aCallableS396S0100000_9) {
        String unzipPath;
        String unzipPath2;
        try {
            Effect effect = (Effect) aCallableS396S0100000_9.l0;
            if (effect != null) {
                unzipPath2 = effect.getUnzipPath();
            } else {
                unzipPath2 = null;
            }
            FileUtils.LJIIZILJ(new File(unzipPath2));
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ext.ui.RecordServiceImpl$startRecordMV$1$onSuccess$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
            C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
            Effect effect2 = (Effect) aCallableS396S0100000_9.l0;
            if (effect2 != null) {
                unzipPath = effect2.getUnzipPath();
            } else {
                unzipPath = null;
            }
            C1G59.LJI(c1339120kqJ, O.C("MVRes: reuse Invalid Res Delete Failed :", unzipPath));
            return null;
        }
    }

    public static final Object call$8(ACallableS396S0100000_9 aCallableS396S0100000_9) {
        int iIntValue;
        if (IExternalService.Companion.getOrDefault().publishVideoToolsService().isPublishVideoExperOpenAll()) {
            FeedStatsApi feedStatsApi = C0G0V.a;
            Object[] objArr = (Object[]) aCallableS396S0100000_9.l0;
            String str = (String) objArr[0];
            int iIntValue2 = ((Integer) objArr[1]).intValue();
            Object[] objArr2 = (Object[]) aCallableS396S0100000_9.l0;
            return feedStatsApi.feedStats(str, iIntValue2, (Integer) objArr2[2], (Integer) objArr2[3], (String) objArr2[4]).get();
        }
        FeedStatsApi feedStatsApi2 = C0G0V.a;
        Object[] objArr3 = (Object[]) aCallableS396S0100000_9.l0;
        String str2 = (String) objArr3[0];
        int iIntValue3 = ((Integer) objArr3[1]).intValue();
        Object[] objArr4 = (Object[]) aCallableS396S0100000_9.l0;
        Integer num = (Integer) objArr4[2];
        Integer num2 = (Integer) objArr4[3];
        String str3 = (String) objArr4[4];
        if (objArr4.length == 6) {
            iIntValue = ((Integer) objArr4[5]).intValue();
        } else {
            iIntValue = -1;
        }
        return feedStatsApi2.feedStats(str2, iIntValue3, num, num2, str3, iIntValue).get();
    }

    public static final Object call$18(ACallableS396S0100000_9 aCallableS396S0100000_9) throws Throwable {
        C429380Glp.LIZ.getClass();
        String sMixImageResizedDir = C1FEY.LJIJI;
        Intrinsics.checkNotNullExpressionValue(sMixImageResizedDir, "sMixImageResizedDir");
        if (!new File(sMixImageResizedDir).exists()) {
            new File(sMixImageResizedDir).mkdirs();
        }
        for (MediaModel mediaModel : (List) aCallableS396S0100000_9.l0) {
            if (C429380Glp.LIZIZ(C429380Glp.LIZ, mediaModel.getFileLocalUriPath())) {
                String fileLocalUriPath = mediaModel.getFileLocalUriPath();
                FileMetaInfoQueryManager.LJ(6, mediaModel.getFileLocalUriPath());
                Bitmap bitmapLJIIL = C542850LAq.LJIIL(fileLocalUriPath, OpenOptimizeTakePhotoMaxW.OPTION_W, OpenOptimizeTakePhotoMaxH.OPTION_H, 4, Bitmap.Config.RGB_565, false);
                if (bitmapLJIIL != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    String sMixImageResizedDir2 = C1FEY.LJIJI;
                    Intrinsics.checkNotNullExpressionValue(sMixImageResizedDir2, "sMixImageResizedDir");
                    sb.append(sMixImageResizedDir2);
                    sb.append(C542850LAq.LJII(".png"));
                    String strRelease = StringBuilderCache.release(sb);
                    C542850LAq.LJIIJ(50, Bitmap.CompressFormat.PNG, bitmapLJIIL, new File(strRelease));
                    C540660L2f.LJI(bitmapLJIIL);
                    mediaModel.setFileLocalUriPath(strRelease);
                }
            }
        }
        return 0;
    }

    public static final Object call$27(ACallableS396S0100000_9 aCallableS396S0100000_9) {
        String json;
        FeedLearningResponse feedLearningResponseLIZIZ;
        FeedLearningResponse feedLearningResponseLIZIZ2;
        List<C414000G5b> listLJJLJ;
        LearnAssembleResponse learnAssembleResponse = (LearnAssembleResponse) GsonProtectorUtils.fromJson(new Gson(), GsonProtectorUtils.toJson(new Gson(), (LearnAssembleResponse) aCallableS396S0100000_9.l0), LearnAssembleResponse.class);
        ArrayList arrayList = new ArrayList();
        if (learnAssembleResponse != null) {
            LearnAssembleResponse.AssembleData assembleDataLJJLIIIJLJLI = learnAssembleResponse.LJJLIIIJLJLI();
            if (assembleDataLJJLIIIJLJLI != null && (feedLearningResponseLIZIZ2 = assembleDataLJJLIIIJLJLI.LIZIZ()) != null && (listLJJLJ = feedLearningResponseLIZIZ2.LJJLJ()) != null) {
                for (C414000G5b c414000G5b : listLJJLJ) {
                    Aweme awemeLIZIZ = c414000G5b.LIZIZ();
                    if (awemeLIZIZ == null || awemeLIZIZ.learningCardType != 2) {
                        arrayList.add(c414000G5b);
                    }
                }
            }
            LearnAssembleResponse.AssembleData assembleDataLJJLIIIJLJLI2 = learnAssembleResponse.LJJLIIIJLJLI();
            if (assembleDataLJJLIIIJLJLI2 != null && (feedLearningResponseLIZIZ = assembleDataLJJLIIIJLJLI2.LIZIZ()) != null) {
                feedLearningResponseLIZIZ.LJJLJLI(arrayList);
            }
        }
        LearningFeedFirstDataManager learningFeedFirstDataManager = LearningFeedFirstDataManager.LIZ;
        Lazy lazy = LearningFeedFirstDataManager.LJIIJJI;
        LearningNewFeedCacheData learningNewFeedCacheDataLJ = LearningFeedFirstDataManager.LJ(((Keva) lazy.getValue()).getStringJustDisk("learning_feed_cache_data", null));
        if (learningNewFeedCacheDataLJ == null) {
            learningNewFeedCacheDataLJ = new LearningNewFeedCacheData(GeckoXAdapter.INVALID_BUCKET_ID, null, null, 0L);
        }
        if (!AccountProxyService.userService().isLogin()) {
            learningNewFeedCacheDataLJ.updateDidData(learnAssembleResponse);
        } else {
            learningNewFeedCacheDataLJ.updateUidData(AccountProxyService.userService().getCurUser().getUid(), learnAssembleResponse);
        }
        Keva keva = (Keva) lazy.getValue();
        try {
            json = GsonProvider.CC.get().getGson().toJson(learningNewFeedCacheDataLJ);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.lea.man.LearningFeedFirstDataManager", "obj2j", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (json == null) {
            json = "";
        }
        keva.storeStringJustDisk("learning_feed_cache_data", json);
        return Unit.INSTANCE;
    }

    public static final Object call$28(ACallableS396S0100000_9 aCallableS396S0100000_9) throws Throwable {
        boolean z;
        ArrayList arrayList = new ArrayList();
        for (MediaModel mediaModel : (List) aCallableS396S0100000_9.l0) {
            if (mediaModel.isVideoType() && mediaModel.getDuration() < 1000) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                StringBuilder sb = StringBuilderCache.get();
                String strLJFF = C2268221DjV.LIZ().LJLJL().LIZJ().LJFF();
                C683010Qjw.LIZ(strLJFF);
                sb.append(strLJFF);
                sb.append(File.separator);
                String strRelease = StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append(C542850LAq.LJII(".png"));
                String strRelease2 = StringBuilderCache.release(sb2);
                String fileLocalUriPath = mediaModel.getFileLocalUriPath();
                Intrinsics.checkNotNullExpressionValue(fileLocalUriPath, "getFileLocalUriPath(...)");
                Bitmap bitmapLIZJ = C683010Qjw.LIZJ(fileLocalUriPath, false);
                if (bitmapLIZJ == null) {
                    break;
                }
                File file = new File(strRelease2);
                if (!C542850LAq.LJIIJ(100, Bitmap.CompressFormat.PNG, bitmapLIZJ, file)) {
                    break;
                }
                arrayList.add(C683010Qjw.LIZIZ(mediaModel, strRelease2, file, bitmapLIZJ));
            } else if (FileAdapterUtils.LJIJ(mediaModel.getFileLocalUriPath(), true)) {
                String sMixImageResizedDir = C1FEY.LJIJI;
                Intrinsics.checkNotNullExpressionValue(sMixImageResizedDir, "sMixImageResizedDir");
                C683010Qjw.LIZ(sMixImageResizedDir);
                String fileLocalUriPath2 = mediaModel.getFileLocalUriPath();
                FileMetaInfoQueryManager.LJ(5, mediaModel.getFileLocalUriPath());
                Bitmap bitmapLJIIL = C542850LAq.LJIIL(fileLocalUriPath2, OpenOptimizeTakePhotoMaxW.OPTION_W, OpenOptimizeTakePhotoMaxH.OPTION_H, 4, Bitmap.Config.RGB_565, false);
                if (bitmapLJIIL != null) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(sMixImageResizedDir);
                    sb3.append(C542850LAq.LJII(".png"));
                    String strRelease3 = StringBuilderCache.release(sb3);
                    C542850LAq.LJIIJ(50, Bitmap.CompressFormat.PNG, bitmapLJIIL, new File(strRelease3));
                    C540660L2f.LJI(bitmapLJIIL);
                    mediaModel.setFileLocalUriPath(strRelease3);
                    arrayList.add(mediaModel);
                }
            } else {
                arrayList.add(mediaModel);
            }
        }
        return arrayList;
    }

    public static final Object call$6(ACallableS396S0100000_9 aCallableS396S0100000_9) {
        int iIntValue = 0;
        if (IExternalService.Companion.getOrDefault().publishVideoToolsService().isPublishVideoExperOpenAll()) {
            FeedStatsApi feedStatsApi = C0G0S.a;
            Object[] objArr = (Object[]) aCallableS396S0100000_9.l0;
            String str = (String) objArr[0];
            int iIntValue2 = ((Integer) objArr[1]).intValue();
            Object[] objArr2 = (Object[]) aCallableS396S0100000_9.l0;
            return feedStatsApi.feedStats(str, iIntValue2, (String) objArr2[2], (String) objArr2[3], ((Integer) objArr2[4]).intValue()).get();
        }
        FeedStatsApi feedStatsApi2 = C0G0S.a;
        Object[] objArr3 = (Object[]) aCallableS396S0100000_9.l0;
        String str2 = (String) objArr3[0];
        int iIntValue3 = ((Integer) objArr3[1]).intValue();
        Object[] objArr4 = (Object[]) aCallableS396S0100000_9.l0;
        String str3 = (String) objArr4[2];
        String str4 = (String) objArr4[3];
        int iIntValue4 = ((Integer) objArr4[4]).intValue();
        Object[] objArr5 = (Object[]) aCallableS396S0100000_9.l0;
        if (objArr5.length == 6) {
            iIntValue = ((Integer) objArr5[5]).intValue();
        }
        return feedStatsApi2.feedStats(str2, iIntValue3, str3, str4, iIntValue4, iIntValue).get();
    }

    public static final Object call$7(ACallableS396S0100000_9 aCallableS396S0100000_9) {
        int iIntValue = 0;
        if (IExternalService.Companion.getOrDefault().publishVideoToolsService().isPublishVideoExperOpenAll()) {
            FeedStatsApi feedStatsApi = C0G0T.a;
            Object[] objArr = (Object[]) aCallableS396S0100000_9.l0;
            String str = (String) objArr[0];
            int iIntValue2 = ((Integer) objArr[1]).intValue();
            Object[] objArr2 = (Object[]) aCallableS396S0100000_9.l0;
            return feedStatsApi.feedStats(str, iIntValue2, (Integer) objArr2[2], (Integer) objArr2[3], (String) objArr2[4], ((Boolean) objArr2[5]).booleanValue()).get();
        }
        FeedStatsApi feedStatsApi2 = C0G0T.a;
        Object[] objArr3 = (Object[]) aCallableS396S0100000_9.l0;
        String str2 = (String) objArr3[0];
        int iIntValue3 = ((Integer) objArr3[1]).intValue();
        Object[] objArr4 = (Object[]) aCallableS396S0100000_9.l0;
        Integer num = (Integer) objArr4[2];
        Integer num2 = (Integer) objArr4[3];
        String str3 = (String) objArr4[4];
        boolean zBooleanValue = ((Boolean) objArr4[5]).booleanValue();
        Object[] objArr5 = (Object[]) aCallableS396S0100000_9.l0;
        if (objArr5.length == 7) {
            iIntValue = ((Integer) objArr5[6]).intValue();
        }
        return feedStatsApi2.feedStats(str2, iIntValue3, num, num2, str3, zBooleanValue, iIntValue).get();
    }

    public ACallableS396S0100000_9(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public ACallableS396S0100000_9(Function0 function, int i) {
        this.$t = i;
        Intrinsics.checkNotNullParameter(function, "function");
        this.l0 = function;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ACallableS396S0100000_9(List list, List<? extends MediaModel> list2) {
        this.$t = list2;
        switch (list2) {
            case 18:
            case MotionEventCompat.AXIS_GAS /* 22 */:
            case 28:
                this.l0 = list;
                break;
            default:
                this.l0 = list;
                break;
        }
    }
}
