package X;

import X.C1DDX;
import X.C5664022p;
import X.C5665022q;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import bolts.Task;
import bytekn.foundation.logger.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImSocialEffectSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.media.mango.EffectGame;
import com.ss.android.ugc.aweme.im.sdk.chat.media.mango.EffectGameResponse;
import com.ss.android.ugc.aweme.im.sdk.chat.media.mango.NetworkApi;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.022p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5664022p extends ViewModel {
    public static final C1DDX f = ImSocialEffectSetting.LIZ();
    public static final String g;
    public static final String h;
    public static final String i;
    public static ConcurrentHashMap<String, Pair<Boolean, Integer>> j;
    public static final Map<String, EffectGameResponse> k;
    public final MutableLiveData<EffectGameResponse> a = new MutableLiveData<>();
    public final MutableLiveData<EffectGame> b = new MutableLiveData<>();
    public final MutableLiveData<Boolean> c = new MutableLiveData<>();
    public final Map<String, Boolean> d = new LinkedHashMap();
    public boolean e;

    static {
        int iLIZIZ = ImSocialEffectSetting.LIZ().LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("im_effect_game_parse_color_");
        sb.append(iLIZIZ);
        g = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("im_effect_game_data_cache_");
        sb2.append(iLIZIZ);
        h = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("im_effect_parse_color_key_");
        sb3.append(iLIZIZ);
        i = StringBuilderCache.release(sb3);
        k = new LinkedHashMap();
    }

    public static EffectGame Zk1(String str) {
        EffectGame effectGame = new EffectGame();
        effectGame.setMockData(true);
        effectGame.setEffectId(str);
        return effectGame;
    }

    public final void Yk1(final boolean z, boolean z2, boolean z3) {
        String strLJI;
        Object obj;
        boolean z4;
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        C1DDX c1ddxLIZ = ImSocialEffectSetting.LIZ();
        final String cacheKey = C5665022q.LIZ(z);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchData useCacheFirst ");
        sb.append(z2);
        sb.append(" useMockData  ");
        sb.append(z3);
        C5665022q.LIZIZ(StringBuilderCache.release(sb));
        if (z2) {
            Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
            if (!f.LJIIIZ()) {
                obj = null;
            } else {
                obj = ((LinkedHashMap) k).get(cacheKey);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("use catch data = ");
            sb2.append(cacheKey);
            sb2.append(" has data ");
            if (obj != null) {
                z4 = true;
            } else {
                z4 = false;
            }
            sb2.append(z4);
            C5665022q.LIZIZ(StringBuilderCache.release(sb2));
            if (obj != null) {
                this.a.setValue(obj);
            } else {
                if (z3 && c1ddxLIZ.LJJIIZI()) {
                    EffectGameResponse effectGameResponse = new EffectGameResponse();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Zk1("-13571"));
                    arrayList.add(Zk1("-13572"));
                    arrayList.add(Zk1("-13573"));
                    arrayList.add(Zk1("-13574"));
                    arrayList.add(Zk1("-13575"));
                    arrayList.add(Zk1("-13576"));
                    effectGameResponse.setRecommendEffectList(arrayList);
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(Zk1("-24682"));
                    arrayList2.add(Zk1("-24684"));
                    arrayList2.add(Zk1("-24686"));
                    effectGameResponse.setRecentEffectList(arrayList2);
                    this.a.setValue(effectGameResponse);
                }
                final Function0<Unit> function0 = new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.media.mango.EffectGameViewModel$doFetchData$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        Object obj2;
                        boolean z5;
                        if (!booleanRef.element) {
                            C1DDX c1ddx = C5664022p.f;
                            String cacheKey2 = cacheKey;
                            Intrinsics.checkNotNullParameter(cacheKey2, "cacheKey");
                            if (!C5664022p.f.LJIIIZ()) {
                                obj2 = null;
                            } else {
                                obj2 = ((LinkedHashMap) C5664022p.k).get(cacheKey2);
                            }
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("use catch data = ");
                            sb3.append(cacheKey);
                            sb3.append(" has data ");
                            if (obj2 != null) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            sb3.append(z5);
                            C5665022q.LIZIZ(StringBuilderCache.release(sb3));
                            if (obj2 != null) {
                                this.a.setValue(obj2);
                            }
                        }
                        return Unit.INSTANCE;
                    }
                };
                if (this.e) {
                    Log log = Log.INSTANCE;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("no need to preloadParseColor ");
                    sb3.append(this.e);
                    log.d("ch.kb", StringBuilderCache.release(sb3));
                } else {
                    this.e = true;
                    Task.call(new Callable() { // from class: X.020e
                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Removed duplicated region for block: B:15:0x0091  */
                        /* JADX WARN: Removed duplicated region for block: B:36:0x0111 A[Catch: Exception -> 0x01cb, TryCatch #3 {Exception -> 0x01cb, blocks: (B:34:0x0103, B:36:0x0111, B:37:0x0127, B:45:0x0174, B:47:0x0178, B:49:0x0185, B:50:0x018d, B:51:0x019c, B:53:0x01a7, B:54:0x01af, B:43:0x0157, B:39:0x013e, B:41:0x0144), top: B:67:0x0103, inners: #4 }] */
                        /* JADX WARN: Removed duplicated region for block: B:37:0x0127 A[Catch: Exception -> 0x01cb, TryCatch #3 {Exception -> 0x01cb, blocks: (B:34:0x0103, B:36:0x0111, B:37:0x0127, B:45:0x0174, B:47:0x0178, B:49:0x0185, B:50:0x018d, B:51:0x019c, B:53:0x01a7, B:54:0x01af, B:43:0x0157, B:39:0x013e, B:41:0x0144), top: B:67:0x0103, inners: #4 }] */
                        /* JADX WARN: Removed duplicated region for block: B:44:0x0173  */
                        /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.String] */
                        /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.Object] */
                        @Override // java.util.concurrent.Callable
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final java.lang.Object call() {
                            /*
                                Method dump skipped, instructions count: 541
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.CallableC5601020e.call():java.lang.Object");
                        }
                    }, ThreadPoolHelper.getIOExecutor());
                }
            }
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("cacheKey = ");
        sb4.append(cacheKey);
        C5665022q.LIZIZ(StringBuilderCache.release(sb4));
        NetworkApi.LIZ.getClass();
        NetworkApi networkApiLIZ = NetworkApi.Companion.LIZ();
        C1DDX c1ddxLIZ2 = ImSocialEffectSetting.LIZ();
        if (!z ? (strLJI = c1ddxLIZ2.LJI()) == null : (strLJI = c1ddxLIZ2.LIZLLL()) == null) {
            strLJI = "";
        }
        String effectSDKVersion = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).getEffectSDKVersion();
        if (TextUtils.isEmpty(effectSDKVersion)) {
            effectSDKVersion = f.LJIIIIZZ();
        }
        networkApiLIZ.queryRecommendEffectList(strLJI, effectSDKVersion, c1ddxLIZ.LJIILLIIL()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new C5666022r(new Function1<EffectGameResponse, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.media.mango.EffectGameViewModel$doFetchData$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EffectGameResponse effectGameResponse2) {
                Integer numValueOf;
                Integer numValueOf2;
                Pair<Boolean, Integer> pair;
                EffectGameResponse effectGameResponse3 = effectGameResponse2;
                booleanRef.element = true;
                C1DDX c1ddx = C5664022p.f;
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("fetch data result: cacheKey ");
                sb5.append(cacheKey);
                sb5.append(",status_code ");
                sb5.append(effectGameResponse3.status_code);
                sb5.append(" recommendEffectList = ");
                List<EffectGame> recommendEffectList = effectGameResponse3.getRecommendEffectList();
                Integer numValueOf3 = null;
                if (recommendEffectList != null) {
                    numValueOf = Integer.valueOf(recommendEffectList.size());
                } else {
                    numValueOf = null;
                }
                sb5.append(numValueOf);
                sb5.append(",recentEffectList = ");
                List<EffectGame> recentEffectList = effectGameResponse3.getRecentEffectList();
                if (recentEffectList != null) {
                    numValueOf2 = Integer.valueOf(recentEffectList.size());
                } else {
                    numValueOf2 = null;
                }
                sb5.append(numValueOf2);
                C5665022q.LIZIZ(StringBuilderCache.release(sb5));
                int i2 = effectGameResponse3.status_code;
                if (i2 == 0) {
                    List<EffectGame> recommendEffectList2 = effectGameResponse3.getRecommendEffectList();
                    if (recommendEffectList2 != null) {
                        for (EffectGame effectGame : recommendEffectList2) {
                            ConcurrentHashMap<String, Pair<Boolean, Integer>> concurrentHashMap = C5664022p.j;
                            if (concurrentHashMap != null && (pair = concurrentHashMap.get(effectGame.getParseColorCacheKey())) != null && pair.getFirst().booleanValue() && pair.getSecond() != null) {
                                effectGame.setParseBgColor(pair.getSecond());
                            }
                        }
                    }
                    this.a.setValue(effectGameResponse3);
                    C1DDX c1ddx2 = C5664022p.f;
                    String str = cacheKey;
                    C5664022p.k.put(str, effectGameResponse3);
                    Keva repo = Keva.getRepo(C5664022p.h);
                    Intrinsics.checkNotNull(repo);
                    try {
                        repo.storeString(str, GsonUtil.toJson(effectGameResponse3));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.med.man10.EffectGameViewModel$Companion", "saveCacheData", "java/lang/Exception", ProfileManager.VERSION);
                        ALog.w("CommonKevaUtils", "can storeGsonObject EffectGameResponse, key=" + str, e);
                    }
                    C1DDX c1ddx3 = C5664022p.f;
                    StringBuilder sb6 = new StringBuilder("saveCacheData cacheKey = cacheKey recommendEffectList ");
                    List<EffectGame> recommendEffectList3 = effectGameResponse3.getRecommendEffectList();
                    if (recommendEffectList3 != null) {
                        numValueOf3 = Integer.valueOf(recommendEffectList3.size());
                    }
                    sb6.append(numValueOf3);
                    C5665022q.LIZIZ(sb6.toString());
                } else if (i2 == C5664022p.f.LJIILJJIL()) {
                    this.c.setValue(Boolean.TRUE);
                } else {
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("fetchData error = ");
                    sb7.append(effectGameResponse3.status_code);
                    sb7.append(' ');
                    sb7.append(effectGameResponse3.status_msg);
                    C5665022q.LIZIZ(StringBuilderCache.release(sb7));
                }
                return Unit.INSTANCE;
            }
        }), new C5666022r(new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.media.mango.EffectGameViewModel$doFetchData$3
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                this.this$0.c.setValue(Boolean.TRUE);
                C1DDX c1ddx = C5664022p.f;
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("report status response error = ");
                sb5.append(th);
                C5665022q.LIZIZ(StringBuilderCache.release(sb5));
                return Unit.INSTANCE;
            }
        }));
    }
}
