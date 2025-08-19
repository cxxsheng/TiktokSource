package com.bytedance.android.gamecp.business.hybrid;

import O.O;
import X.AbstractC19652411nz;
import X.AbstractC2323601Fqd;
import X.C1884310z1e;
import X.C19548911To;
import X.C19613211hf;
import X.C19641711mG;
import X.C19641811mH;
import X.C19650711ni;
import X.C19651511nq;
import X.C19651811nt;
import X.C19652011nv;
import X.C19652211nx;
import X.C646030PFm;
import X.C936210aMS;
import X.InterfaceC19641011m9;
import X.InterfaceC19652111nw;
import X.InterfaceC19717211yR;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.anniex.ui.IAnnieXLifeCycle;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.hybrid.GameDetailHybridCardPool;
import com.bytedance.android.gamecp.common.monitor_v1.FMPMonitorTracker;
import com.bytedance.android.gamecp.common.setting.SettingKey;
import com.bytedance.android.gamecp.common.setting.config.GamePromoteIconLocation;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.gamecp.common.utils.UtilsKt;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.service.hybrid.IBrowserService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxView;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.concurrent.ThreadsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS132S1000000_39;
import kotlin.jvm.internal.ALambdaS564S0200000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONArray;

/* loaded from: classes35.dex */
public final class GameDetailHybridCardPool {
    public static boolean LIZ;
    public static final ConcurrentHashMap<String, WeakReference<View>> LIZIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, InterfaceC19652111nw> LIZJ = new ConcurrentHashMap<>();
    public static final List<String> LIZLLL = new ArrayList();
    public static final C19652011nv LJ = new InterfaceC19652111nw() { // from class: X.11nv
        @Override // X.InterfaceC19652111nw
        public final void LIZ(AbstractC19652411nz state, View view, String str) {
            Intrinsics.checkNotNullParameter(state, "state");
        }
    };
    public static final C19613211hf LJFF = new C19613211hf();
    public static boolean LJI;
    public static boolean LJII;

    public static void LJ(final String str) {
        InterfaceC19641011m9 interfaceC19641011m9;
        if (LJI) {
            return;
        }
        LJI = true;
        C19650711ni c19650711ni = C19650711ni.LIZ;
        if (c19650711ni.getValue().LIZ() && c19650711ni.getValue().LJ()) {
            GameCPLogger.LIZJ("GameDetailHybridCardPool", "initAnnieXAsync start");
            LJFF.getClass();
            FMPMonitorTracker.LJIIIZ(SystemClock.elapsedRealtime(), str, "custom_lynx_init_begin", "custom_lynx_init_duration", true);
            Application application = C936210aMS.LIZ;
            if (application != null && (interfaceC19641011m9 = (InterfaceC19641011m9) C646030PFm.LIZ(InterfaceC19641011m9.class)) != null) {
                interfaceC19641011m9.initAnnieX(application, new InterfaceC19717211yR() { // from class: X.11np
                    @Override // X.InterfaceC19717211yR
                    public final void LIZ(String msg, boolean z) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        C19613211hf c19613211hf = GameDetailHybridCardPool.LJFF;
                        String str2 = str;
                        c19613211hf.getClass();
                        if (str2 != null) {
                            FMPMonitorTracker.LJII(SystemClock.elapsedRealtime(), str2, "custom_lynx_init_begin");
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("initAnnieXAsync end ");
                        sb.append(z);
                        sb.append(' ');
                        sb.append(msg);
                        GameCPLogger.LIZJ("GameDetailHybridCardPool", StringBuilderCache.release(sb));
                    }
                });
                return;
            }
            return;
        }
        ThreadsKt.thread$default(false, false, null, null, 0, new ALambdaS132S1000000_39(str, 7), 31, null);
    }

    public static void LJFF(Context context, Map params) {
        Long lValueOf;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        if (LJII) {
            GameCPLogger.LIZJ("GameDetailHybridCardPool", "preInitAndLoadOnce failure, hasIntAndPreloadOnce");
            return;
        }
        LJII = true;
        C19641811mH value = C19641711mG.LIZ.getValue();
        if (value != null && (lValueOf = Long.valueOf(value.LIZLLL())) != null && lValueOf.longValue() > 0) {
            UtilityKotlinExtentionsKt.LJI(lValueOf.longValue(), false, false, new ALambdaS564S0200000_39(context, (Context) params, (Map<String, String>) 34));
        }
    }

