package com.bytedance.android.ec.hybrid.card.service;

import X.C592360N5b;
import X.C592370N5c;
import X.C593860NAv;
import X.C593880NAx;
import X.C593890NAy;
import X.C593900NAz;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.net.Uri;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.anniex.api.AnnieXApiKt;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.ECHybridExtensionsKt;
import com.bytedance.android.ec.hybrid.anniex.ECLynxAnnieXCompat;
import com.bytedance.android.ec.hybrid.anniex.ECLynxAnnieXExperiment;
import com.bytedance.android.ec.hybrid.card.cache.view.CreateKitViewCacheParams;
import com.bytedance.android.ec.hybrid.card.service.ECLynxAnnieXService;
import com.bytedance.android.ec.hybrid.card.util.ECLynxBuildUtilKt;
import com.bytedance.android.ec.hybrid.card.util.ECLynxCardPerfSession;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostABService;
import com.bytedance.android.ec.hybrid.monitor.ECHybridMonitorUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECLynxAnnieXService {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(50));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(49));
    public static final Object LIZJ = new Object();
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(52));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(51));
    public static final Map<String, CopyOnWriteArraySet<Integer>> LJFF = new LinkedHashMap();
    public static final Object LJI = new Object();

    public static boolean LIZJ() {
        Lazy lazy = ECLynxAnnieXCompat.LIZ;
        AnnieX.INSTANCE.getClass();
        return AnnieX.LIZLLL();
    }

    public static HashMap LJFF() {
        return (HashMap) LIZLLL.getValue();
    }

    public static boolean LIZLLL() {
        if (ECLynxAnnieXExperiment.LJ().LIZ && ECLynxAnnieXExperiment.LJ().LJIIJJI) {
            return true;
        }
        return false;
    }

    public static boolean LJ() {
        if (ECLynxAnnieXExperiment.LJ().LIZ && ECLynxAnnieXExperiment.LJ().LJIIL) {
            return true;
        }
        return false;
    }

    public static void LIZ() {
        synchronized (LJI) {
            for (Map.Entry entry : LJFF().entrySet()) {
                Iterator it = ((Iterable) entry.getValue()).iterator();
                while (it.hasNext()) {
                    String strLJIIJ = LJIIJ((String) entry.getKey(), (String) it.next());
                    ECLynxAnnieXCompat.LIZIZ(strLJIIJ);
                    ECLynxAnnieXCompat.LIZJ(strLJIIJ);
                }
            }
            LJFF().clear();
            ((Set) LJ.getValue()).add("xtab_homepage");
        }
    }

    public static void LIZIZ(String str) {
        Object objRemove;
        synchronized (LIZJ) {
            objRemove = ((HashMap) LIZ.getValue()).remove(str);
        }
        List list = (List) objRemove;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String strLJIIJ = LJIIJ(str, (String) it.next());
                ECLynxAnnieXCompat.LIZIZ(strLJIIJ);
                ECLynxAnnieXCompat.LIZJ(strLJIIJ);
            }
            list.clear();
        }
    }

    public static Pair LJII(CreateKitViewCacheParams params) {
        ECLynxCardPerfSession eCLynxCardPerfSession;
        boolean z;
        C592360N5b c592360N5bLIZIZ;
        List<String> listLIZJ;
        C592360N5b c592360N5bLIZIZ2;
        Intrinsics.checkNotNullParameter(params, "params");
        ECHybridMonitorUtil eCHybridMonitorUtil = ECHybridMonitorUtil.INSTANCE;
        String str = params.LIZIZ;
        String str2 = params.LJIIIIZZ;
        eCHybridMonitorUtil.getClass();
        ECHybridMonitorUtil.LIZIZ(-1, 0, "create", str, str2);
        try {
            Lazy lazy = ECLynxAnnieXCompat.LIZ;
            ECLynxAnnieXCompat.LJFF(params.LIZ);
            C593900NAz c593900NAz = new C593900NAz();
            c593900NAz.LIZLLL = Long.valueOf(System.currentTimeMillis());
            IHybridHostABService iHybridHostABServiceAbService = ECHybrid.INSTANCE.abService();
            if (iHybridHostABServiceAbService != null && iHybridHostABServiceAbService.LJIILIIL() == 1 && params.LJII) {
                eCLynxCardPerfSession = new ECLynxCardPerfSession();
            } else {
                eCLynxCardPerfSession = null;
            }
            Uri uriLJFF = Uri.parse(params.LIZIZ);
            Intrinsics.checkNotNullExpressionValue(uriLJFF, "parse(...)");
            String str3 = params.LJIIIIZZ;
            String str4 = params.LJIIIZ;
            if (str3 != null && str4 != null && (c592360N5bLIZIZ2 = ECLynxBuildUtilKt.LIZIZ()) != null && c592360N5bLIZIZ2.LIZ()) {
                uriLJFF = C593860NAv.LJFF(uriLJFF, new C592370N5c(str4));
            }
            String string = uriLJFF.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            boolean zLIZIZ = C593860NAv.LIZIZ(uriLJFF);
            String str5 = params.LJIIIIZZ;
            if (str5 != null && (c592360N5bLIZIZ = ECLynxBuildUtilKt.LIZIZ()) != null && (listLIZJ = c592360N5bLIZIZ.LIZJ()) != null && listLIZJ.contains(str5)) {
                z = true;
            } else {
                z = false;
            }
            AnnieXLynxModel annieXLynxModelLJIILL = ECLynxAnnieXCompat.LJIILL(uriLJFF, new C593880NAx(params.LIZ, params.LIZJ, params.LIZLLL, zLIZIZ, z, C593860NAv.LIZJ(uriLJFF), params.LJ, C593860NAv.LIZLLL(uriLJFF)), new C593890NAy(params.LIZJ, string, c593900NAz, eCLynxCardPerfSession, params.LJI, params.LJIIIZ));
            AnnieXLynxView annieXLynxViewCreateLynxView = AnnieXApiKt.createLynxView(AnnieX.INSTANCE, params.LIZ, annieXLynxModelLJIILL);
            ECHybridMonitorUtil.LIZIZ(1, 0, "create", params.LIZIZ, params.LJIIIIZZ);
            return new Pair(annieXLynxModelLJIILL, annieXLynxViewCreateLynxView);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.hy.car.se.ecl10", "pre1c", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            ECHybridMonitorUtil eCHybridMonitorUtil2 = ECHybridMonitorUtil.INSTANCE;
            String str6 = params.LIZIZ;
            String str7 = params.LJIIIIZZ;
            eCHybridMonitorUtil2.getClass();
            ECHybridMonitorUtil.LIZIZ(0, 2, "create", str6, str7);
            return null;
        }
    }

    public static String LJIIJ(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('_');
        sb.append(str2);
        return StringBuilderCache.release(sb);
    }

    public static String LJI(Context context, String str) {
        Integer numValueOf;
        Activity activityFindActivity = ECHybridExtensionsKt.findActivity(context);
        if (activityFindActivity != null) {
            numValueOf = Integer.valueOf(activityFindActivity.hashCode());
        } else {
            numValueOf = null;
        }
        String strValueOf = String.valueOf(numValueOf);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strValueOf);
        sb.append('_');
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public static String LJIIIZ(String str, String str2, String str3) {
        if (str3 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append('_');
            sb.append(str2);
            sb.append('_');
            sb.append(str3);
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append('_');
        sb2.append(str2);
        return StringBuilderCache.release(sb2);
    }

    public static void LJIIIIZZ(Context context, String pageName, Pair pair) {
        C593890NAy c593890NAy;
        CopyOnWriteArraySet copyOnWriteArraySet;
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(pair, "pair");
        final String strLJI = LJI(context, pageName);
        String schema = LJIIJ(strLJI, ((AnnieXLynxModel) pair.getFirst()).getUrl());
        synchronized (LIZJ) {
            Lazy lazy = LIZ;
            if (!((HashMap) lazy.getValue()).containsKey(strLJI)) {
                ((HashMap) lazy.getValue()).put(strLJI, new ArrayList());
                ComponentCallbacks2 componentCallbacks2FindActivity = ECHybridExtensionsKt.findActivity(context);
                if ((componentCallbacks2FindActivity instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) componentCallbacks2FindActivity) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
                    lifecycle.addObserver(new ByteXGenericLifecycleObserver(strLJI) { // from class: X.0NB1
                        public final String a;

                        @Override // androidx.lifecycle.LifecycleEventObserver
                        public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                            if (event == Lifecycle.Event.ON_DESTROY) {
                                clear();
                            }
                        }

                        @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                        public final void clear() {
                            Lazy lazy2 = ECLynxAnnieXService.LIZ;
                            ECLynxAnnieXService.LIZIZ(this.a);
                        }

                        {
                            Intrinsics.checkNotNullParameter(strLJI, "pageKey");
                            this.a = strLJI;
                        }
                    });
                }
            }
            List list = (List) ((HashMap) lazy.getValue()).get(strLJI);
            if (list != null) {
                list.add(((AnnieXLynxModel) pair.getFirst()).getUrl());
            }
            Lazy lazy2 = ECLynxAnnieXCompat.LIZ;
            ECLynxAnnieXCompat.LJIIZILJ((AnnieXLynxModel) pair.getFirst(), schema);
            AnnieXLynxView lynxView = (AnnieXLynxView) pair.getSecond();
            Intrinsics.checkNotNullParameter(schema, "schema");
            Intrinsics.checkNotNullParameter(lynxView, "lynxView");
            AnnieXApiKt.LIZIZ(AnnieX.INSTANCE, "annie_ecommerce", schema, lynxView);
            Lazy lazy3 = LIZIZ;
            if (!((HashMap) lazy3.getValue()).containsKey(pageName)) {
                ((HashMap) lazy3.getValue()).put(pageName, new CopyOnWriteArraySet());
            }
            Object obj = ((AnnieXLynxModel) pair.getFirst()).LJ;
            if ((obj instanceof C593890NAy) && (c593890NAy = (C593890NAy) obj) != null && (copyOnWriteArraySet = (CopyOnWriteArraySet) ((HashMap) lazy3.getValue()).get(pageName)) != null) {
                copyOnWriteArraySet.add(Integer.valueOf(c593890NAy.LJ));
            }
        }
    }
}
