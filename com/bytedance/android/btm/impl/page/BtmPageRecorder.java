package com.bytedance.android.btm.impl.page;

import X.C1F0A;
import X.C438700H2b;
import android.app.Activity;
import android.app.Dialog;
import android.view.View;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.btm.api.IGetFragmentListener;
import com.bytedance.android.btm.api.inner.ALogger;
import com.bytedance.android.btm.api.model.BtmIdNode;
import com.bytedance.android.btm.api.model.BtmItem;
import com.bytedance.android.btm.api.model.BtmPageInfo;
import com.bytedance.android.btm.api.util.BtmExtKt;
import com.bytedance.android.btm.impl.page.model.PageInfo;
import com.bytedance.android.btm.impl.page.model.PageInfoStack;
import com.bytedance.android.btm.impl.setting.BtmSetting;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.ALambdaS105S1000000_7;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class BtmPageRecorder {
    public static final String LIZ;
    public static final String LIZIZ;
    public static final String LIZJ;
    public static final ConcurrentHashMap<C438700H2b<? extends Object>, PageInfoStack> LIZLLL;
    public static final ConcurrentHashMap<C438700H2b<? extends Object>, C1F0A> LJ;
    public static boolean LJFF;
    public static final Lazy LJI;
    public static boolean LJII;
    public static final Lazy LJIIIIZZ;
    public static final Map<String, BtmPageInfo> LJIIIZ;
    public static final Map<String, BtmPageInfo> LJIIJ;
    public static final ConcurrentHashMap<C438700H2b<View>, C438700H2b<Fragment>> LJIIJJI;
    public static final Map<View, C438700H2b<Fragment>> LJIIL;
    public static final ConcurrentHashMap<C438700H2b<View>, C438700H2b<DialogFragment>> LJIILIIL;
    public static final ConcurrentHashMap<C438700H2b<View>, C438700H2b<Dialog>> LJIILJJIL;
    public static final List<C438700H2b<View>> LJIILL;
    public static final ConcurrentHashMap<String, BtmIdNode> LJIILLIIL;
    public static final Map<C438700H2b<Activity>, Boolean> LJIIZILJ;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BtmPageRecorder_");
        sb.append("putSourceBtm");
        LIZ = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("BtmPageRecorder_");
        sb2.append("findPageBySourceBtm");
        StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("BtmPageRecorder_");
        sb3.append("findPageByItem");
        LIZIZ = StringBuilderCache.release(sb3);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("BtmPageRecorder_");
        sb4.append("getPageInfo");
        LIZJ = StringBuilderCache.release(sb4);
        LIZLLL = new ConcurrentHashMap<>();
        LJ = new ConcurrentHashMap<>();
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(126));
        LJI = lazy;
        Lazy lazy2 = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(NitaOptAB.OPEN_ALL));
        LJIIIIZZ = lazy2;
        Map<String, BtmPageInfo> mapSynchronizedMap = Collections.synchronizedMap((BtmPageRecorder$btmIdPageRelatedInfoMap$2$1) lazy.getValue());
        Intrinsics.checkExpressionValueIsNotNull(mapSynchronizedMap, "Collections.synchronized…(btmIdPageRelatedInfoMap)");
        LJIIIZ = mapSynchronizedMap;
        Map<String, BtmPageInfo> mapSynchronizedMap2 = Collections.synchronizedMap((BtmPageRecorder$eventBtmIdPageRelatedInfoMap$2$1) lazy2.getValue());
        Intrinsics.checkExpressionValueIsNotNull(mapSynchronizedMap2, "Collections.synchronized…tBtmIdPageRelatedInfoMap)");
        LJIIJ = mapSynchronizedMap2;
        LJIIJJI = new ConcurrentHashMap<>();
        LJIIL = Collections.synchronizedMap(new WeakHashMap());
        LJIILIIL = new ConcurrentHashMap<>();
        LJIILJJIL = new ConcurrentHashMap<>();
        LJIILL = new ArrayList();
        LJIILLIIL = new ConcurrentHashMap<>();
        LJIIZILJ = new LinkedHashMap();
    }

    public static boolean LIZ(Object obj) {
        return LIZLLL.containsKey(new C438700H2b(obj));
    }

    public static BtmPageInfo LJ(String str) {
        if (str != null && str.length() != 0) {
            BtmPageInfo btmPageInfo = LJIIIZ.get(str);
            if (btmPageInfo == null) {
                return LJIIJ.get(str);
            }
            return btmPageInfo;
        }
        return null;
    }

    public static C1F0A LJFF(Object obj) {
        if (obj == null) {
            return null;
        }
        return LJ.get(new C438700H2b(obj));
    }

    public static PageInfoStack LJIIIIZZ(Object obj) {
        if (obj == null) {
            return null;
        }
        return LIZLLL.get(new C438700H2b(obj));
    }

    public static void LJIIIZ(Object obj) {
        ConcurrentHashMap<C438700H2b<? extends Object>, C1F0A> concurrentHashMap = LJ;
        if (concurrentHashMap.get(new C438700H2b(obj)) == null) {
            concurrentHashMap.put(new C438700H2b<>(obj), new C1F0A());
        }
    }

    public static Fragment LIZJ(View view) {
        if (BtmSetting.LIZLLL.LIZIZ().LIZLLL().LJJ() == 1) {
            C438700H2b<Fragment> c438700H2b = LJIIL.get(view);
            if (c438700H2b == null) {
                return null;
            }
            return c438700H2b.get();
        }
        C438700H2b<Fragment> c438700H2b2 = LJIIJJI.get(new C438700H2b(view));
        if (c438700H2b2 == null) {
            return null;
        }
        return c438700H2b2.get();
    }

    public static PageInfo LJII(Object obj) {
        PageInfo pageInfoCurrent = null;
        if (obj == null) {
            ALogger.INSTANCE.btmPage(LIZJ, false, AFLambdaS348S0000000_50.get$arr$(128));
            return null;
        }
        String name = obj.getClass().getName();
        PageInfoStack pageInfoStackLJIIIIZZ = LJIIIIZZ(obj);
        if (pageInfoStackLJIIIIZZ == null || (pageInfoCurrent = pageInfoStackLJIIIIZZ.current()) == null) {
            ALogger.INSTANCE.btmPage(LIZJ, false, new ALambdaS105S1000000_7(name, 11));
        }
        return pageInfoCurrent;
    }

    public static Set LIZLLL(Function1 function1) {
        HashSet hashSet = new HashSet();
        Map<String, BtmPageInfo> map = LJIIIZ;
        synchronized (map) {
            for (Map.Entry<String, BtmPageInfo> entry : map.entrySet()) {
                if (((Boolean) function1.invoke(entry.getValue())).booleanValue()) {
                    hashSet.add(entry.getKey());
                }
            }
        }
        if (BtmSetting.LIZLLL.LIZIZ().LIZLLL().LJI() == 1) {
            Map<String, BtmPageInfo> map2 = LJIIJ;
            synchronized (map2) {
                for (Map.Entry<String, BtmPageInfo> entry2 : map2.entrySet()) {
                    if (((Boolean) function1.invoke(entry2.getValue())).booleanValue()) {
                        hashSet.add(entry2.getKey());
                    }
                }
            }
        }
        return hashSet;
    }

    public static Object LJI(PageInfo pageInfo) {
        for (Map.Entry<C438700H2b<? extends Object>, PageInfoStack> entry : LIZLLL.entrySet()) {
            Iterator<PageInfo> it = entry.getValue().all().iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(it.next().getPageId(), pageInfo.getPageId())) {
                    return entry.getKey().get();
                }
            }
        }
        return null;
    }

    public static Object LIZIZ(BtmItem btmItem) {
        ALogger aLogger = ALogger.INSTANCE;
        String str = LIZIZ;
        aLogger.btmPage(str, false, new ALambdaS881S0100000_50(btmItem, 44));
        String str2 = BtmPageFinder.LIZ;
        Object objLIZ = BtmPageFinder.LIZ(btmItem.getPageFinder());
        if (objLIZ != null) {
            aLogger.btmPage(str, false, new ALambdaS105S1000000_7(objLIZ.getClass().getName(), 8));
            return objLIZ;
        }
        String name = null;
        if (btmItem.getViewPager() != null) {
            ViewPager viewPager = btmItem.getViewPager();
            if (viewPager == null) {
                Intrinsics.throwNpe();
            }
            Object fragment = BtmExtKt.getFragment(viewPager, btmItem.getCurPosition());
            if (fragment != null) {
                name = fragment.getClass().getName();
            }
            aLogger.btmPage(str, false, new ALambdaS105S1000000_7(name, 9));
            return fragment;
        }
        if (btmItem.getGetFragmentListener() == null || btmItem.getFragmentManager() == null) {
            return null;
        }
        IGetFragmentListener getFragmentListener = btmItem.getGetFragmentListener();
        if (getFragmentListener == null) {
            Intrinsics.throwNpe();
        }
        FragmentManager fragmentManager = btmItem.getFragmentManager();
        if (fragmentManager == null) {
            Intrinsics.throwNpe();
        }
        Fragment fragment2 = getFragmentListener.getFragment(fragmentManager, btmItem.getCurPosition());
        if (fragment2 != null) {
            name = fragment2.getClass().getName();
        }
        aLogger.btmPage(str, false, new ALambdaS105S1000000_7(name, 10));
        return fragment2;
    }

    public static PageInfoStack LJIIJ(Object obj, boolean z) {
        ConcurrentHashMap<C438700H2b<? extends Object>, PageInfoStack> concurrentHashMap = LIZLLL;
        PageInfoStack pageInfoStack = concurrentHashMap.get(new C438700H2b(obj));
        if (pageInfoStack == null) {
            PageInfoStack.Companion.getClass();
            PageInfoStack pageInfoStack2 = new PageInfoStack();
            pageInfoStack2.setContainer(z);
            concurrentHashMap.put(new C438700H2b<>(obj), pageInfoStack2);
            return pageInfoStack2;
        }
        return pageInfoStack;
    }

    public static void LJIILIIL(String str, PageInfo pageInfo, BtmItem btmItem) {
        LJIILJJIL(pageInfo, str, !btmItem.getEnterPage());
        if (btmItem.getEnterPage() && (BtmSetting.LIZLLL.LIZIZ().LIZJ().LJJIJIIJI() & 1) != 0) {
            BtmIdNode btmIdNode = new BtmIdNode(null, null, null);
            btmIdNode.setBtmShowId(pageInfo.getPageShowId());
            btmIdNode.setBtmId(str);
            pageInfo.setLatestBtmIdNode(btmIdNode);
        }
    }

    public static void LJIILJJIL(PageInfo pageInfo, String str, boolean z) {
        String pageShowId = pageInfo.getPageShowId();
        String pageBtm = pageInfo.getPageBtm();
        if (pageBtm == null) {
            pageBtm = "";
        }
        BtmPageInfo btmPageInfo = new BtmPageInfo(pageShowId, pageBtm, pageInfo.getPageId(), pageInfo.getInstanceId(), pageInfo.getLastPageShowId(), false, 1, null, null);
        if (z && BtmSetting.LIZLLL.LIZIZ().LIZLLL().LJI() == 1) {
            LJIIJ.put(str, btmPageInfo);
        } else {
            LJIIIZ.put(str, btmPageInfo);
        }
    }

    public static void LJIIJJI(final String str, boolean z, boolean z2, final String str2, final int i, Object obj) {
        PageInfo pageInfoCurrent;
        final String name = obj.getClass().getName();
        ALogger.INSTANCE.btmPage(LIZ, false, new Function0<JSONObject>() { // from class: com.bytedance.android.btm.impl.page.BtmPageRecorder$putSourceBtm$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ JSONObject invoke() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("page", name);
                jSONObject.put("sourceBtm", str);
                jSONObject.put("step", i);
                jSONObject.put("sourcePageId", str2);
                return jSONObject;
            }
        });
        PageInfoStack pageInfoStackLJIIIIZZ = LJIIIIZZ(obj);
        if (pageInfoStackLJIIIIZZ != null && (pageInfoCurrent = pageInfoStackLJIIIIZZ.current()) != null) {
            pageInfoCurrent.putSourceBtm(str, i, str2, z, z2);
        }
    }
}