    public static void LIZ(Context context, String str) {
        int iHashCode;
        String strRelease;
        LynxView lynxView;
        int iHashCode2;
        if (GameDetailLynxConfigProvider.LIZ()) {
            if (context != null) {
                iHashCode2 = context.hashCode();
            } else {
                iHashCode2 = 0;
            }
            strRelease = String.valueOf(iHashCode2);
        } else {
            StringBuilder sb = StringBuilderCache.get();
            if (context != null) {
                iHashCode = context.hashCode();
            } else {
                iHashCode = 0;
            }
            sb.append(iHashCode);
            sb.append('-');
            sb.append(str);
            strRelease = StringBuilderCache.release(sb);
        }
        ((ArrayList) LIZLLL).remove(strRelease);
        ConcurrentHashMap<String, WeakReference<View>> concurrentHashMap = LIZIZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, WeakReference<View>> entry : concurrentHashMap.entrySet()) {
            if (StringsKt__StringsJVMKt.startsWith$default(entry.getKey(), strRelease, false, 2, null)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            View view = (View) ((Reference) entry2.getValue()).get();
            if (view instanceof HybridCard) {
                ((HybridCard) view).release();
            } else if ((view instanceof AnnieXLynxView) && (lynxView = (LynxView) view) != null) {
                lynxView.destroy();
            }
            LIZIZ.remove(entry2.getKey());
        }
    }

