package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IHomePizzaAbility;
import com.ss.android.ugc.aweme.homepage.channelguide.ChannelGuidePosition;
import com.ss.android.ugc.aweme.homepage.channelguide.ChannelGuideVerifyAb;
import com.ss.android.ugc.aweme.pizza_impl.component.PzComponent;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS560S0200000_35;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wc4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1791570wc4 {
    public static final C1791570wc4 LIZ = new C1791570wc4();
    public static final ConcurrentHashMap<C1110980euL, C1791580wc5> LIZIZ = new ConcurrentHashMap<>();

    public final void LIZ(C1110980euL config) {
        IHomePizzaAbility homePizzaAbility;
        InterfaceC1791130wbM engine;
        Intrinsics.checkNotNullParameter(config, "config");
        C1791580wc5 c1791580wc5 = LIZIZ.get(config);
        if (c1791580wc5 != null) {
            C1AS0 c1as0 = C1AS0.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onConsume, config:");
            sb.append(c1791580wc5.LIZ);
            c1as0.LIZLLL("ChannelGuideTask", StringBuilderCache.release(sb));
            InterfaceC1790950wb4 interfaceC1790950wb4 = c1791580wc5.LIZIZ;
            if (interfaceC1790950wb4 != null && (homePizzaAbility = EzHomePage.INSTANCE.getHomePizzaAbility()) != null && (engine = homePizzaAbility.getEngine()) != null) {
                engine.M7(interfaceC1790950wb4);
            }
        }
    }

    public final void LIZJ(C1110980euL config) {
        IHomePizzaAbility homePizzaAbility;
        InterfaceC1791130wbM engine;
        Intrinsics.checkNotNullParameter(config, "config");
        C1791580wc5 c1791580wc5 = LIZIZ.get(config);
        if (c1791580wc5 != null) {
            C1AS0 c1as0 = C1AS0.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onShow, config:");
            sb.append(c1791580wc5.LIZ);
            c1as0.LIZLLL("ChannelGuideTask", StringBuilderCache.release(sb));
            InterfaceC1790950wb4 interfaceC1790950wb4 = c1791580wc5.LIZIZ;
            if (interfaceC1790950wb4 != null && (homePizzaAbility = EzHomePage.INSTANCE.getHomePizzaAbility()) != null && (engine = homePizzaAbility.getEngine()) != null) {
                engine.ka(interfaceC1790950wb4);
            }
        }
    }

    public final void LIZIZ(C1110980euL config) {
        IHomePizzaAbility homePizzaAbility;
        InterfaceC1791130wbM engine;
        Intrinsics.checkNotNullParameter(config, "config");
        ConcurrentHashMap<C1110980euL, C1791580wc5> concurrentHashMap = LIZIZ;
        C1791580wc5 c1791580wc5 = concurrentHashMap.get(config);
        if (c1791580wc5 != null) {
            C1AS0 c1as0 = C1AS0.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onHide, config:");
            sb.append(c1791580wc5.LIZ);
            c1as0.LIZLLL("ChannelGuideTask", StringBuilderCache.release(sb));
            InterfaceC1790950wb4 interfaceC1790950wb4 = c1791580wc5.LIZIZ;
            if (interfaceC1790950wb4 != null && (homePizzaAbility = EzHomePage.INSTANCE.getHomePizzaAbility()) != null && (engine = homePizzaAbility.getEngine()) != null) {
                engine.z9(interfaceC1790950wb4);
            }
            c1791580wc5.LIZIZ = null;
        }
        concurrentHashMap.remove(config);
    }

    public final C2016007oJ LIZLLL(C1110980euL config) {
        InterfaceC1791130wbM engine;
        Intrinsics.checkNotNullParameter(config, "config");
        C1791580wc5 c1791580wc5 = new C1791580wc5(config);
        LIZIZ.put(config, c1791580wc5);
        if (!((Boolean) ChannelGuideVerifyAb.LIZ.getValue()).booleanValue()) {
            return new C2016007oJ(true, "ab not enable, do not verify");
        }
        if (c1791580wc5.LIZ.LIZJ == ChannelGuidePosition.OTHERS) {
            return new C2016007oJ(true, "not homepage channel position, do not verify");
        }
        C1AS0 c1as0 = C1AS0.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start verify, config:");
        sb.append(c1791580wc5.LIZ);
        c1as0.LIZLLL("ChannelGuideTask", StringBuilderCache.release(sb));
        C1110980euL c1110980euL = c1791580wc5.LIZ;
        String componentId = c1110980euL.LIZIZ;
        ChannelGuidePosition channelGuidePosition = c1110980euL.LIZJ;
        String str = c1110980euL.LIZLLL;
        IHomePizzaAbility homePizzaAbility = EzHomePage.INSTANCE.getHomePizzaAbility();
        if (homePizzaAbility != null && (engine = homePizzaAbility.getEngine()) != null) {
            List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{channelGuidePosition.getLoc(), str});
            ArrayList arrayList = new ArrayList();
            for (Object obj : listListOf) {
                if (StringExtKt.isNotNullOrEmpty((String) obj)) {
                    arrayList.add(obj);
                }
            }
            C1791160wbP c1791160wbP = new C1791160wbP();
            Intrinsics.checkNotNullParameter(componentId, "componentId");
            c1791160wbP.LIZ = componentId;
            c1791160wbP.LIZIZ = arrayList;
            c1791160wbP.LIZJ = true;
            c1791160wbP.LIZLLL = true;
            PzComponent pzComponentHd = engine.hd(c1791160wbP.LIZ());
            C1791600wc7 c1791600wc7LJI = engine.LJI(pzComponentHd);
            C1AS0 c1as02 = C1AS0.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("verify result:");
            sb2.append(c1791600wc7LJI);
            c1as02.LIZLLL("ChannelGuideTask", StringBuilderCache.release(sb2));
            if (c1791600wc7LJI.LIZLLL()) {
                new ALambdaS560S0200000_35(c1791580wc5, c1791600wc7LJI, 48);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("component verify failed, platform result:");
                sb3.append(c1791600wc7LJI);
                return new C2016007oJ(false, StringBuilderCache.release(sb3));
            }
            if (c1791600wc7LJI.LJ()) {
                c1791580wc5.LIZIZ = pzComponentHd;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("component verify success, platform result:");
                sb4.append(c1791600wc7LJI);
                return new C2016007oJ(true, StringBuilderCache.release(sb4));
            }
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("component verify failed, platform result:");
            sb5.append(c1791600wc7LJI);
            return new C2016007oJ(true, StringBuilderCache.release(sb5));
        }
        return new C2016007oJ(true, "engine is null");
    }
}
