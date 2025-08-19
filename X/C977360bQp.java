package X;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.locallife.aweme.groupon.guesslike.perf.ContainerAbilityType;
import com.bytedance.locallife.aweme.groupon.guesslike.perf.GuessLikePerfManager;
import com.bytedance.locallife.aweme.groupon.guesslike.perf.exp.LifeMallPreRenderExp;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2FeedMemoryDetailUploadExp;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2FeedMemoryUploadExp;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bQp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C977360bQp {
    public final C977190bQY LIZ;
    public final String LIZIZ;
    public final C977370bQq LIZJ;

    public final C976860bQ1 LIZ() {
        Object obj = ((LinkedHashMap) this.LIZJ.LIZJ).get(ContainerAbilityType.CACHE_RENDER);
        if (obj instanceof C976860bQ1) {
            return (C976860bQ1) obj;
        }
        return null;
    }

    public final void LIZIZ() {
        Iterator it = ((LinkedHashMap) this.LIZJ.LIZJ).values().iterator();
        while (it.hasNext()) {
            it.next().getClass();
        }
        C977190bQY c977190bQY = this.LIZ;
        c977190bQY.getClass();
        c977190bQY.LIZLLL.LIZLLL.remove(this.LIZIZ);
        ((LinkedHashMap) this.LIZJ.LIZJ).clear();
    }

    public C977360bQp(Context context, C977190bQY pagePerfAbility, String containerKey) {
        C1988107jo c1988107jo;
        int i;
        C991430bnW c991430bnW;
        InterfaceC985750beM interfaceC985750beM;
        C0USE c0use;
        C975810bOK c975810bOK;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pagePerfAbility, "pagePerfAbility");
        Intrinsics.checkNotNullParameter(containerKey, "containerKey");
        this.LIZ = pagePerfAbility;
        this.LIZIZ = containerKey;
        C977370bQq c977370bQq = new C977370bQq(pagePerfAbility.LIZ, pagePerfAbility.LIZIZ, pagePerfAbility.LIZLLL, containerKey);
        this.LIZJ = c977370bQq;
        if (!pagePerfAbility.LIZLLL.LIZLLL.containsKey(containerKey)) {
            pagePerfAbility.LIZLLL.LIZLLL.put(containerKey, this);
        }
        C0UPY c0upy = pagePerfAbility.LIZLLL.LJ;
        if (c0upy != null && c0upy.LIZ() == 1) {
            c977370bQq.LIZJ.put(ContainerAbilityType.LYNX_ASYNC_LOAD, new C977380bQr(c977370bQq));
        }
        C422801dv c422801dv = C422801dv.LIZ;
        String str = c977370bQq.LIZ;
        C1988107jo c1988107jo2 = null;
        pageType = null;
        pageType = null;
        NearbyPageType pageType = null;
        try {
            C422801dv.LIZ.getClass();
            Map<C423701e4, Object> map = C422801dv.LIZJ;
            if (map.containsKey(new C423701e4(str, "life_mall_cache_render_config"))) {
                Object obj = ((LinkedHashMap) map).get(new C423701e4(str, "life_mall_cache_render_config"));
                c975810bOK = (C975810bOK) (obj instanceof C975810bOK ? obj : null);
            } else {
                JsonElement jsonElementLIZ = C422801dv.LIZ(str, "life_mall_cache_render_config");
                if (jsonElementLIZ != null) {
                    Object objFromJson = C021T.LIZIZ().fromJson(jsonElementLIZ, new TypeToken<C975810bOK>() { // from class: X.0bQs
                    }.getType());
                    c975810bOK = (C975810bOK) (objFromJson instanceof C975810bOK ? objFromJson : null);
                } else {
                    c975810bOK = null;
                }
                map.put(new C423701e4(str, "life_mall_cache_render_config"), c975810bOK);
            }
            if (c975810bOK != null && c975810bOK.LIZIZ() == 1) {
                this.LIZJ.LIZJ.put(ContainerAbilityType.CACHE_RENDER, new C976860bQ1(c977370bQq, c975810bOK));
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.gue.per1.ca.cac21", "c", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                Ensure.ensureNotReachHere(thM1869exceptionOrNullimpl);
            } else {
                throw new KotlinNothingValueException();
            }
        }
        C977370bQq context2 = this.LIZJ;
        Intrinsics.checkNotNullParameter(context2, "context");
        C969100bDV<LifeMallPreRenderExp> c969100bDV = LifeMallPreRenderExp.LJIILIIL;
        String scene = context2.LIZ;
        Intrinsics.checkNotNullParameter(scene, "scene");
        LifeMallPreRenderExp lifeMallPreRenderExp = (LifeMallPreRenderExp) C969100bDV.LIZ(LifeMallPreRenderExp.LJIILIIL, scene);
        if (lifeMallPreRenderExp != null && lifeMallPreRenderExp.LJIIIZ) {
            this.LIZJ.LIZJ.put(ContainerAbilityType.SCROLL_PRERENDER, new C985740beL(context2, lifeMallPreRenderExp));
        }
        C977370bQq context3 = this.LIZJ;
        Intrinsics.checkNotNullParameter(context3, "context");
        C422801dv c422801dv2 = C422801dv.LIZ;
        String str2 = context3.LIZ;
        try {
            C422801dv.LIZ.getClass();
            Map<C423701e4, Object> map2 = C422801dv.LIZJ;
            if (map2.containsKey(new C423701e4(str2, "life_mall_jato_config"))) {
                Object obj2 = ((LinkedHashMap) map2).get(new C423701e4(str2, "life_mall_jato_config"));
                c0use = (C0USE) (obj2 instanceof C0USE ? obj2 : null);
            } else {
                JsonElement jsonElementLIZ2 = C422801dv.LIZ(str2, "life_mall_jato_config");
                if (jsonElementLIZ2 != null) {
                    Object objFromJson2 = C021T.LIZIZ().fromJson(jsonElementLIZ2, new TypeToken<C0USE>() { // from class: X.0bQt
                    }.getType());
                    c0use = (C0USE) (objFromJson2 instanceof C0USE ? objFromJson2 : null);
                } else {
                    c0use = null;
                }
                map2.put(new C423701e4(str2, "life_mall_jato_config"), c0use);
            }
            if (c0use != null && (c0use.LIZLLL() == 1 || c0use.LIZLLL() == 1)) {
                this.LIZJ.LIZJ.put(ContainerAbilityType.JATO, new C983280baN(context3, c0use));
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.lo.aw.groupon.gue.per1.jat5.jat6", "c", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure2 = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure2);
            Throwable thM1869exceptionOrNullimpl2 = Result.m1869exceptionOrNullimpl(objCreateFailure2);
            if (thM1869exceptionOrNullimpl2 != null) {
                Ensure.ensureNotReachHere(thM1869exceptionOrNullimpl2);
            } else {
                throw new KotlinNothingValueException();
            }
        }
        C977370bQq context4 = this.LIZJ;
        Intrinsics.checkNotNullParameter(context4, "context");
        String str3 = context4.LIZ;
        GuessLikePerfManager guessLikePerfManager = GuessLikePerfManager.LIZ;
        if (Intrinsics.areEqual(str3, GuessLikePerfManager.LIZIZ())) {
            C977220bQb c977220bQb = context4.LIZIZ;
            if (c977220bQb != null && (c991430bnW = c977220bQb.LJFF) != null && (interfaceC985750beM = c991430bnW.h) != null) {
                pageType = interfaceC985750beM.getPageType();
            }
            if (!NearbyC2FeedMemoryUploadExp.LIZ(pageType) && !NearbyC2FeedMemoryDetailUploadExp.LIZ(pageType)) {
                i = 0;
            } else {
                i = 1;
            }
            c1988107jo = new C1988107jo(i);
        } else {
            C422801dv c422801dv3 = C422801dv.LIZ;
            String str4 = context4.LIZ;
            try {
                C422801dv.LIZ.getClass();
                Map<C423701e4, Object> map3 = C422801dv.LIZJ;
                if (map3.containsKey(new C423701e4(str4, "life_mall_memory_config"))) {
                    Object obj3 = ((LinkedHashMap) map3).get(new C423701e4(str4, "life_mall_memory_config"));
                    c1988107jo = (C1988107jo) (obj3 instanceof C1988107jo ? obj3 : null);
                } else {
                    JsonElement jsonElementLIZ3 = C422801dv.LIZ(str4, "life_mall_memory_config");
                    if (jsonElementLIZ3 != null) {
                        Object objFromJson3 = C021T.LIZIZ().fromJson(jsonElementLIZ3, new TypeToken<C1988107jo>() { // from class: X.0bQu
                        }.getType());
                        c1988107jo2 = (C1988107jo) (objFromJson3 instanceof C1988107jo ? objFromJson3 : null);
                    }
                    map3.put(new C423701e4(str4, "life_mall_memory_config"), c1988107jo2);
                    c1988107jo = c1988107jo2;
                }
                if (c1988107jo == null) {
                    return;
                }
            } catch (Throwable th3) {
                CatcherTrace.reportThrowable(th3, "c.b.lo.aw.groupon.gue.per1.mem.saa7", "c", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure3 = ResultKt.createFailure(th3);
                Result.m1866constructorimpl(objCreateFailure3);
                Throwable thM1869exceptionOrNullimpl3 = Result.m1869exceptionOrNullimpl(objCreateFailure3);
                if (thM1869exceptionOrNullimpl3 != null) {
                    Ensure.ensureNotReachHere(thM1869exceptionOrNullimpl3);
                    return;
                }
                throw new KotlinNothingValueException();
            }
        }
        if (c1988107jo.LIZ() == 1) {
            this.LIZJ.LIZJ.put(ContainerAbilityType.MEMORY, new C985250bdY(context4, c1988107jo));
        }
    }
}
