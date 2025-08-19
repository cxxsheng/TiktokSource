package X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewParent;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.annie.ng.AnnieBizConfig;
import com.bytedance.android.annie.ng.config.PrerenderConfig;
import com.bytedance.android.annie.service.prerender.OnPrerenderCallBack;
import com.bytedance.android.annie.service.prerender.PrerenderMaxSizeLruCache;
import com.bytedance.android.annie.util.ThreadUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0q2G, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1538730q2G {
    public static final ConcurrentHashMap<Integer, C960460azZ> LIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, WeakReference<Disposable>> LIZIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, PrerenderMaxSizeLruCache<WeakReference<HybridCard>>> LIZJ = new ConcurrentHashMap<>();
    public static HybridCard LIZLLL;

    public static C960460azZ LIZJ(Integer num) {
        ConcurrentHashMap<Integer, C960460azZ> concurrentHashMap = LIZ;
        if (concurrentHashMap.containsKey(num)) {
            C960460azZ c960460azZ = concurrentHashMap.get(num);
            Intrinsics.checkNotNull(c960460azZ);
            return c960460azZ;
        }
        return new C960460azZ();
    }

    public static long LIZIZ(Integer num) {
        C960460azZ c960460azZ;
        Long lValueOf;
        if (num == null) {
            return 0L;
        }
        ConcurrentHashMap<Integer, C960460azZ> concurrentHashMap = LIZ;
        if (!concurrentHashMap.containsKey(num) || (c960460azZ = concurrentHashMap.get(num)) == null || (lValueOf = Long.valueOf(c960460azZ.LIZIZ - c960460azZ.LIZ)) == null) {
            return 0L;
        }
        return lValueOf.longValue();
    }

    public static boolean LIZLLL(String str, String str2) {
        ConcurrentHashMap<String, PrerenderMaxSizeLruCache<WeakReference<HybridCard>>> concurrentHashMap = LIZJ;
        if (concurrentHashMap.get(str) == null) {
            return false;
        }
        PrerenderMaxSizeLruCache<WeakReference<HybridCard>> prerenderMaxSizeLruCache = concurrentHashMap.get(str);
        Intrinsics.checkNotNull(prerenderMaxSizeLruCache);
        if (prerenderMaxSizeLruCache.get((Object) str2) == null) {
            return false;
        }
        return true;
    }

    public static void LJ(long j, boolean z, Integer num) {
        if (num == null) {
            return;
        }
        ConcurrentHashMap<Integer, C960460azZ> concurrentHashMap = LIZ;
        if (concurrentHashMap.containsKey(num)) {
            C960460azZ c960460azZ = concurrentHashMap.get(num);
            if (c960460azZ != null) {
                if (z) {
                    c960460azZ.LIZ = j;
                    return;
                } else {
                    c960460azZ.LIZIZ = j;
                    return;
                }
            }
            return;
        }
        C960460azZ c960460azZ2 = new C960460azZ();
        if (z) {
            c960460azZ2.LIZ = j;
        } else {
            c960460azZ2.LIZIZ = j;
        }
        concurrentHashMap.put(num, c960460azZ2);
    }

    public static void LJFF(String str, String str2, boolean z) {
        final WeakReference weakReference;
        ConcurrentHashMap<String, PrerenderMaxSizeLruCache<WeakReference<HybridCard>>> concurrentHashMap = LIZJ;
        if (concurrentHashMap.get(str2) == null) {
            return;
        }
        PrerenderMaxSizeLruCache<WeakReference<HybridCard>> prerenderMaxSizeLruCache = concurrentHashMap.get(str2);
        if (prerenderMaxSizeLruCache != null) {
            weakReference = (WeakReference) prerenderMaxSizeLruCache.remove((Object) str);
        } else {
            weakReference = null;
        }
        if (z) {
            ThreadUtils.LIZJ(new Runnable() { // from class: X.0BlS
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    HybridCard hybridCard;
                    try {
                        WeakReference<HybridCard> weakReference2 = weakReference;
                        if (weakReference2 != null && (hybridCard = weakReference2.get()) != null) {
                            hybridCard.release();
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.ann.se.pre7.AnniePrerenderManager$removeHybridCard$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("回收预渲染View失败:");
                        sb.append(e);
                        C1484260ocP.LIZIZ("Annie", StringBuilderCache.release(sb), false);
                    }
                }
            });
        }
    }

    public static void LIZ(Context context, final String str, final String str2, final int i, final OnPrerenderCallBack onPrerenderCallBack) {
        boolean z;
        Object objValueOf;
        Uri uri = Uri.parse(str);
        final String queryParameter = uri.getQueryParameter("url");
        if (queryParameter != null && queryParameter.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("url == null schema is: ");
            sb.append(str);
            C1484260ocP.LIZIZ("Annie", StringBuilderCache.release(sb), false);
            if (onPrerenderCallBack != null) {
                onPrerenderCallBack.onFailed(str, "url == null");
                return;
            }
            return;
        }
        String queryParameter2 = uri.getQueryParameter("prerender_cache_key");
        if (queryParameter2 != null && queryParameter2.length() != 0) {
            try {
                Uri uri2 = Uri.parse(queryParameter);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(uri2.getScheme());
                sb2.append(':');
                if (uri2.getPort() == -1) {
                    objValueOf = "";
                } else {
                    objValueOf = Integer.valueOf(uri2.getPort());
                }
                sb2.append(objValueOf);
                sb2.append("//");
                sb2.append(uri2.getHost());
                sb2.append(uri2.getPath());
                String strRelease = StringBuilderCache.release(sb2);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(strRelease);
                sb3.append('_');
                sb3.append(queryParameter2);
                final String strRelease2 = StringBuilderCache.release(sb3);
                if (LIZLLL(str2, strRelease2)) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("当前缓存中已存在指定card schema is: ");
                    sb4.append(str);
                    C1484260ocP.LIZIZ("Annie", StringBuilderCache.release(sb4), false);
                    PrerenderMaxSizeLruCache<WeakReference<HybridCard>> prerenderMaxSizeLruCache = LIZJ.get(str2);
                    Intrinsics.checkNotNull(prerenderMaxSizeLruCache);
                    Object obj = prerenderMaxSizeLruCache.get((Object) strRelease2);
                    Intrinsics.checkNotNull(obj);
                    Object obj2 = ((Reference) obj).get();
                    Intrinsics.checkNotNull(obj2);
                    if (Intrinsics.areEqual(((View) obj2).getContext(), context)) {
                        if (onPrerenderCallBack != null) {
                            onPrerenderCallBack.onFailed(str, "当前缓存中已存在指定card");
                            return;
                        }
                        return;
                    }
                    C1484260ocP.LIZLLL("Annie", "删除缓存card, 重新创建", false);
                    LJFF(strRelease2, str2, true);
                    ConcurrentHashMap<String, WeakReference<Disposable>> concurrentHashMap = LIZIZ;
                    WeakReference<Disposable> weakReference = concurrentHashMap.get(strRelease2);
                    if (weakReference != null) {
                        concurrentHashMap.remove(strRelease2);
                        Disposable disposable = weakReference.get();
                        if (disposable != null && !disposable.isDisposed()) {
                            disposable.dispose();
                        }
                    }
                }
                LIZLLL = null;
                C1538350q1e c1538350q1eLJIIZILJ = Annie.LJIIZILJ(context, uri, str2);
                Bundle bundle = new Bundle();
                bundle.putInt("isPrerender", 1);
                c1538350q1eLJIIZILJ.LJ = bundle;
                c1538350q1eLJIIZILJ.LIZLLL = new CommonLifecycle() { // from class: X.0q2H
                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onLoadSuccess(View view) throws JSONException {
                        ViewParent parent;
                        int iHashCode;
                        int i2;
                        PrerenderConfig mPrerenderConfig;
                        super.onLoadSuccess(view);
                        Object parent2 = null;
                        if (view != null) {
                            parent = view.getParent();
                        } else {
                            parent = null;
                        }
                        if (parent != null) {
                            iHashCode = parent.hashCode();
                        } else {
                            iHashCode = 0;
                        }
                        C1538730q2G.LJ(System.currentTimeMillis(), false, Integer.valueOf(iHashCode));
                        if (view != null) {
                            String str3 = str2;
                            String str4 = strRelease2;
                            ViewParent parent3 = view.getParent();
                            Intrinsics.checkNotNull(parent3, "null cannot be cast to non-null type com.bytedance.android.annie.api.card.HybridCard");
                            ConcurrentHashMap<String, PrerenderMaxSizeLruCache<WeakReference<HybridCard>>> concurrentHashMap2 = C1538730q2G.LIZJ;
                            if (concurrentHashMap2.get(str3) == null) {
                                AnnieBizConfig annieBizConfig = C1482800oa3.LIZJ.get(str3);
                                if (annieBizConfig != null && (mPrerenderConfig = annieBizConfig.getMPrerenderConfig()) != null) {
                                    i2 = mPrerenderConfig.LIZ;
                                } else {
                                    i2 = 5;
                                }
                                PrerenderMaxSizeLruCache<WeakReference<HybridCard>> prerenderMaxSizeLruCache2 = new PrerenderMaxSizeLruCache<>(i2);
                                prerenderMaxSizeLruCache2.put(str4, new WeakReference<>(parent3));
                                concurrentHashMap2.put(str3, prerenderMaxSizeLruCache2);
                            } else {
                                PrerenderMaxSizeLruCache<WeakReference<HybridCard>> prerenderMaxSizeLruCache3 = concurrentHashMap2.get(str3);
                                if (prerenderMaxSizeLruCache3 != null) {
                                    prerenderMaxSizeLruCache3.put(str4, new WeakReference<>(parent3));
                                }
                            }
                        }
                        final String str5 = str;
                        final String str6 = queryParameter;
                        final String str7 = strRelease2;
                        final String str8 = str2;
                        int i3 = i;
                        final Ref.IntRef intRef = new Ref.IntRef();
                        if (i3 > 0) {
                            intRef.element = i3;
                        }
                        Observable observableTake = Observable.interval(0L, 1L, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).map(new Function() { // from class: X.02MI
                            @Override // io.reactivex.functions.Function
                            public final Object apply(Object obj3) {
                                Long it = (Long) obj3;
                                Intrinsics.checkNotNullParameter(it, "it");
                                return Integer.valueOf(intRef.element - ((int) it.longValue()));
                            }
                        }).take(intRef.element + 1);
                        Intrinsics.checkNotNullExpressionValue(observableTake, "countTime = 0\n        if…(countTime + 1).toLong())");
                        C1538730q2G.LIZIZ.put(str7, new WeakReference<>(observableTake.doOnComplete(new Action() { // from class: X.0q2Z
                            @Override // io.reactivex.functions.Action
                            public final void run() throws JSONException {
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append("定时清理:");
                                sb5.append(str5);
                                C1484260ocP.LIZLLL("Annie", StringBuilderCache.release(sb5), false);
                                C1538730q2G.LJFF(str7, str8, true);
                                InterfaceC1458630nx4 interfaceC1458630nx4LJZ = ((InterfaceC1482660oZp) Annie.LJIIIZ(InterfaceC1482660oZp.class, "host")).LJZ();
                                String str9 = str6;
                                JSONObject jSONObject = new JSONObject();
                                String str10 = str8;
                                String str11 = str7;
                                String str12 = str6;
                                jSONObject.put("biz", str10);
                                jSONObject.put("cache_key", str11);
                                jSONObject.put("url", str12);
                                jSONObject.put("type", 1);
                                jSONObject.put("message", "timeout clean");
                                interfaceC1458630nx4LJZ.LIZIZ(null, "annie_container_prerender_clear", str9, jSONObject, null, null, null, 1, null);
                            }
                        }).doOnError(new Consumer() { // from class: X.0BlT
                            @Override // io.reactivex.functions.Consumer
                            public final void accept(Object obj3) {
                                C1484260ocP.LIZIZ("Annie", String.valueOf(((Throwable) obj3).getMessage()), false);
                            }
                        }).subscribe()));
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("预渲染成功:");
                        sb5.append(str);
                        C1484260ocP.LIZLLL("Annie", StringBuilderCache.release(sb5), false);
                        OnPrerenderCallBack onPrerenderCallBack2 = onPrerenderCallBack;
                        if (onPrerenderCallBack2 != null) {
                            onPrerenderCallBack2.onSuccess(str);
                        }
                        InterfaceC1458630nx4 interfaceC1458630nx4LJZ = ((InterfaceC1482660oZp) Annie.LJIIIZ(InterfaceC1482660oZp.class, "host")).LJZ();
                        if (view != null) {
                            parent2 = view.getParent();
                        }
                        Intrinsics.checkNotNull(parent2, "null cannot be cast to non-null type android.view.View");
                        String str9 = queryParameter;
                        JSONObject jSONObject = new JSONObject();
                        String str10 = str2;
                        String str11 = strRelease2;
                        jSONObject.put("biz", str10);
                        jSONObject.put("cache_key", str11);
                        jSONObject.put("status", "success");
                        jSONObject.put("message", "success");
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("duration", C1538730q2G.LIZIZ(Integer.valueOf(view.getParent().hashCode())));
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("start_timestamp", C1538730q2G.LIZJ(Integer.valueOf(view.getParent().hashCode())).LIZ);
                        jSONObject3.put("end_timestamp", C1538730q2G.LIZJ(Integer.valueOf(view.getParent().hashCode())).LIZIZ);
                        interfaceC1458630nx4LJZ.LIZIZ((View) parent2, "annie_container_prerender", str9, jSONObject, jSONObject2, jSONObject3, null, 1, null);
                        C1538730q2G.LIZ.remove(Integer.valueOf(view.getParent().hashCode()));
                    }

                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onLoadFail(View view, String str3, String str4) throws JSONException {
                        ViewParent parent;
                        int iHashCode;
                        String str5 = str4;
                        super.onLoadFail(view, str3, str5);
                        Object parent2 = null;
                        if (view != null) {
                            parent = view.getParent();
                        } else {
                            parent = null;
                        }
                        if (parent != null) {
                            iHashCode = parent.hashCode();
                        } else {
                            iHashCode = 0;
                        }
                        C1538730q2G.LJ(System.currentTimeMillis(), false, Integer.valueOf(iHashCode));
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("预渲染失败:");
                        sb5.append(str);
                        sb5.append(" reason:");
                        sb5.append(str5);
                        C1484260ocP.LIZIZ("Annie", StringBuilderCache.release(sb5), false);
                        OnPrerenderCallBack onPrerenderCallBack2 = onPrerenderCallBack;
                        if (onPrerenderCallBack2 != null) {
                            String str6 = str;
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append("预渲染失败:");
                            sb6.append(str);
                            sb6.append(" reason:");
                            sb6.append(str5);
                            onPrerenderCallBack2.onFailed(str6, StringBuilderCache.release(sb6));
                        }
                        InterfaceC1458630nx4 interfaceC1458630nx4LJZ = ((InterfaceC1482660oZp) Annie.LJIIIZ(InterfaceC1482660oZp.class, "host")).LJZ();
                        if (view != null) {
                            parent2 = view.getParent();
                        }
                        Intrinsics.checkNotNull(parent2, "null cannot be cast to non-null type android.view.View");
                        View view2 = (View) parent2;
                        JSONObject jSONObject = new JSONObject();
                        String str7 = str2;
                        String str8 = strRelease2;
                        jSONObject.put("biz", str7);
                        jSONObject.put("cache_key", str8);
                        jSONObject.put("status", "fail");
                        if (str5 == null) {
                            str5 = "fail";
                        }
                        jSONObject.put("message", str5);
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("duration", C1538730q2G.LIZIZ(Integer.valueOf(view.getParent().hashCode())));
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("start_timestamp", C1538730q2G.LIZJ(Integer.valueOf(view.getParent().hashCode())).LIZ);
                        jSONObject3.put("end_timestamp", C1538730q2G.LIZJ(Integer.valueOf(view.getParent().hashCode())).LIZIZ);
                        interfaceC1458630nx4LJZ.LIZIZ(view2, "annie_container_prerender", str3, jSONObject, jSONObject2, jSONObject3, null, 1, null);
                        C1538730q2G.LIZ.remove(Integer.valueOf(view.getParent().hashCode()));
                    }
                };
                HybridCard hybridCardLIZ = c1538350q1eLJIIZILJ.LIZ();
                LIZLLL = hybridCardLIZ;
                if (hybridCardLIZ == null) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("预渲染失败:");
                    sb5.append(str);
                    C1484260ocP.LIZIZ("Annie", StringBuilderCache.release(sb5), false);
                    if (onPrerenderCallBack != null) {
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("预渲染失败:");
                        sb6.append(str);
                        onPrerenderCallBack.onFailed(str, StringBuilderCache.release(sb6));
                        return;
                    }
                    return;
                }
                LJ(System.currentTimeMillis(), true, Integer.valueOf(hybridCardLIZ.hashCode()));
                HybridCard hybridCard = LIZLLL;
                if (hybridCard != null) {
                    hybridCard.load(null, null);
                    return;
                }
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ann.se.pre7.ann14", "chycar", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("解析schema种的url失败:");
                sb7.append(str);
                C1484260ocP.LIZIZ("Annie", StringBuilderCache.release(sb7), false);
                if (onPrerenderCallBack != null) {
                    StringBuilder sb8 = StringBuilderCache.get();
                    sb8.append("解析schema种的url失败:");
                    sb8.append(str);
                    onPrerenderCallBack.onFailed(str, StringBuilderCache.release(sb8));
                    return;
                }
                return;
            }
        }
        StringBuilder sb9 = StringBuilderCache.get();
        sb9.append("prerenderCacheKey == null schema is: ");
        sb9.append(str);
        C1484260ocP.LIZIZ("Annie", StringBuilderCache.release(sb9), false);
        if (onPrerenderCallBack != null) {
            onPrerenderCallBack.onFailed(str, "prerenderCacheKey == null");
        }
    }
}
