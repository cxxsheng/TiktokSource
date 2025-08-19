package Y;

import X.C1368260lbJ;
import X.C1368300lbN;
import X.C1368350lbS;
import X.C1369380ld7;
import com.bytedance.android.livesdk.service.UserSearchService;
import com.bytedance.android.livesdk.service.UserSearchServiceV2;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.dsp.guider.background.BackgroundPlayableGuideData;
import com.ss.android.ugc.aweme.dsp.guider.background.ExpGuideRepository;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.log.ToolsLogger;
import com.ss.android.ugc.aweme.newdetail.component.PoiInDoorBottomDitoView;
import com.ss.android.ugc.aweme.pinch.component.PinchComponent;
import com.ss.android.ugc.aweme.pinch.component.PinchControlComponent;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import com.ss.android.ugc.aweme.tools.infini.filter.feature.model.FilterConfig;
import com.ss.android.ugc.aweme.tools.infini.filter.feature.model.FilterConfigExtra;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes24.dex */
public class AOSubscribeS774S0100000_29 implements ObservableOnSubscribe {
    public final int $t;
    public Object l0;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<Boolean> observableEmitter) {
        switch (this.$t) {
            case 0:
                subscribe$0(this, observableEmitter);
                break;
            case 1:
                subscribe$1(this, observableEmitter);
                break;
            case 2:
                subscribe$2(this, observableEmitter);
                break;
            case 3:
                subscribe$3(this, observableEmitter);
                break;
            case 4:
                subscribe$4(this, observableEmitter);
                break;
            case 5:
                subscribe$5(this, observableEmitter);
                break;
            case 6:
                subscribe$6(this, observableEmitter);
                break;
            case 7:
                subscribe$7(this, observableEmitter);
                break;
        }
    }

    public AOSubscribeS774S0100000_29(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void subscribe$4(AOSubscribeS774S0100000_29 aOSubscribeS774S0100000_29, ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((PoiInDoorBottomDitoView) aOSubscribeS774S0100000_29.l0).getLocationAndRequest();
    }

    public static final void subscribe$0(AOSubscribeS774S0100000_29 aOSubscribeS774S0100000_29, ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        UserSearchService userSearchService = UserSearchService.LIZ;
        UserSearchService.LJ((List) aOSubscribeS774S0100000_29.l0);
        it.onNext(Boolean.TRUE);
        it.onComplete();
    }

    public static final void subscribe$1(AOSubscribeS774S0100000_29 aOSubscribeS774S0100000_29, ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        UserSearchServiceV2 userSearchServiceV2 = UserSearchServiceV2.LIZ;
        it.onNext(UserSearchServiceV2.LJ((List) aOSubscribeS774S0100000_29.l0));
        it.onComplete();
    }

    public static final void subscribe$7(AOSubscribeS774S0100000_29 aOSubscribeS774S0100000_29, final ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        final C1369380ld7 c1369380ld7 = (C1369380ld7) aOSubscribeS774S0100000_29.l0;
        c1369380ld7.b.LJIILL("filtercomposer", false, new IFetchEffectChannelListener() { // from class: X.0lcw
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener
            public final void onFail(ExceptionResult exceptionResult) {
                Exception runtimeException;
                ObservableEmitter<List<C1369290lcy>> observableEmitter = emitter;
                if (exceptionResult == null || (runtimeException = exceptionResult.getException()) == null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("failed on fetch remote filters, msg : ");
                    sb.append(exceptionResult);
                    sb.append("?.msg, code : ");
                    sb.append(exceptionResult);
                    sb.append("?.errorCode");
                    runtimeException = new RuntimeException(StringBuilderCache.release(sb));
                }
                observableEmitter.onError(runtimeException);
                ToolsLogger toolsLogger = ToolsLogger.LIZ;
                C1370650lfA c1370650lfA = C1370650lfA.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onFail, msg : ");
                sb2.append(exceptionResult);
                sb2.append("?.msg, code : ");
                sb2.append(exceptionResult);
                sb2.append("?.errorCode");
                toolsLogger.LJI(c1370650lfA, "requestEffectPlatform", StringBuilderCache.release(sb2));
                emitter.onComplete();
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(EffectChannelResponse effectChannelResponse) throws NumberFormatException {
                List<EffectCategoryResponse> categoryResponseList;
                int i;
                FilterConfig filterConfig;
                String strSubstring;
                boolean z;
                String filterconfig;
                EffectChannelResponse effectChannelResponse2 = effectChannelResponse;
                c1369380ld7.getClass();
                ArrayList arrayList = new ArrayList();
                if (effectChannelResponse2 != null && (categoryResponseList = effectChannelResponse2.getCategoryResponseList()) != null) {
                    int i2 = 10;
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(categoryResponseList, 10));
                    for (EffectCategoryResponse effectCategoryResponse : categoryResponseList) {
                        List<Effect> totalEffects = effectCategoryResponse.getTotalEffects();
                        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(totalEffects, i2));
                        for (Effect effect : totalEffects) {
                            String categoryName = effectCategoryResponse.getName();
                            String categoryId = effectCategoryResponse.getId();
                            Intrinsics.checkNotNullParameter(effect, "effect");
                            Intrinsics.checkNotNullParameter(categoryName, "categoryName");
                            Intrinsics.checkNotNullParameter(categoryId, "categoryId");
                            try {
                                i = Integer.parseInt(effect.getEffectId());
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.fi.fea.mo.FilterNetDataKt", "gfilid", "java/lang/Exception", ProfileManager.VERSION);
                                i = -1;
                            }
                            String resourceId = effect.getResourceId();
                            String extra = effect.getExtra();
                            String name = effect.getName();
                            List<String> tags = effect.getTags();
                            if (tags != null && !tags.isEmpty()) {
                                for (String str : tags) {
                                    filterConfig = null;
                                    if (StringsKt__StringsJVMKt.startsWith$default(str, "pinyin:", false, 2, null)) {
                                        strSubstring = str.substring(7);
                                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                                        break;
                                    }
                                }
                                filterConfig = null;
                                strSubstring = null;
                            } else {
                                filterConfig = null;
                                strSubstring = null;
                            }
                            String uri = effect.getFileUrl().getUri();
                            List<String> urlList = effect.getFileUrl().getUrlList();
                            List<String> tags2 = effect.getTags();
                            if (tags2 == null) {
                                tags2 = new ArrayList<>();
                            }
                            String tagsUpdatedAt = effect.getTagsUpdatedAt();
                            String str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) effect.getIconUrl().getUrlList());
                            String extra2 = effect.getExtra();
                            if (extra2 != null && !StringsKt__StringsKt.isBlank(extra2)) {
                                z = false;
                            } else {
                                z = true;
                            }
                            if (z) {
                                ToolsLogger toolsLogger = ToolsLogger.LIZ;
                                C1370650lfA c1370650lfA = C1370650lfA.LIZIZ;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("extractFilterConfig extra isNullOrBlank, effect = ");
                                sb.append(effect);
                                toolsLogger.LJI(c1370650lfA, "extractFilterConfig", StringBuilderCache.release(sb));
                            } else {
                                try {
                                    FilterConfigExtra filterConfigExtra = (FilterConfigExtra) CreativeNetworkFactory.LIZLLL().fromJson(extra2, FilterConfigExtra.class);
                                    if (filterConfigExtra != null && (filterconfig = filterConfigExtra.getFilterconfig()) != null) {
                                        ToolsLogger toolsLogger2 = ToolsLogger.LIZ;
                                        C1370650lfA c1370650lfA2 = C1370650lfA.LIZIZ;
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("filterConfigJsonString = ");
                                        sb2.append(filterconfig);
                                        toolsLogger2.LJI(c1370650lfA2, "extractFilterConfig", StringBuilderCache.release(sb2));
                                        filterConfig = (FilterConfig) CreativeNetworkFactory.LIZLLL().fromJson(filterconfig, FilterConfig.class);
                                    }
                                } catch (Exception e2) {
                                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.inf.fi.fea.mo.FilterNetDataKt", "extfilcon", "java/lang/Exception", ProfileManager.VERSION);
                                    ToolsLogger toolsLogger3 = ToolsLogger.LIZ;
                                    C1370650lfA c1370650lfA3 = C1370650lfA.LIZIZ;
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("extractFilterConfig error = ");
                                    sb3.append(e2.getMessage());
                                    toolsLogger3.LJI(c1370650lfA3, "extractFilterConfig", StringBuilderCache.release(sb3));
                                    filterConfig = null;
                                }
                            }
                            arrayList3.add(new C1369280lcx(new C1369260lcv(i, resourceId, name, categoryName, categoryId, strSubstring, uri, urlList, tags2, tagsUpdatedAt, extra, str2, filterConfig), false, 55));
                        }
                        arrayList2.add(new C1369290lcy(effectCategoryResponse.getName(), effectCategoryResponse.getId(), arrayList3, 1));
                        i2 = 10;
                    }
                    arrayList.addAll(arrayList2);
                }
                ToolsLogger.LIZ.LJI(C1370650lfA.LIZIZ, "requestEffectPlatform", "onSuccess");
                emitter.onNext(arrayList);
                emitter.onComplete();
            }
        });
    }

    public static final void subscribe$3(AOSubscribeS774S0100000_29 aOSubscribeS774S0100000_29, ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        C1368350lbS c1368350lbS = (C1368350lbS) aOSubscribeS774S0100000_29.l0;
        c1368350lbS.getClass();
        emitter.onNext(new C1368300lbN(new C1368260lbJ(c1368350lbS.LIZ.LIZIZ(), CollectionsKt__CollectionsKt.emptyList()), true));
        emitter.onComplete();
    }

    public static final void subscribe$5(AOSubscribeS774S0100000_29 aOSubscribeS774S0100000_29, ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        PinchComponent pinchComponent = (PinchComponent) aOSubscribeS774S0100000_29.l0;
        pinchComponent.j = FeedPinchService.INSTANCE.getPinchViewModel(pinchComponent.getNullableActivity(), ((PinchComponent) aOSubscribeS774S0100000_29.l0).k);
        EventBusWrapper.register((PinchComponent) aOSubscribeS774S0100000_29.l0);
        it.onNext(Unit.INSTANCE);
    }

    public static final void subscribe$6(AOSubscribeS774S0100000_29 aOSubscribeS774S0100000_29, ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        PinchControlComponent pinchControlComponent = (PinchControlComponent) aOSubscribeS774S0100000_29.l0;
        pinchControlComponent.j = FeedPinchService.INSTANCE.getPinchViewModel(pinchControlComponent.LJJLIIJ(), ((PinchControlComponent) aOSubscribeS774S0100000_29.l0).getEventType());
        it.onNext(Unit.INSTANCE);
    }

    public static final void subscribe$2(AOSubscribeS774S0100000_29 aOSubscribeS774S0100000_29, ObservableEmitter it) {
        boolean zBooleanValue;
        int iIntValue;
        long jLongValue;
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(it, "it");
        ExpGuideRepository expGuideRepository = (ExpGuideRepository) aOSubscribeS774S0100000_29.l0;
        BackgroundPlayableGuideData backgroundPlayableGuideDataLIZLLL = expGuideRepository.LIZLLL();
        expGuideRepository.getClass();
        Boolean hasBackgroundPlayed = backgroundPlayableGuideDataLIZLLL.getHasBackgroundPlayed();
        boolean z3 = false;
        if (hasBackgroundPlayed != null) {
            zBooleanValue = hasBackgroundPlayed.booleanValue();
        } else {
            zBooleanValue = false;
        }
        Integer showTimes = backgroundPlayableGuideDataLIZLLL.getShowTimes();
        if (showTimes != null) {
            iIntValue = showTimes.intValue();
        } else {
            iIntValue = 0;
        }
        Long lastShowTime = backgroundPlayableGuideDataLIZLLL.getLastShowTime();
        if (lastShowTime != null) {
            jLongValue = lastShowTime.longValue();
        } else {
            jLongValue = 0;
        }
        if (iIntValue < 2) {
            z = true;
        } else {
            z = false;
        }
        boolean z4 = !zBooleanValue;
        if (System.currentTimeMillis() - jLongValue > 86400000) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z4 && z && z2) {
            z3 = true;
        }
        it.onNext(Boolean.valueOf(z3));
        it.onComplete();
    }
}
