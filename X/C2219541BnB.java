package X;

import O.O;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.shopping.api.ligo.api.ILigoComponentHandler;
import com.bytedance.android.shopping.api.ligo.api.ILigoContainerAbility;
import com.bytedance.android.shopping.api.ligo.api.ILigoContext;
import com.bytedance.android.shopping.api.ligo.api.event.ILigoEventListener;
import com.bytedance.android.shopping.api.ligo.api.event.LigoEvent;
import com.bytedance.android.shopping.api.ligo.api.property.GlobalPropertyHolder;
import com.bytedance.android.shopping.api.ligo.api.property.IGlobalPropertyChangeListener;
import com.bytedance.android.shopping.api.ligo.api.property.IGlobalPropertyProvider;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt___MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BnB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2219541BnB<T extends ILigoContainerAbility> implements ILigoContext<T> {
    public final T LIZ;
    public final CopyOnWriteArrayList<ILigoEventListener> LIZIZ;
    public final Map<String, Pair<ViewGroup, View>> LIZJ;
    public Function1<? super List<String>, Unit> LIZLLL;
    public Function1<? super List<String>, Unit> LJ;
    public final Map<String, GlobalPropertyHolder<?>> LJFF;
    public final C2219551BnC LJI;

    @Override // com.bytedance.android.shopping.api.ligo.api.ILigoContext
    public final ILigoComponentHandler<T> createHandler() {
        final T t2 = this.LIZ;
        return (ILigoComponentHandler<T>) new ILigoComponentHandler<T>(this, t2) { // from class: X.1BnA
            public final C2219541BnB<T> LIZ;
            public final T LIZIZ;

            @Override // com.bytedance.android.shopping.api.ligo.api.ILigoComponentHandler
            public final T getAbility() {
                return this.LIZIZ;
            }

            @Override // com.bytedance.android.shopping.api.ligo.api.ILigoComponentHandler
            public final void addEventListener(ILigoEventListener listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                this.LIZ.addEventListener(listener);
            }

            @Override // com.bytedance.android.shopping.api.ligo.api.ILigoComponentHandler
            public final <T> T getGlobalProperty(String key) {
                Intrinsics.checkNotNullParameter(key, "key");
                return (T) this.LIZ.getGlobalProperty(key);
            }

            @Override // com.bytedance.android.shopping.api.ligo.api.ILigoComponentHandler
            public final void removeEventListener(ILigoEventListener listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                this.LIZ.removeEventListener(listener);
            }

            @Override // com.bytedance.android.shopping.api.ligo.api.ILigoComponentHandler
            public final boolean requestLoadLigoBatch(Map<String, ? extends View> tokenMap) {
                Intrinsics.checkNotNullParameter(tokenMap, "tokenMap");
                return this.LIZ.loadLigoBatch(tokenMap);
            }

            @Override // com.bytedance.android.shopping.api.ligo.api.ILigoComponentHandler
            public final View requestUnloadLigo(String token) {
                Intrinsics.checkNotNullParameter(token, "token");
                return this.LIZ.unloadLigo(token);
            }

            @Override // com.bytedance.android.shopping.api.ligo.api.ILigoComponentHandler
            public final List<View> requestUnloadLigoBatch(List<String> tokenList) {
                Intrinsics.checkNotNullParameter(tokenList, "tokenList");
                return this.LIZ.unloadLigoBatch(tokenList);
            }

            @Override // com.bytedance.android.shopping.api.ligo.api.ILigoComponentHandler
            public final void sendEvent(LigoEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                this.LIZ.sendEvent(event);
            }

            {
                Intrinsics.checkNotNullParameter(this, "ligoContext");
                Intrinsics.checkNotNullParameter(t2, "ability");
                this.LIZ = this;
                this.LIZIZ = t2;
            }

            @Override // com.bytedance.android.shopping.api.ligo.api.ILigoComponentHandler
            public final boolean requestLoadLigo(String token, View view) {
                Intrinsics.checkNotNullParameter(token, "token");
                Intrinsics.checkNotNullParameter(view, "view");
                return this.LIZ.loadLigo(token, view);
            }

            @Override // com.bytedance.android.shopping.api.ligo.api.ILigoComponentHandler
            public final <T> void putGlobalProperty(String key, T t3, String bizName) {
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(bizName, "bizName");
                this.LIZ.putGlobalProperty(key, (String) t3, bizName);
            }

            @Override // com.bytedance.android.shopping.api.ligo.api.ILigoComponentHandler
            public final <T> void addGlobalPropertyChangeListener(String key, IGlobalPropertyChangeListener<T> listener, String bizName) {
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(listener, "listener");
                Intrinsics.checkNotNullParameter(bizName, "bizName");
                ILigoContext.DefaultImpls.addGlobalPropertyChangeListener$default(this.LIZ, key, listener, bizName, false, 8, null);
            }

            @Override // com.bytedance.android.shopping.api.ligo.api.ILigoComponentHandler
            public final <T> void putGlobalProperty(String key, IGlobalPropertyProvider<T> provider, String bizName) {
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(provider, "provider");
                Intrinsics.checkNotNullParameter(bizName, "bizName");
                this.LIZ.putGlobalProperty(key, (IGlobalPropertyProvider) provider, bizName);
            }
        };
    }

    @Override // com.bytedance.android.shopping.api.ligo.api.ILigoContext
    public final Map<String, GlobalPropertyHolder<?>> getGlobalProperties() {
        if (!ECAppInfoService.INSTANCE.isDebugOrLocalTest()) {
            return null;
        }
        return this.LJFF;
    }

    @Override // com.bytedance.android.shopping.api.ligo.api.ILigoContext
    public final void setLoadLigoBatchListener(Function1<? super List<String>, Unit> function) {
        Intrinsics.checkNotNullParameter(function, "function");
        this.LIZLLL = function;
    }

    @Override // com.bytedance.android.shopping.api.ligo.api.ILigoContext
    public final void setUnloadLigoBatchListener(Function1<? super List<String>, Unit> function) {
        Intrinsics.checkNotNullParameter(function, "function");
        this.LJ = function;
    }

    public final <T> void LIZ(String str) {
        if (!this.LJFF.containsKey(str)) {
            this.LJFF.put(str, new GlobalPropertyHolder<>());
        }
    }

    @Override // com.bytedance.android.shopping.api.ligo.api.ILigoContext
    public final synchronized void addEventListener(ILigoEventListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!this.LIZIZ.contains(listener)) {
            this.LIZIZ.add(listener);
        }
    }

    @Override // com.bytedance.android.shopping.api.ligo.api.ILigoContext
    public final <T> T getGlobalProperty(String key) {
        T t2;
        Intrinsics.checkNotNullParameter(key, "key");
        GlobalPropertyHolder globalPropertyHolder = (GlobalPropertyHolder) ((LinkedHashMap) this.LJFF).get(key);
        if (globalPropertyHolder == null || (t2 = (T) globalPropertyHolder.getValue()) == null) {
            return null;
        }
        return t2;
    }

    @Override // com.bytedance.android.shopping.api.ligo.api.ILigoContext
    public final synchronized void removeEventListener(ILigoEventListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.LIZIZ.contains(listener)) {
            this.LIZIZ.remove(listener);
        }
    }

    public C2219541BnB(T ability) {
        Intrinsics.checkNotNullParameter(ability, "ability");
        this.LIZ = ability;
        CopyOnWriteArrayList<ILigoEventListener> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        this.LIZIZ = copyOnWriteArrayList;
        this.LIZJ = new LinkedHashMap();
        this.LJFF = new LinkedHashMap();
        C2219551BnC c2219551BnC = new C2219551BnC();
        copyOnWriteArrayList.add(c2219551BnC);
        this.LJI = c2219551BnC;
    }

    public final void LIZIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("LigoContext");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("removeGlobalProperty: key=");
        sb.append(key);
        eCLoggerTag.d(StringBuilderCache.release(sb));
        if (this.LJFF.containsKey(key)) {
            this.LJFF.remove(key);
        }
    }

    @Override // com.bytedance.android.shopping.api.ligo.api.ILigoContext
    public final List<View> unloadLigoBatch(List<String> tokenList) {
        Intrinsics.checkNotNullParameter(tokenList, "tokenList");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = tokenList.iterator();
        while (it.hasNext()) {
            arrayList.add(unloadLigo((String) it.next()));
        }
        Function1<? super List<String>, Unit> function1 = this.LJ;
        if (function1 != null) {
            function1.invoke(tokenList);
        }
        return arrayList;
    }

    @Override // com.bytedance.android.shopping.api.ligo.api.ILigoContext
    public final boolean loadLigoBatch(Map<String, ? extends View> tokenMap) {
        Intrinsics.checkNotNullParameter(tokenMap, "tokenMap");
        boolean z = true;
        for (Map.Entry<String, ? extends View> entry : tokenMap.entrySet()) {
            if (!loadLigo(entry.getKey(), entry.getValue())) {
                z = false;
            }
        }
        Function1<? super List<String>, Unit> function1 = this.LIZLLL;
        if (function1 != null) {
            List list = MapsKt___MapsKt.toList(tokenMap);
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((Pair) it.next()).getFirst());
            }
            function1.invoke(arrayList);
        }
        return z;
    }

    @Override // com.bytedance.android.shopping.api.ligo.api.ILigoContext
    public final void sendEvent(LigoEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        ECLogService.INSTANCE.tag("LigoContext").i(O.C("send event: ", event.getEventName()));
        Iterator it = CollectionsKt___CollectionsKt.toMutableList((Collection) this.LIZIZ).iterator();
        while (it.hasNext()) {
            try {
                ((ILigoEventListener) it.next()).onEvent(event);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.lig.con5.lig24", "sene", "java/lang/Exception", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0053  */
    @Override // com.bytedance.android.shopping.api.ligo.api.ILigoContext
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View unloadLigo(java.lang.String r5) {
        /*
            r4 = this;
            java.lang.String r0 = "token"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            com.bytedance.android.ec.sdk.log.ECLogService r1 = com.bytedance.android.ec.sdk.log.ECLogService.INSTANCE
            java.lang.String r0 = "LigoContext"
            com.bytedance.android.ec.sdk.log.ECLogService$ECLogger r2 = r1.tag(r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "unloadLigo: token="
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.d(r0)
            java.util.Map<java.lang.String, kotlin.Pair<android.view.ViewGroup, android.view.View>> r0 = r4.LIZJ
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            java.lang.Object r0 = r0.get(r5)
            kotlin.Pair r0 = (kotlin.Pair) r0
            r3 = 0
            if (r0 == 0) goto L5a
            java.lang.Object r2 = r0.getFirst()
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2
            if (r2 == 0) goto L5a
            java.util.Map<java.lang.String, kotlin.Pair<android.view.ViewGroup, android.view.View>> r0 = r4.LIZJ
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            java.lang.Object r0 = r0.get(r5)
            kotlin.Pair r0 = (kotlin.Pair) r0
            if (r0 == 0) goto L57
            java.lang.Object r1 = r0.getSecond()
            android.view.View r1 = (android.view.View) r1
            if (r1 == 0) goto L58
            android.view.ViewParent r0 = r1.getParent()
        L4d:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 == 0) goto L5a
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(r2, r1)
            return r1
        L57:
            r1 = r3
        L58:
            r0 = r3
            goto L4d
        L5a:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2219541BnB.unloadLigo(java.lang.String):android.view.View");
    }

    @Override // com.bytedance.android.shopping.api.ligo.api.ILigoContext
    public final void registerHybridEvent(String eventName, String str) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        C2219551BnC c2219551BnC = this.LJI;
        c2219551BnC.getClass();
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("LigoContext");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("service ");
        sb.append(str);
        sb.append(" register event ");
        sb.append(eventName);
        eCLoggerTag.i(StringBuilderCache.release(sb));
        c2219551BnC.a.add(eventName);
    }

    @Override // com.bytedance.android.shopping.api.ligo.api.ILigoContext
    public final boolean loadLigo(String token, View view) {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(view, "view");
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("LigoContext");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadLigo: token=");
        sb.append(token);
        sb.append(", view=");
        sb.append(view);
        eCLoggerTag.d(StringBuilderCache.release(sb));
        ViewParent parent = view.getParent();
        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
        }
        Pair pair = (Pair) ((LinkedHashMap) this.LIZJ).get(token);
        if (pair != null) {
            ((ViewGroup) pair.getFirst()).addView(view);
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.shopping.api.ligo.api.ILigoContext
    public final void registerTokenView(String token, ViewGroup viewGroup, View view) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        this.LIZJ.put(token, new Pair<>(viewGroup, view));
    }

    @Override // com.bytedance.android.shopping.api.ligo.api.ILigoContext
    public final <T> void removeGlobalPropertyChangeListener(String key, IGlobalPropertyChangeListener<T> listener, String bizName) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(bizName, "bizName");
        GlobalPropertyHolder globalPropertyHolder = (GlobalPropertyHolder) ((LinkedHashMap) this.LJFF).get(key);
        if (globalPropertyHolder != null) {
            globalPropertyHolder.removeGlobalPropertyChangeListener(listener);
        }
    }

    @Override // com.bytedance.android.shopping.api.ligo.api.ILigoContext
    public final <T> void putGlobalProperty(String key, T t2, String bizName) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(bizName, "bizName");
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("LigoContext");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("putGlobalProperty: key=");
        sb.append(key);
        sb.append(", value=");
        sb.append(t2);
        sb.append(", bizName=");
        sb.append(bizName);
        eCLoggerTag.d(StringBuilderCache.release(sb));
        LIZ(key);
        GlobalPropertyHolder globalPropertyHolder = (GlobalPropertyHolder) ((LinkedHashMap) this.LJFF).get(key);
        if (globalPropertyHolder != null) {
            globalPropertyHolder.setValue(t2, bizName);
        }
    }

    @Override // com.bytedance.android.shopping.api.ligo.api.ILigoContext
    public final <T> void putGlobalProperty(String key, IGlobalPropertyProvider<T> provider, String bizName) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(bizName, "bizName");
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("LigoContext");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("putGlobalProperty: key=");
        sb.append(key);
        sb.append(", provider=");
        sb.append(provider);
        sb.append(", bizName=");
        sb.append(bizName);
        eCLoggerTag.d(StringBuilderCache.release(sb));
        LIZ(key);
        GlobalPropertyHolder globalPropertyHolder = (GlobalPropertyHolder) ((LinkedHashMap) this.LJFF).get(key);
        if (globalPropertyHolder != null) {
            globalPropertyHolder.setValueProvider(provider, bizName);
        }
    }

    @Override // com.bytedance.android.shopping.api.ligo.api.ILigoContext
    public final <T> void addGlobalPropertyChangeListener(String key, IGlobalPropertyChangeListener<T> listener, String bizName, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(bizName, "bizName");
        LIZ(key);
        GlobalPropertyHolder globalPropertyHolder = (GlobalPropertyHolder) ((LinkedHashMap) this.LJFF).get(key);
        if (globalPropertyHolder != null) {
            globalPropertyHolder.addGlobalPropertyChangeListener(listener, z);
        }
    }
}
