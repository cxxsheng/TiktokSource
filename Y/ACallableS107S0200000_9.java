package Y;

import X.C0G0P;
import X.C0G0R;
import X.C0G17;
import X.C0G2G;
import X.C0G2P;
import X.C0GDR;
import X.C0TKB;
import X.C1771850w6G;
import X.C1DWT;
import X.C2268221DjV;
import X.C2397761Imx;
import X.C2414751JYg;
import X.C411340Fxp;
import X.C411480Fy3;
import X.C414790G8c;
import Y.ACallableS47S0300000_9;
import android.net.Uri;
import android.text.TextUtils;
import bytekn.foundation.logger.Log;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ckresource_combined_impl.CKResource;
import com.bytedance.ies.ckresource_combined_impl.model.CKTemplateCategoryRequest;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.abtest.EditAutoLoadMusicUseLocalCloudConfig;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.closefriends.recorder.beauty.MomentBeautyRepoImpl;
import com.ss.android.ugc.aweme.detail.ab.JxAppSelectUgDebarSettings;
import com.ss.android.ugc.aweme.detail.api.DetailApi;
import com.ss.android.ugc.aweme.detail.olympics.OlympicStruct;
import com.ss.android.ugc.aweme.feed.experiment.JXAppBannerExp;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.history.HistoryModel;
import com.ss.android.ugc.aweme.lab.inner.service.IHistoryService;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLLocalForceInsertExp;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.download.DownloadStickerAndHintIconCombiner;
import com.ss.android.ugc.aweme.tools.infini.effect.panel.CategoryInfoType;
import com.ss.android.ugc.aweme.tools.infini.music.InfiniMusicPreloadComponent;
import com.ss.android.ugc.aweme.tools.infini.music.InfiniMusicPreloadComponent$getRecommendMusicWithFeature$cloudFeatureResult$1$1;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.xiaomi.mipush.sdk.MiPushMessage;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class ACallableS107S0200000_9 implements Callable {
    public final int $t;
    public Object l0;
    public Object l1;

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
            default:
                return null;
        }
    }

    public static final Object call$6(ACallableS107S0200000_9 aCallableS107S0200000_9) {
        return BuildersKt__BuildersKt.runBlocking$default(null, new InfiniMusicPreloadComponent$getRecommendMusicWithFeature$cloudFeatureResult$1$1((EditAutoLoadMusicUseLocalCloudConfig.Config) aCallableS107S0200000_9.l0, (InfiniMusicPreloadComponent) aCallableS107S0200000_9.l1, null), 1, null);
    }

    public static final Object call$3(ACallableS107S0200000_9 aCallableS107S0200000_9) {
        boolean z;
        DownloadStickerAndHintIconCombiner downloadStickerAndHintIconCombiner = (DownloadStickerAndHintIconCombiner) aCallableS107S0200000_9.l0;
        Effect effect = (Effect) aCallableS107S0200000_9.l1;
        downloadStickerAndHintIconCombiner.getClass();
        String strLIZLLL = DownloadStickerAndHintIconCombiner.LIZLLL(effect);
        if (!TextUtils.isEmpty(strLIZLLL) && !AVFrescoHelper.isDownloaded(Uri.parse(strLIZLLL))) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static final Object call$4(ACallableS107S0200000_9 aCallableS107S0200000_9) {
        Log.INSTANCE.d("im_media", "infiniCompile start");
        CreativeMonitorExperiment.LIZIZ(4, null, "im_media infiniCompile start");
        C0TKB c0tkbLJIIJJI = C2268221DjV.LIZ().LJIIJJI();
        CreationData creationData = (CreationData) aCallableS107S0200000_9.l0;
        final Function1 function1 = (Function1) aCallableS107S0200000_9.l1;
        c0tkbLJIIJJI.LJI(creationData, new Function1<String, Unit>() { // from class: com.ss.android.ugc.aweme.story.shootvideo.IMShootUtils$infiniCompile$1$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                String str2 = str;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("im_media infiniCompile end path ");
                sb.append(str2);
                CreativeMonitorExperiment.LIZIZ(4, null, StringBuilderCache.release(sb));
                function1.invoke(str2);
                return Unit.INSTANCE;
            }
        });
        return Unit.INSTANCE;
    }

    public static final Object call$5(ACallableS107S0200000_9 aCallableS107S0200000_9) {
        ToolsLogUtil.i(C1DWT.LIZIZ, "<xmq-opt123> fetch category start");
        Pair<CKTemplateCategoryRequest, HashMap<String, Object>> pairInvoke = ((C414790G8c) aCallableS107S0200000_9.l0).LIZIZ.invoke(Integer.valueOf(CategoryInfoType.ChildrenCategories.getValue()), -1L);
        CKResource cKResource = CKResource.LJIIIIZZ;
        CKTemplateCategoryRequest first = pairInvoke.getFirst();
        HashMap<String, Object> second = pairInvoke.getSecond();
        C0G17 c0g17 = (C0G17) aCallableS107S0200000_9.l1;
        cKResource.getClass();
        CKResource.LIZ(first, second, c0g17);
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS107S0200000_9 aCallableS107S0200000_9) {
        String str;
        int iIntValue;
        Integer num;
        String str2;
        Integer num2;
        Object[] objArr = (Object[]) aCallableS107S0200000_9.l0;
        int iIntValue2 = 0;
        Object obj = objArr[0];
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        String str3 = "";
        if (str == null) {
            str = "";
        }
        Object obj2 = objArr[1];
        if ((obj2 instanceof Integer) && (num2 = (Integer) obj2) != null) {
            iIntValue = num2.intValue();
        } else {
            iIntValue = 0;
        }
        Object[] objArr2 = (Object[]) aCallableS107S0200000_9.l0;
        Object obj3 = objArr2[2];
        if ((obj3 instanceof String) && (str2 = (String) obj3) != null) {
            str3 = str2;
        }
        if (objArr2.length == 4) {
            Object obj4 = objArr2[3];
            if ((obj4 instanceof Integer) && (num = (Integer) obj4) != null) {
                iIntValue2 = num.intValue();
            }
        }
        if (IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).publishVideoToolsService().isPublishVideoExperOpenAll()) {
            return ((C0G0R) aCallableS107S0200000_9.l1).a.feedStatsWithDontShareUserList(str, iIntValue, str3).get();
        }
        return ((C0G0R) aCallableS107S0200000_9.l1).a.feedStatsWithDontShareUserList(str, iIntValue, str3, iIntValue2).get();
    }

    public static final Object call$10(ACallableS107S0200000_9 aCallableS107S0200000_9) {
        String strValueOf = String.valueOf(((Object[]) aCallableS107S0200000_9.l0)[0]);
        HashMap map = new HashMap();
        map.put("type", strValueOf);
        C411340Fxp c411340Fxp = (C411340Fxp) aCallableS107S0200000_9.l1;
        String strBody = c411340Fxp.b.doGet(c411340Fxp.a, map).execute().body();
        Api.LIZ(strBody, ((C411340Fxp) aCallableS107S0200000_9.l1).a);
        String strOptString = "";
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(strBody).optJSONObject(MiPushMessage.KEY_EXTRA);
            if (jSONObjectOptJSONObject != null) {
                strOptString = jSONObjectOptJSONObject.optString("logid", "");
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.pre.ShieldPresenter$1$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
        }
        C2397761Imx.LIZIZ.setSettingChecker().LIZ(new C411480Fy3("hide_search", strValueOf, strOptString));
        return strBody;
    }

    public static final Object call$2(ACallableS107S0200000_9 aCallableS107S0200000_9) {
        ((HistoryModel) aCallableS107S0200000_9.l0).a = ((IHistoryService) LocalTest.get().getInnerLabService(IHistoryService.class)).LIZ(((Object[]) aCallableS107S0200000_9.l1)[0].toString());
        HistoryModel historyModel = (HistoryModel) aCallableS107S0200000_9.l0;
        List<C2414751JYg> list = historyModel.a;
        if (list != null) {
            Intrinsics.checkNotNull(list);
            ((LinkedHashMap) historyModel.b).clear();
            for (C2414751JYg c2414751JYg : list) {
                Map<String, Long> map = historyModel.b;
                c2414751JYg.getClass();
                map.put(null, 0L);
            }
        }
        HistoryModel historyModel2 = (HistoryModel) aCallableS107S0200000_9.l0;
        historyModel2.c = 1;
        historyModel2.LJIILIIL(historyModel2.LJIIJJI(1));
        return Unit.INSTANCE;
    }

    public static final Object call$7(ACallableS107S0200000_9 aCallableS107S0200000_9) {
        String str;
        int iIntValue;
        Integer num;
        String str2;
        Integer num2;
        Object[] objArr = (Object[]) aCallableS107S0200000_9.l0;
        int iIntValue2 = 0;
        Object obj = objArr[0];
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        String str3 = "";
        if (str == null) {
            str = "";
        }
        Object obj2 = objArr[1];
        if ((obj2 instanceof Integer) && (num2 = (Integer) obj2) != null) {
            iIntValue = num2.intValue();
        } else {
            iIntValue = 0;
        }
        Object[] objArr2 = (Object[]) aCallableS107S0200000_9.l0;
        Object obj3 = objArr2[2];
        if ((obj3 instanceof String) && (str2 = (String) obj3) != null) {
            str3 = str2;
        }
        if (objArr2.length == 4) {
            Object obj4 = objArr2[3];
            if ((obj4 instanceof Integer) && (num = (Integer) obj4) != null) {
                iIntValue2 = num.intValue();
            }
        }
        try {
            if (IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).publishVideoToolsService().isPublishVideoExperOpenAll()) {
                return ((C0G0P) aCallableS107S0200000_9.l1).a.normalFeedStatsWithDontShareUserList(str, iIntValue, str3).get();
            }
            return ((C0G0P) aCallableS107S0200000_9.l1).a.normalFeedStatsWithDontShareUserList(str, iIntValue, str3, iIntValue2).get();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.per.dont_see.NormalDontSeeUserUploaderModel$sendRequest$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
            return e;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006b A[PHI: r5
      0x006b: PHI (r5v4 int) = (r5v2 int), (r5v6 int) binds: [B:32:0x0069, B:41:0x0090] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$9(Y.ACallableS107S0200000_9 r8) {
        /*
            java.lang.Object r0 = r8.l0
            java.lang.Object[] r0 = (java.lang.Object[]) r0
            r3 = 1
            r1 = r0[r3]
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.feed.param.FeedParam
            r7 = 0
            if (r0 == 0) goto L9a
            com.ss.android.ugc.aweme.feed.param.FeedParam r1 = (com.ss.android.ugc.aweme.feed.param.FeedParam) r1
            if (r1 == 0) goto L9a
            java.util.HashMap<java.lang.String, java.lang.String> r6 = r1.extra
            if (r6 == 0) goto L9a
            java.lang.String r0 = "url"
            java.lang.Object r1 = r6.get(r0)
            java.lang.String r1 = (java.lang.String) r1
            r5 = 0
            if (r1 == 0) goto L9a
            int r0 = r1.length()
            if (r0 == 0) goto L9a
            android.net.Uri r4 = android.net.Uri.parse(r1)
            if (r4 == 0) goto L98
            java.lang.String r0 = "count"
            java.lang.String r0 = com.bytedance.ies.bullet.service.schema.utils.SchemaUtilsKt.getQueryParameterSafely(r4, r0)
            if (r0 == 0) goto L98
            java.lang.Integer r0 = kotlin.text.StringsKt.toIntOrNull(r0)
            if (r0 == 0) goto L98
            int r2 = r0.intValue()
        L3d:
            java.lang.Object r0 = r8.l1
            X.0G2G r0 = (X.C0G2G) r0
            T r0 = r0.mData
            com.ss.android.ugc.aweme.detail.olympics.OlympicStruct r0 = (com.ss.android.ugc.aweme.detail.olympics.OlympicStruct) r0
            if (r0 == 0) goto L51
            java.lang.Integer r0 = r0.getOffset()
            if (r0 == 0) goto L51
            int r5 = r0.intValue()
        L51:
            java.lang.String r1 = "offset"
            if (r5 > 0) goto L69
            if (r6 == 0) goto L82
            java.lang.Object r0 = r6.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L82
            java.lang.Integer r0 = kotlin.text.StringsKt.toIntOrNull(r0)
            if (r0 == 0) goto L82
            int r5 = r0.intValue()
        L69:
            if (r4 == 0) goto L6f
        L6b:
            android.net.Uri r7 = com.bytedance.ies.bullet.service.schema.utils.SchemaUtilsKt.removeQueryParameterSafely(r4, r1)
        L6f:
            java.lang.String r1 = java.lang.String.valueOf(r7)
            com.ss.android.ugc.aweme.detail.api.DetailApi$IDetailApi r0 = com.ss.android.ugc.aweme.detail.api.DetailApi.LIZIZ
            com.bytedance.retrofit2.Call r0 = r0.loadMoreOlympicAwemes(r1, r5, r2, r3)
            com.bytedance.retrofit2.SsResponse r0 = r0.execute()
            java.lang.Object r0 = r0.body()
            return r0
        L82:
            if (r4 == 0) goto L95
            java.lang.String r0 = com.bytedance.ies.bullet.service.schema.utils.SchemaUtilsKt.getQueryParameterSafely(r4, r1)
            if (r0 == 0) goto L95
            java.lang.Integer r0 = kotlin.text.StringsKt.toIntOrNull(r0)
            if (r0 == 0) goto L95
            int r5 = r0.intValue()
            goto L6b
        L95:
            r5 = 12
            goto L69
        L98:
            r2 = 6
            goto L3d
        L9a:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS107S0200000_9.call$9(Y.ACallableS107S0200000_9):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Iterable, java.util.List] */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.util.ArrayList] */
    public static final Object call$0(ACallableS107S0200000_9 aCallableS107S0200000_9) {
        EffectCategoryResponse effectCategoryResponse;
        ?? EmptyList;
        List<Effect> totalEffects;
        List<EffectCategoryResponse> categoryResponseList;
        EffectChannelResponse effectChannelResponse = (EffectChannelResponse) aCallableS107S0200000_9.l0;
        if (effectChannelResponse != null && (categoryResponseList = effectChannelResponse.getCategoryResponseList()) != null) {
            effectCategoryResponse = (EffectCategoryResponse) CollectionsKt___CollectionsKt.firstOrNull((List) categoryResponseList);
        } else {
            effectCategoryResponse = null;
        }
        if (effectCategoryResponse != null && (totalEffects = effectCategoryResponse.getTotalEffects()) != null) {
            EmptyList = new ArrayList();
            for (Object obj : totalEffects) {
                Effect effect = (Effect) obj;
                Intrinsics.checkNotNullParameter(effect, "<this>");
                if (1 != effect.getEffectType()) {
                    EmptyList.add(obj);
                }
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetch, onSuccess, size:");
        sb.append(EmptyList.size());
        C1771850w6G.LJI("moment_beauty_repo", StringBuilderCache.release(sb));
        final MomentBeautyRepoImpl momentBeautyRepoImpl = (MomentBeautyRepoImpl) aCallableS107S0200000_9.l1;
        momentBeautyRepoImpl.getClass();
        final ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(EmptyList, 10));
        Iterator it = EmptyList.iterator();
        while (it.hasNext()) {
            arrayList.add(((Effect) it.next()).getEffectId());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Effect effect2 : EmptyList) {
            if (((C0GDR) momentBeautyRepoImpl.LJ.getValue()).LJIJJ(effect2)) {
                momentBeautyRepoImpl.LIZIZ.add(effect2.getEffectId());
                momentBeautyRepoImpl.LIZJ.put(effect2.getEffectId(), effect2);
            } else {
                arrayList2.add(effect2);
            }
        }
        if (arrayList2.isEmpty()) {
            momentBeautyRepoImpl.LIZ(arrayList);
        } else {
            C1771850w6G.LJI("moment_beauty_repo", "downloadEffectList :" + CollectionsKt___CollectionsKt.joinToString$default(arrayList2, null, null, null, 0, null, AFLambdaS362S0000000_9.get$arr$(81), 31, null));
            final Ref.IntRef intRef = new Ref.IntRef();
            ((C0GDR) momentBeautyRepoImpl.LJ.getValue()).LIZJ(arrayList, true, null, new IFetchEffectListListener() { // from class: X.0GEB
                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                public final void onSuccess(List<Effect> list) {
                    MomentBeautyRepoImpl momentBeautyRepoImpl2 = momentBeautyRepoImpl;
                    ACallableS47S0300000_9 aCallableS47S0300000_9 = new ACallableS47S0300000_9(list, momentBeautyRepoImpl2, arrayList, 0);
                    momentBeautyRepoImpl2.getClass();
                    ThreadExtensionKt.LIZLLL(0L, new ALambdaS840S0100000_9(aCallableS47S0300000_9, (Callable<Unit>) 45));
                }

                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener
                public final void onFail(ExceptionResult exceptionResult) {
                    Exception runtimeException;
                    Exception exception;
                    C1771850w6G.LJI("moment_beauty_repo", "downloadEffectList  onFail");
                    if (exceptionResult != null && (exception = exceptionResult.getException()) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(exception);
                    }
                    if (intRef.element == 0) {
                        if (exceptionResult == null || (runtimeException = exceptionResult.getException()) == null) {
                            runtimeException = new RuntimeException("download onFail");
                        }
                        PublishSubject<Result<List<Effect>>> publishSubject = momentBeautyRepoImpl.LIZLLL;
                        Object objCreateFailure = ResultKt.createFailure(runtimeException);
                        Result.m1866constructorimpl(objCreateFailure);
                        publishSubject.onNext(Result.m1865boximpl(objCreateFailure));
                    }
                    intRef.element++;
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r5v3, types: [T, com.ss.android.ugc.aweme.base.api.BaseResponse, com.ss.android.ugc.aweme.detail.model.BatchDetailList] */
    public static final Object call$8(ACallableS107S0200000_9 aCallableS107S0200000_9) throws JSONException {
        FeedParam feedParam;
        HashMap<String, String> map;
        String enterFrom;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        int iIntValue;
        String str;
        String str2;
        String queryParameter;
        String imprId;
        FeedParam feedParam2;
        HashMap<String, String> awemeRequestParams;
        String str3;
        Integer intOrNull;
        String enterFrom2;
        C0G2G c0g2g = (C0G2G) aCallableS107S0200000_9.l0;
        Object obj = ((Object[]) aCallableS107S0200000_9.l1)[1];
        if (obj instanceof FeedParam) {
            feedParam = (FeedParam) obj;
        } else {
            feedParam = null;
        }
        c0g2g.a = feedParam;
        if (feedParam != null) {
            map = feedParam.extra;
        } else {
            map = null;
        }
        String str4 = "";
        if (feedParam == null || (enterFrom = feedParam.getEnterFrom()) == null) {
            enterFrom = "";
        }
        if (!JXAppBannerExp.LIZ() || !((C0G2P) JxAppSelectUgDebarSettings.LIZIZ.getValue()).LIZJ().contains(enterFrom)) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
        } else {
            JSONObject jSONObject = new JSONObject();
            FeedParam feedParam3 = ((C0G2G) aCallableS107S0200000_9.l0).a;
            if (feedParam3 != null) {
                enterFrom2 = feedParam3.getEnterFrom();
            } else {
                enterFrom2 = null;
            }
            jSONObject.put("enter_from", enterFrom2);
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        }
        Intrinsics.checkNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        FeedParam feedParam4 = ((C0G2G) aCallableS107S0200000_9.l0).a;
        if (feedParam4 != null) {
            MLLocalForceInsertExp.LIZ.getClass();
            if (MLLocalForceInsertExp.LIZ() && feedParam4.enableMLChannelBackInsert() && (feedParam2 = ((C0G2G) aCallableS107S0200000_9.l0).a) != null && (awemeRequestParams = feedParam2.getAwemeRequestParams()) != null && (str3 = awemeRequestParams.get("extra_request_source")) != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str3)) != null) {
                iIntValue = intOrNull.intValue();
            } else {
                iIntValue = 0;
            }
        } else {
            iIntValue = 0;
        }
        if (map == null || (str = map.get("item_list")) == null) {
            str = "";
        }
        String str5 = DetailApi.LIZ;
        OlympicStruct olympicStructBody = DetailApi.LIZIZ.initOlympicAwemes(str, "", "", "", iIntValue, SimpleLocationHelper.isLocationEnabled() ? 1 : 0, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString).execute().body();
        if (map != null && (str2 = map.get("url")) != null && StringsKt__StringsKt.contains$default((CharSequence) str2, (CharSequence) "ifReport", false, 2, (Object) null)) {
            Uri uri = Uri.parse(str2);
            if (uri != null) {
                queryParameter = uri.getQueryParameter("ifReport");
            } else {
                queryParameter = null;
            }
            JSONObject jSONObjectPut = new JSONObject().put("error_code", olympicStructBody.error_code).put("error_desc", olympicStructBody.message).put(PushMessageHelper.ERROR_TYPE, olympicStructBody.status_msg).put("status", olympicStructBody.status_code);
            LogPbBean logPbBean = olympicStructBody.getLogPbBean();
            if (logPbBean != null && (imprId = logPbBean.getImprId()) != null) {
                str4 = imprId;
            }
            ApmAgent.monitorEvent(queryParameter, jSONObjectPut.put("logid", str4), null, null);
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = olympicStructBody;
        }
        return callScope.getCallResult().value;
    }

    public ACallableS107S0200000_9(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ACallableS107S0200000_9(X.C0G2G r2, java.lang.Object[] r3, int r4) {
        /*
            r1 = this;
            r1.$t = r4
            int r4 = 8 - r4
            if (r4 == 0) goto Lf
            r0 = r1
            r0.l0 = r3
            r0.l1 = r2
        Lb:
            r0.<init>()
            return
        Lf:
            r0 = r1
            r0.l0 = r2
            r0.l1 = r3
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS107S0200000_9.<init>(X.0G2G, java.lang.Object[], int):void");
    }
}