    public static String LIZLLL(Context context, String str, String str2) {
        String queryParameter = Uri.parse(str2).getQueryParameter("url");
        if (queryParameter == null) {
            queryParameter = "";
        }
        if (TextUtils.isEmpty(queryParameter)) {
            return "";
        }
        Uri uri = Uri.parse(queryParameter);
        Integer numValueOf = null;
        if (GameDetailLynxConfigProvider.LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            if (context != null) {
                numValueOf = Integer.valueOf(context.hashCode());
            }
            sb.append(numValueOf);
            sb.append('-');
            sb.append(uri.buildUpon().clearQuery());
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        if (context != null) {
            numValueOf = Integer.valueOf(context.hashCode());
        }
        sb2.append(numValueOf);
        sb2.append('-');
        sb2.append(str);
        sb2.append('-');
        sb2.append(uri.buildUpon().clearQuery());
        return StringBuilderCache.release(sb2);
    }

    public static void LJIIIIZZ(Context context, String str, String str2, View view) {
        int iHashCode;
        String strRelease;
        LynxView lynxView;
        int iHashCode2;
        ViewGroup viewGroup;
        if (!((Boolean) GameDetailLynxConfigProvider.LIZIZ.getValue()).booleanValue() || view == null) {
            return;
        }
        ViewParent parent = view.getParent();
        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
        }
        if (GameDetailLynxConfigProvider.LIZ()) {
            if (context != null) {
                iHashCode2 = context.hashCode();
            } else {
                iHashCode2 = 0;
            }
            strRelease = String.valueOf(iHashCode2);
        } else {
            StringBuilder sb = StringBuilderCache.get();
            if (context != null) {
                iHashCode = context.hashCode();
            } else {
                iHashCode = 0;
            }
            sb.append(iHashCode);
            sb.append('-');
            sb.append(str);
            strRelease = StringBuilderCache.release(sb);
        }
        if (str2.length() != 0 && ((ArrayList) LIZLLL).contains(strRelease)) {
            LIZIZ.put(LIZLLL(context, str, str2), new WeakReference<>(view));
            return;
        }
        if (view instanceof HybridCard) {
            ((HybridCard) view).release();
        } else {
            if (!(view instanceof AnnieXLynxView) || (lynxView = (LynxView) view) == null) {
                return;
            }
            lynxView.destroy();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r18v0, types: [android.content.Context, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.util.List] */
    public static void LJI(final Context context, final String str, final String str2, final Map params) {
        String strRelease;
        boolean z;
        Object objCreateFailure;
        Object objCreateFailure2;
        ArrayList arrayListEmptyList;
        Object objCreateFailure3;
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(params, "params");
        if (context == 0) {
            return;
        }
        if (!((Boolean) GameDetailLynxConfigProvider.LIZIZ.getValue()).booleanValue()) {
            GameCPLogger.LIZJ("GameDetailHybridCardPool", "preload preLoadEnable = false, return");
            return;
        }
        LJI = true;
        if (GameDetailLynxConfigProvider.LIZ()) {
            strRelease = String.valueOf(context.hashCode());
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(context.hashCode());
            sb.append('-');
            sb.append(str);
            strRelease = StringBuilderCache.release(sb);
        }
        ArrayList arrayList = (ArrayList) LIZLLL;
        if (arrayList.contains(strRelease)) {
            C19613211hf c19613211hf = LJFF;
            c19613211hf.LIZ(str2, strRelease, true);
            c19613211hf.LIZIZ(str2, strRelease, true);
            return;
        }
        LJFF.LIZ(str2, strRelease, false);
        LIZ(context, "");
        arrayList.add(strRelease);
        if ((context instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) context) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.addObserver(new ByteXGenericLifecycleObserver() { // from class: X.11ns
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        onDestroy();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public final void onDestroy() {
                    GameDetailHybridCardPool.LIZ(context, "");
                }
            });
        }
        String str3 = (String) params.get("preload_lynx_card_ids");
        GameCPLogger.LIZJ("GameDetailHybridCardPool", "getPreLoadLynxUrls preload_lynx_card_ids = " + str3);
        if (str3 != null && str3.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            GameCPLogger.LIZJ("GameDetailHybridCardPool", "getPreLoadLynxUrls preload_lynx_card_ids isNullOrEmpty");
            try {
                C19651511nq value = C19651811nt.LIZ.getValue();
                if (value != null) {
                    objCreateFailure3 = value.LJ();
                } else {
                    objCreateFailure3 = null;
                }
                Result.m1866constructorimpl(objCreateFailure3);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.g.bu.hy.gam78", "gpre1lolyurl", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure3 = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure3);
            }
            if (Result.m1872isFailureimpl(objCreateFailure3)) {
                objCreateFailure3 = null;
            }
            ?? r5 = (List) objCreateFailure3;
            arrayListEmptyList = r5;
            if (r5 == 0) {
                arrayListEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
        } else {
            ArrayList arrayList2 = new ArrayList();
            try {
                objCreateFailure = (Map) new SettingKey<Map<String, String>>() { // from class: X.0Fpo
                    {
                        new HashMap();
                        new HashMap();
                    }
                }.getValue();
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.a.g.bu.hy.gam78", "gprecaridsma", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th2);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            Map mapEmptyMap = (Map) objCreateFailure;
            if (mapEmptyMap == null) {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            try {
                JSONArray jSONArray = new JSONArray(str3);
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    String strOptString = jSONArray.optString(i, "");
                    if (UtilsKt.LIZIZ(strOptString)) {
                        String str4 = (String) mapEmptyMap.get(strOptString);
                        if (str4 != null && UtilsKt.LIZIZ(str4)) {
                            arrayList2.add(str4);
                        } else {
                            GameCPLogger.LIZJ("GameDetailHybridCardPool", "getPreLoadLynxUrls not find id = " + strOptString);
                        }
                    }
                }
                objCreateFailure2 = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure2);
            } catch (Throwable th3) {
                CatcherTrace.reportThrowable(th3, "c.b.a.g.bu.hy.gam160", "gpre1lolyurl", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure2 = ResultKt.createFailure(th3);
                Result.m1866constructorimpl(objCreateFailure2);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure2);
            arrayListEmptyList = arrayList2;
            if (thM1869exceptionOrNullimpl != null) {
                GameCPLogger.LIZJ("GameDetailHybridCardPool", "convert error " + Log.getStackTraceString(thM1869exceptionOrNullimpl));
                arrayListEmptyList = arrayList2;
            }
        }
        C19650711ni c19650711ni = C19650711ni.LIZ;
        if (c19650711ni.getValue().LIZ() && c19650711ni.getValue().LIZJ()) {
            GameCPLogger.LIZJ("GameDetailHybridCardPool", "preload lynx async");
            final String str5 = strRelease;
            final ArrayList arrayList3 = arrayListEmptyList;
            ThreadsKt.thread$default(false, false, null, null, 0, new Function0<Unit>() { // from class: com.bytedance.android.gamecp.business.hybrid.GameDetailHybridCardPool$preLoad$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    Object objCreateFailure4;
                    try {
                        GameDetailHybridCardPool.LJII(arrayList3, context, str, params, str2, str5);
                        objCreateFailure4 = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure4);
                    } catch (Throwable th4) {
                        CatcherTrace.reportThrowable(th4, "c.b.a.g.bu.hy.GameDetailHybridCardPool$preLoad$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure4 = ResultKt.createFailure(th4);
                        Result.m1866constructorimpl(objCreateFailure4);
                    }
                    Throwable thM1869exceptionOrNullimpl2 = Result.m1869exceptionOrNullimpl(objCreateFailure4);
                    if (thM1869exceptionOrNullimpl2 != null) {
                        GameCPLogger.LIZJ("GameDetailHybridCardPool", O.C("preload lynx exception \n ", Log.getStackTraceString(thM1869exceptionOrNullimpl2)));
                    }
                    return Unit.INSTANCE;
                }
            }, 31, null);
            return;
        }
        GameCPLogger.LIZJ("GameDetailHybridCardPool", "preload lynx sync");
        LJII(arrayListEmptyList, context, str, params, str2, strRelease);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [T, com.bytedance.android.annie.api.card.HybridCard] */
    public static View LIZIZ(Context context, final String str, Map map, GamePromoteIconLocation gamePromoteIconLocation, final Function1 function1, final Function3 function3) {
        Map mapEmptyMap = map;
        Context baseContext = context;
        T tCreateAnnieXLynxView = 0;
        String location = null;
        if (baseContext == null || str.length() == 0) {
            return null;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (!(baseContext instanceof Activity) && (baseContext instanceof ContextWrapper)) {
            baseContext = ((ContextWrapper) baseContext).getBaseContext();
        }
        if (baseContext == null) {
            return null;
        }
        if (C19650711ni.LIZ.getValue().LIZ()) {
            Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
            if (((Boolean) GameDetailLynxConfigProvider.LJFF.getValue()).booleanValue()) {
                builderBuildUpon.appendQueryParameter("enable_code_cache", ProfileManager.VERSION);
            }
            if (((Boolean) GameDetailLynxConfigProvider.LJI.getValue()).booleanValue()) {
                builderBuildUpon.appendQueryParameter("enable_lynx_predecode", ProfileManager.VERSION);
            }
            String string = builderBuildUpon.build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            InterfaceC19641011m9 interfaceC19641011m9 = (InterfaceC19641011m9) C646030PFm.LIZ(InterfaceC19641011m9.class);
            if (interfaceC19641011m9 != 0) {
                if (mapEmptyMap == null) {
                    mapEmptyMap = MapsKt__MapsKt.emptyMap();
                }
                if (gamePromoteIconLocation != null) {
                    location = gamePromoteIconLocation.getLocation();
                }
                tCreateAnnieXLynxView = interfaceC19641011m9.createAnnieXLynxView(baseContext, string, mapEmptyMap, null, null, location, new Function1<Triple<? extends Boolean, ? extends String, ? extends Object>, Unit>() { // from class: com.bytedance.android.gamecp.business.hybrid.GameDetailHybridCardPool$createHybridCard$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Triple<? extends Boolean, ? extends String, ? extends Object> triple) {
                        Triple<? extends Boolean, ? extends String, ? extends Object> triple2 = triple;
                        Function1<Triple<Boolean, String, ? extends Object>, Unit> function12 = function1;
                        if (function12 != 0) {
                            function12.invoke(triple2);
                        }
                        return Unit.INSTANCE;
                    }
                }, new AbstractC2323601Fqd(function3, objectRef, str) { // from class: X.11o1
                    public final /* synthetic */ Function3<AbstractC19652411nz, View, String, Unit> a;
                    public final /* synthetic */ Ref.ObjectRef<View> b;

                    @Override // X.AbstractC2323601Fqd, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onLoadFailed(AnnieXLynxView annieXLynxView, String str2) {
                        IAnnieXLifeCycle.DefaultImpls.onLoadFailed(this, annieXLynxView, str2);
                        Function3<AbstractC19652411nz, View, String, Unit> function32 = this.a;
                        C19652511o0 c19652511o0 = C19652511o0.LIZ;
                        View view = this.b.element;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onLoadFail: ");
                        sb.append(str2);
                        function32.invoke(c19652511o0, view, StringBuilderCache.release(sb));
                    }

                    @Override // X.AbstractC2323601Fqd, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onLoadUriSuccess(Uri uri, AnnieXLynxView annieXLynxView) {
                        IAnnieXLifeCycle.DefaultImpls.onLoadUriSuccess(this, uri, annieXLynxView);
                        this.a.invoke(C19652211nx.LIZ, this.b.element, "onLoadSuccess");
                    }
                });
            }
            objectRef.element = tCreateAnnieXLynxView;
        } else {
            IBrowserService browserService = HostProxy.getHostService().getBrowserService();
            Uri uri = Uri.parse(str);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            ?? hybridCard = browserService.getHybridCard(baseContext, uri, new CommonLifecycle(function3, objectRef, str) { // from class: X.11ny
                public final /* synthetic */ Function3<AbstractC19652411nz, View, String, Unit> LIZ;
                public final /* synthetic */ Ref.ObjectRef<View> LIZIZ;

                @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                public final void onLoadSuccess(View view) {
                    this.LIZ.invoke(C19652211nx.LIZ, this.LIZIZ.element, "onLoadSuccess");
                }

                @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                public final void onLoadFail(View view, String str2, String str3) {
                    Function3<AbstractC19652411nz, View, String, Unit> function32 = this.LIZ;
                    C19652511o0 c19652511o0 = C19652511o0.LIZ;
                    View view2 = this.LIZIZ.element;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onLoadFail: ");
                    sb.append(str3);
                    function32.invoke(c19652511o0, view2, StringBuilderCache.release(sb));
                }
            });
            objectRef.element = hybridCard;
            if (hybridCard != 0) {
                if (mapEmptyMap == null) {
                    mapEmptyMap = MapsKt__MapsKt.emptyMap();
                }
                hybridCard.load(null, mapEmptyMap);
            }
        }
        LIZ = true;
        return (View) objectRef.element;
    }

    public static void LJII(List list, Context context, String str, Map map, String str2, String str3) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str4 = (String) it.next();
            if (str4 != null && str4.length() > 0) {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                String strLIZLLL = C19548911To.LIZLLL(str4, map);
                final String strLIZLLL2 = LIZLLL(context, str, str4);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("preload start hybridCardKey: ");
                sb.append(strLIZLLL2);
                GameCPLogger.LIZJ("GameDetailHybridCardPool", StringBuilderCache.release(sb));
                LIZJ.put(strLIZLLL2, LJ);
                View viewLIZIZ = LIZIZ(context, strLIZLLL, null, C1884310z1e.LIZIZ(str, str4), null, new Function3<AbstractC19652411nz, View, String, Unit>() { // from class: com.bytedance.android.gamecp.business.hybrid.GameDetailHybridCardPool$preloadLynxSync$1$2$hybridCard$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(AbstractC19652411nz abstractC19652411nz, View view, String str5) {
                        AbstractC19652411nz code = abstractC19652411nz;
                        View view2 = view;
                        String str6 = str5;
                        Intrinsics.checkNotNullParameter(code, "code");
                        InterfaceC19652111nw interfaceC19652111nwRemove = GameDetailHybridCardPool.LIZJ.remove(strLIZLLL2);
                        if (interfaceC19652111nwRemove != null) {
                            interfaceC19652111nwRemove.LIZ(code, view2, str6);
                        }
                        return Unit.INSTANCE;
                    }
                });
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("preLoad success, cost:");
                sb2.append(SystemClock.elapsedRealtime() - jElapsedRealtime);
                sb2.append(",hybridCardKey: ");
                sb2.append(strLIZLLL2);
                GameCPLogger.LIZJ("GameDetailHybridCardPool", StringBuilderCache.release(sb2));
                LIZIZ.put(strLIZLLL2, new WeakReference<>(viewLIZIZ));
            }
        }
        LJFF.LIZIZ(str2, str3, false);
    }

    public static View LIZJ(Context context, String str, String schema, final Map params, GamePromoteIconLocation gamePromoteIconLocation, Function1 function1, final Function3 afterLoad) {
        View view;
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(afterLoad, "afterLoad");
        String strLIZLLL = LIZLLL(context, str, schema);
        final int iHashCode = strLIZLLL.hashCode();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getHybridCard ");
        sb.append(iHashCode);
        sb.append(' ');
        sb.append(strLIZLLL);
        sb.append(' ');
        GameCPLogger.LIZJ("GameDetailHybridCardPool", StringBuilderCache.release(sb));
        final Function3<AbstractC19652411nz, View, String, Unit> function3 = new Function3<AbstractC19652411nz, View, String, Unit>() { // from class: com.bytedance.android.gamecp.business.hybrid.GameDetailHybridCardPool$getHybridCard$invokeAfterLoad$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(AbstractC19652411nz abstractC19652411nz, View view2, String str2) {
                AbstractC19652411nz code = abstractC19652411nz;
                View view3 = view2;
                String str3 = str2;
                Intrinsics.checkNotNullParameter(code, "code");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("getHybridCard ");
                sb2.append(iHashCode);
                sb2.append(" invokeAfterLoad ");
                sb2.append(code);
                GameCPLogger.LIZJ("GameDetailHybridCardPool", StringBuilderCache.release(sb2));
                if (Intrinsics.areEqual(code, C19652211nx.LIZ)) {
                    if (view3 instanceof HybridCard) {
                        ((HybridCard) view3).updateData(params);
                    } else {
                        InterfaceC19641011m9 interfaceC19641011m9 = (InterfaceC19641011m9) C646030PFm.LIZ(InterfaceC19641011m9.class);
                        if (interfaceC19641011m9 != null) {
                            interfaceC19641011m9.updateData(view3, params);
                        }
                    }
                }
                afterLoad.invoke(code, view3, str3);
                return Unit.INSTANCE;
            }
        };
        WeakReference<View> weakReferenceRemove = LIZIZ.remove(strLIZLLL);
        if (weakReferenceRemove != null && (view = weakReferenceRemove.get()) != null) {
            ConcurrentHashMap<String, InterfaceC19652111nw> concurrentHashMap = LIZJ;
            if (concurrentHashMap.containsKey(strLIZLLL)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("getHybridCard ");
                sb2.append(iHashCode);
                sb2.append(" from_cache_creating");
                GameCPLogger.LIZJ("GameDetailHybridCardPool", StringBuilderCache.release(sb2));
                concurrentHashMap.put(strLIZLLL, new InterfaceC19652111nw() { // from class: X.11nr
                    @Override // X.InterfaceC19652111nw
                    public final void LIZ(AbstractC19652411nz state, View view2, String str2) {
                        Intrinsics.checkNotNullParameter(state, "state");
                        function3.invoke(state, view2, str2);
                    }
                });
                return view;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("getHybridCard ");
            sb3.append(iHashCode);
            sb3.append(" from_cache");
            GameCPLogger.LIZJ("GameDetailHybridCardPool", StringBuilderCache.release(sb3));
            function3.invoke(C19652211nx.LIZ, view, "HybridCard from Cache");
            return view;
        }
        View viewLIZIZ = LIZIZ(context, schema, params, gamePromoteIconLocation, function1, afterLoad);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("getHybridCard ");
        sb4.append(iHashCode);
        sb4.append(" from_new_create");
        GameCPLogger.LIZJ("GameDetailHybridCardPool", StringBuilderCache.release(sb4));
        return viewLIZIZ;
    }
}
