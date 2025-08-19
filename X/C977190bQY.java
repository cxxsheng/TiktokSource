package X;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.locallife.aweme.groupon.guesslike.data.ditoprotocol.GuessLikeNode;
import com.bytedance.locallife.aweme.groupon.guesslike.perf.GuessLikePerfManager;
import com.bytedance.locallife.aweme.groupon.guesslike.perf.PageAbilityType;
import com.bytedance.locallife.aweme.groupon.guesslike.perf.preload.PreloadAbility;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.bizmodule.diamond.preload.TriggerAction;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.KotlinNothingValueException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bQY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C977190bQY {
    public final Context LIZ;
    public final String LIZIZ;
    public C991430bnW LIZJ;
    public final C977220bQb LIZLLL;
    public final C0UPY LJ;

    public final C997570bxQ LIZIZ() {
        Object obj = ((LinkedHashMap) this.LIZLLL.LIZJ).get(PageAbilityType.NATIVE_CARD_PRELOAD);
        if (obj instanceof C997570bxQ) {
            return (C997570bxQ) obj;
        }
        return null;
    }

    public final PreloadAbility LIZJ() {
        Object obj = ((LinkedHashMap) this.LIZLLL.LIZJ).get(PageAbilityType.PRELOAD);
        if (obj instanceof PreloadAbility) {
            return (PreloadAbility) obj;
        }
        return null;
    }

    public final C977170bQW LIZLLL() {
        Object obj = ((LinkedHashMap) this.LIZLLL.LIZJ).get(PageAbilityType.PREFETCH_PRERENDER);
        if (obj instanceof C977170bQW) {
            return (C977170bQW) obj;
        }
        return null;
    }

    public final C977450bQy LJ() {
        Object obj = ((LinkedHashMap) this.LIZLLL.LIZJ).get(PageAbilityType.RENDER_PRIORITY_BOOST);
        if (obj instanceof C977450bQy) {
            return (C977450bQy) obj;
        }
        return null;
    }

    public C977190bQY(Context context, String scene) {
        C0UPY c0upy;
        C962100b2D c962100b2D;
        C967850bBU c967850bBU;
        C996050buy c996050buy;
        C087F c087f;
        String[] strArrLIZIZ;
        C980500bVt c980500bVt;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = context;
        this.LIZIZ = scene;
        this.LIZLLL = new C977220bQb(context, scene);
        C422801dv c422801dv = C422801dv.LIZ;
        C996050buy c996050buy2 = null;
        try {
            C422801dv.LIZ.getClass();
            Map<C423701e4, Object> map = C422801dv.LIZJ;
            if (map.containsKey(new C423701e4(scene, "life_mall_simple_opt_config"))) {
                Object obj = ((LinkedHashMap) map).get(new C423701e4(scene, "life_mall_simple_opt_config"));
                c0upy = (C0UPY) (obj instanceof C0UPY ? obj : null);
            } else {
                JsonElement jsonElementLIZ = C422801dv.LIZ(scene, "life_mall_simple_opt_config");
                if (jsonElementLIZ != null) {
                    Object objFromJson = C021T.LIZIZ().fromJson(jsonElementLIZ, new TypeToken<C0UPY>() { // from class: X.0bQg
                    }.getType());
                    c0upy = (C0UPY) (objFromJson instanceof C0UPY ? objFromJson : null);
                } else {
                    c0upy = null;
                }
                map.put(new C423701e4(scene, "life_mall_simple_opt_config"), c0upy);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.gue.per1.pag12", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                Ensure.ensureNotReachHere(thM1869exceptionOrNullimpl);
                c0upy = null;
            } else {
                throw new KotlinNothingValueException();
            }
        }
        this.LJ = c0upy;
        C977220bQb c977220bQb = this.LIZLLL;
        c977220bQb.LJ = c0upy;
        C422801dv c422801dv2 = C422801dv.LIZ;
        String str = c977220bQb.LIZIZ;
        try {
            C422801dv.LIZ.getClass();
            Map<C423701e4, Object> map2 = C422801dv.LIZJ;
            if (map2.containsKey(new C423701e4(str, "life_mall_prefetch_data_prerender_config"))) {
                Object obj2 = ((LinkedHashMap) map2).get(new C423701e4(str, "life_mall_prefetch_data_prerender_config"));
                c962100b2D = (C962100b2D) (obj2 instanceof C962100b2D ? obj2 : null);
            } else {
                JsonElement jsonElementLIZ2 = C422801dv.LIZ(str, "life_mall_prefetch_data_prerender_config");
                if (jsonElementLIZ2 != null) {
                    Object objFromJson2 = C021T.LIZIZ().fromJson(jsonElementLIZ2, new TypeToken<C962100b2D>() { // from class: X.0bQf
                    }.getType());
                    c962100b2D = (C962100b2D) (objFromJson2 instanceof C962100b2D ? objFromJson2 : null);
                } else {
                    c962100b2D = null;
                }
                map2.put(new C423701e4(str, "life_mall_prefetch_data_prerender_config"), c962100b2D);
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.lo.aw.groupon.gue.per1.pre7.pre102", "c", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure2 = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure2);
            Throwable thM1869exceptionOrNullimpl2 = Result.m1869exceptionOrNullimpl(objCreateFailure2);
            if (thM1869exceptionOrNullimpl2 != null) {
                Ensure.ensureNotReachHere(thM1869exceptionOrNullimpl2);
                c962100b2D = null;
            } else {
                throw new KotlinNothingValueException();
            }
        }
        if (c962100b2D != null && c962100b2D.LIZIZ() == 1) {
            this.LIZLLL.LIZJ.put(PageAbilityType.PREFETCH_PRERENDER, new C977170bQW(c977220bQb, c962100b2D));
        }
        C977220bQb context2 = this.LIZLLL;
        Intrinsics.checkNotNullParameter(context2, "context");
        C422801dv c422801dv3 = C422801dv.LIZ;
        String str2 = context2.LIZIZ;
        try {
            C422801dv.LIZ.getClass();
            Map<C423701e4, Object> map3 = C422801dv.LIZJ;
            if (map3.containsKey(new C423701e4(str2, "life_mall_lynx_preload_config"))) {
                Object obj3 = ((LinkedHashMap) map3).get(new C423701e4(str2, "life_mall_lynx_preload_config"));
                c967850bBU = (C967850bBU) (obj3 instanceof C967850bBU ? obj3 : null);
            } else {
                JsonElement jsonElementLIZ3 = C422801dv.LIZ(str2, "life_mall_lynx_preload_config");
                if (jsonElementLIZ3 != null) {
                    Object objFromJson3 = C021T.LIZIZ().fromJson(jsonElementLIZ3, new TypeToken<C967850bBU>() { // from class: X.0bQe
                    }.getType());
                    c967850bBU = (C967850bBU) (objFromJson3 instanceof C967850bBU ? objFromJson3 : null);
                } else {
                    c967850bBU = null;
                }
                map3.put(new C423701e4(str2, "life_mall_lynx_preload_config"), c967850bBU);
            }
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.b.lo.aw.groupon.gue.per1.pre1.pre180", "c", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure3 = ResultKt.createFailure(th3);
            Result.m1866constructorimpl(objCreateFailure3);
            Throwable thM1869exceptionOrNullimpl3 = Result.m1869exceptionOrNullimpl(objCreateFailure3);
            if (thM1869exceptionOrNullimpl3 != null) {
                Ensure.ensureNotReachHere(thM1869exceptionOrNullimpl3);
                c967850bBU = null;
            } else {
                throw new KotlinNothingValueException();
            }
        }
        this.LIZLLL.LIZJ.put(PageAbilityType.PRELOAD, new PreloadAbility(context2, c967850bBU == null ? new C967850bBU(0, null, null) : c967850bBU));
        C977220bQb context3 = this.LIZLLL;
        Intrinsics.checkNotNullParameter(context3, "context");
        C422801dv c422801dv4 = C422801dv.LIZ;
        String str3 = context3.LIZIZ;
        try {
            C422801dv.LIZ.getClass();
            Map<C423701e4, Object> map4 = C422801dv.LIZJ;
            if (map4.containsKey(new C423701e4(str3, "life_mall_native_preload_config"))) {
                Object obj4 = ((LinkedHashMap) map4).get(new C423701e4(str3, "life_mall_native_preload_config"));
                c980500bVt = (C980500bVt) (obj4 instanceof C980500bVt ? obj4 : null);
            } else {
                JsonElement jsonElementLIZ4 = C422801dv.LIZ(str3, "life_mall_native_preload_config");
                if (jsonElementLIZ4 != null) {
                    Object objFromJson4 = C021T.LIZIZ().fromJson(jsonElementLIZ4, new TypeToken<C980500bVt>() { // from class: X.0bQh
                    }.getType());
                    c980500bVt = (C980500bVt) (objFromJson4 instanceof C980500bVt ? objFromJson4 : null);
                } else {
                    c980500bVt = null;
                }
                map4.put(new C423701e4(str3, "life_mall_native_preload_config"), c980500bVt);
            }
            if (c980500bVt != null && (c980500bVt.LIZ() == 1 || c980500bVt.LIZJ() == 1)) {
                this.LIZLLL.LIZJ.put(PageAbilityType.NATIVE_CARD_PRELOAD, new C997570bxQ(context3, c980500bVt));
            }
        } catch (Throwable th4) {
            CatcherTrace.reportThrowable(th4, "c.b.lo.aw.groupon.gue.per1.nat10.nat17", "c", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure4 = ResultKt.createFailure(th4);
            Result.m1866constructorimpl(objCreateFailure4);
            Throwable thM1869exceptionOrNullimpl4 = Result.m1869exceptionOrNullimpl(objCreateFailure4);
            if (thM1869exceptionOrNullimpl4 != null) {
                Ensure.ensureNotReachHere(thM1869exceptionOrNullimpl4);
            } else {
                throw new KotlinNothingValueException();
            }
        }
        C977220bQb context4 = this.LIZLLL;
        Intrinsics.checkNotNullParameter(context4, "context");
        String str4 = context4.LIZIZ;
        GuessLikePerfManager guessLikePerfManager = GuessLikePerfManager.LIZ;
        if (!Intrinsics.areEqual(str4, GuessLikePerfManager.LIZIZ())) {
            C422801dv c422801dv5 = C422801dv.LIZ;
            String str5 = context4.LIZIZ;
            try {
                C422801dv.LIZ.getClass();
                Map<C423701e4, Object> map5 = C422801dv.LIZJ;
                if (map5.containsKey(new C423701e4(str5, "life_mall_render_priority_config"))) {
                    Object obj5 = ((LinkedHashMap) map5).get(new C423701e4(str5, "life_mall_render_priority_config"));
                    c087f = (C087F) (obj5 instanceof C087F ? obj5 : null);
                } else {
                    JsonElement jsonElementLIZ5 = C422801dv.LIZ(str5, "life_mall_render_priority_config");
                    if (jsonElementLIZ5 != null) {
                        Object objFromJson5 = C021T.LIZIZ().fromJson(jsonElementLIZ5, new TypeToken<C087F>() { // from class: X.0bQi
                        }.getType());
                        c087f = (C087F) (objFromJson5 instanceof C087F ? objFromJson5 : null);
                    } else {
                        c087f = null;
                    }
                    map5.put(new C423701e4(str5, "life_mall_render_priority_config"), c087f);
                }
                if (c087f != null && (strArrLIZIZ = c087f.LIZIZ()) != null && strArrLIZIZ.length > 0) {
                    Intrinsics.checkNotNull(c087f);
                    this.LIZLLL.LIZJ.put(PageAbilityType.RENDER_PRIORITY_BOOST, new C977450bQy(context4, c087f));
                }
            } catch (Throwable th5) {
                CatcherTrace.reportThrowable(th5, "c.b.lo.aw.groupon.gue.per1.ren19.ren20", "c", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure5 = ResultKt.createFailure(th5);
                Result.m1866constructorimpl(objCreateFailure5);
                Throwable thM1869exceptionOrNullimpl5 = Result.m1869exceptionOrNullimpl(objCreateFailure5);
                if (thM1869exceptionOrNullimpl5 != null) {
                    Ensure.ensureNotReachHere(thM1869exceptionOrNullimpl5);
                } else {
                    throw new KotlinNothingValueException();
                }
            }
        }
        final C977220bQb context5 = this.LIZLLL;
        Intrinsics.checkNotNullParameter(context5, "context");
        C422801dv c422801dv6 = C422801dv.LIZ;
        String str6 = context5.LIZIZ;
        try {
            C422801dv.LIZ.getClass();
            Map<C423701e4, Object> map6 = C422801dv.LIZJ;
            if (map6.containsKey(new C423701e4(str6, "life_mall_config_for_tempo"))) {
                Object obj6 = ((LinkedHashMap) map6).get(new C423701e4(str6, "life_mall_config_for_tempo"));
                c996050buy = (C996050buy) (obj6 instanceof C996050buy ? obj6 : null);
            } else {
                JsonElement jsonElementLIZ6 = C422801dv.LIZ(str6, "life_mall_config_for_tempo");
                if (jsonElementLIZ6 != null) {
                    Object objFromJson6 = C021T.LIZIZ().fromJson(jsonElementLIZ6, new TypeToken<C996050buy>() { // from class: X.0bQd
                    }.getType());
                    c996050buy2 = (C996050buy) (objFromJson6 instanceof C996050buy ? objFromJson6 : null);
                }
                map6.put(new C423701e4(str6, "life_mall_config_for_tempo"), c996050buy2);
                c996050buy = c996050buy2;
            }
        } catch (Throwable th6) {
            CatcherTrace.reportThrowable(th6, "c.b.lo.aw.groupon.gue.per1.tem1.TempoAbility$Companion", "c", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure6 = ResultKt.createFailure(th6);
            Result.m1866constructorimpl(objCreateFailure6);
            Throwable thM1869exceptionOrNullimpl6 = Result.m1869exceptionOrNullimpl(objCreateFailure6);
            if (thM1869exceptionOrNullimpl6 != null) {
                Ensure.ensureNotReachHere(thM1869exceptionOrNullimpl6);
            } else {
                throw new KotlinNothingValueException();
            }
        }
        c996050buy = c996050buy == null ? new C996050buy(1, 1, 1, -20, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0) : c996050buy;
        if (c996050buy.LJIILIIL() == 1) {
            this.LIZLLL.LIZJ.put(PageAbilityType.TEMPO, new AbstractC977160bQV(context5) { // from class: X.0bQm
                public static final /* synthetic */ int LIZIZ = 0;

                @Override // X.AbstractC977160bQV
                public final void LIZIZ() {
                }

                @Override // X.AbstractC977160bQV
                public final void LIZLLL() {
                }

                @Override // X.AbstractC977160bQV
                public final void LIZJ() {
                    Set<Integer> set = C977350bQo.LIZ;
                    if (C977350bQo.LIZIZ) {
                        C977350bQo.LIZIZ = false;
                    }
                    C1869360ydX.LIZ();
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(context5);
                    Intrinsics.checkNotNullParameter(context5, "pagePerfContext");
                }
            });
        }
        this.LIZLLL.LJI = this;
    }

    public final InterfaceC973870bLC LIZ(int i, String url, GuessLikeNode node, C991430bnW guessLikeContext) {
        Object obj;
        String str;
        String str2;
        int iHashCode;
        Integer numValueOf;
        Object obj2;
        String str3;
        Object obj3;
        String str4;
        Integer numValueOf2;
        Integer numValueOf3;
        PreloadAbility preloadAbility;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(guessLikeContext, "guessLikeContext");
        C977170bQW c977170bQWLIZLLL = LIZLLL();
        if (c977170bQWLIZLLL != null) {
            synchronized (c977170bQWLIZLLL.LIZLLL) {
                boolean z = true;
                if (i > c977170bQWLIZLLL.LIZIZ.LIZ()) {
                    if (!c977170bQWLIZLLL.LJ) {
                        c977170bQWLIZLLL.LJ = true;
                        Object obj4 = ((LinkedHashMap) c977170bQWLIZLLL.LIZ.LIZJ).get(PageAbilityType.PRELOAD);
                        if ((obj4 instanceof PreloadAbility) && (preloadAbility = (PreloadAbility) obj4) != null) {
                            for (Map.Entry<C960090ayy, C977210bQa> entry : c977170bQWLIZLLL.LIZLLL.entrySet()) {
                                C960090ayy key = entry.getKey();
                                C977210bQa value = entry.getValue();
                                String url2 = key.LIZ;
                                InterfaceC973870bLC interfaceC973870bLC = value.LIZLLL;
                                Intrinsics.checkNotNullParameter(url2, "url");
                                if (preloadAbility.LIZIZ.LIZIZ() == 1) {
                                    preloadAbility.LJI(new C968050bBo(url2), new C973900bLF(interfaceC973870bLC, TriggerAction.INPAGE));
                                }
                            }
                        }
                        c977170bQWLIZLLL.LIZLLL.clear();
                    }
                } else {
                    Map<String, Object> mapLIZIZ = node.LIZIZ();
                    if (mapLIZIZ != null) {
                        obj = mapLIZIZ.get("card_rawdata");
                    } else {
                        obj = null;
                    }
                    if (obj instanceof String) {
                        str = (String) obj;
                    } else {
                        str = null;
                    }
                    Map<String, String> mapLJI = node.LJI();
                    if (mapLJI == null || (str2 = mapLJI.get("url")) == null) {
                        str2 = "";
                    }
                    if (str == null) {
                        iHashCode = 0;
                    } else {
                        iHashCode = str.hashCode();
                    }
                    C977210bQa c977210bQaRemove = c977170bQWLIZLLL.LIZLLL.remove(new C960090ayy(str2, iHashCode));
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("获取position=");
                    sb.append(i);
                    sb.append("的预渲染卡片，实际拿到的卡片的position:");
                    if (c977210bQaRemove == null) {
                        numValueOf = null;
                    } else {
                        numValueOf = Integer.valueOf(c977210bQaRemove.LIZIZ);
                    }
                    sb.append(numValueOf);
                    sb.append("，是否获取到:");
                    if (c977210bQaRemove == null) {
                        z = false;
                    }
                    sb.append(z);
                    sb.append("，预渲染池剩余卡片个数：");
                    sb.append(c977170bQWLIZLLL.LIZLLL.size());
                    C977300bQj.LIZ(StringBuilderCache.release(sb));
                    if (c977210bQaRemove != null) {
                        InterfaceC973870bLC interfaceC973870bLC2 = c977210bQaRemove.LIZLLL;
                        Map<String, Object> mapLIZIZ2 = c977210bQaRemove.LIZJ.LIZIZ();
                        if (mapLIZIZ2 != null) {
                            obj2 = mapLIZIZ2.get("card_rawdata");
                        } else {
                            obj2 = null;
                        }
                        if (obj2 instanceof String) {
                            str3 = (String) obj2;
                        } else {
                            str3 = null;
                        }
                        Map<String, Object> mapLIZIZ3 = node.LIZIZ();
                        if (mapLIZIZ3 != null) {
                            obj3 = mapLIZIZ3.get("card_rawdata");
                        } else {
                            obj3 = null;
                        }
                        if (obj3 instanceof String) {
                            str4 = (String) obj3;
                        } else {
                            str4 = null;
                        }
                        if (str3 != null) {
                            numValueOf2 = Integer.valueOf(str3.hashCode());
                        } else {
                            numValueOf2 = null;
                        }
                        if (str4 != null) {
                            numValueOf3 = Integer.valueOf(str4.hashCode());
                        } else {
                            numValueOf3 = null;
                        }
                        boolean zAreEqual = Intrinsics.areEqual(numValueOf2, numValueOf3);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("使用预渲染的卡片，data是否匹配：");
                        sb2.append(zAreEqual);
                        String msg = StringBuilderCache.release(sb2);
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        if (interfaceC973870bLC2 != null) {
                            return interfaceC973870bLC2;
                        }
                    }
                }
            }
        }
        PreloadAbility preloadAbilityLIZJ = LIZJ();
        if (preloadAbilityLIZJ == null) {
            return null;
        }
        return preloadAbilityLIZJ.LJFF(guessLikeContext, url);
    }
}
