package com.bytedance.android.ec.base.router;

import X.C0O3E;
import android.content.Context;
import android.net.Uri;
import com.bytedance.android.ec.base.log.ECBaseExceptionMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECRouterManager {
    public static final List<IECRouterExtraLogicHandler> EXTRA_LOGIC_HANDLERS;
    public static final ECRouterManager INSTANCE = new ECRouterManager();
    public static final List<IECRouterInterceptor> INTERCEPTORS;
    public static final Map<String, IECRouter> ROUTER_MAP;
    public static final Map<String, Boolean> SCHEMA_MAP;
    public static final Map<String, Boolean> SCHEMA_TABLE;
    public static final CopyOnWriteArrayList<C0O3E> routerListeners;

    static {
        Boolean bool = Boolean.TRUE;
        Map<String, Boolean> mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("ec_goods_detail", bool), TuplesKt.to("goods/detail/", bool), TuplesKt.to("goods/seeding/", bool), TuplesKt.to("ec_shop/goods/list", bool), TuplesKt.to("goods/shop", bool), TuplesKt.to("goods/store", bool), TuplesKt.to("ec_good_comment", bool), TuplesKt.to("product_inner_feed", bool), TuplesKt.to("ecom_order_list", bool), TuplesKt.to("ec_goods_pdp", bool), TuplesKt.to("ecom_tabkit", bool));
        SCHEMA_TABLE = mapMapOf;
        ROUTER_MAP = new LinkedHashMap();
        INTERCEPTORS = new ArrayList();
        EXTRA_LOGIC_HANDLERS = new ArrayList();
        SCHEMA_MAP = new LinkedHashMap();
        routerListeners = new CopyOnWriteArrayList<>();
        for (Map.Entry<String, Boolean> entry : mapMapOf.entrySet()) {
            String strGenUriKey = ECUriUtil.INSTANCE.genUriKey(entry.getKey());
            if (strGenUriKey != null && strGenUriKey.length() > 0) {
                SCHEMA_MAP.put(strGenUriKey, entry.getValue());
            }
        }
    }

    public final void addExtraLogicHandler(IECRouterExtraLogicHandler handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        EXTRA_LOGIC_HANDLERS.add(handler);
    }

    public final void addRouterInterceptor(IECRouterInterceptor interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        INTERCEPTORS.add(interceptor);
    }

    public final void addRouterListener(C0O3E listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        routerListeners.add(listener);
    }

    public final void removeRouterListener(C0O3E listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        routerListeners.remove(listener);
    }

    public final void addRouter(IECRouter router) {
        Intrinsics.checkNotNullParameter(router, "router");
        String strGenUriKey = ECUriUtil.INSTANCE.genUriKey(router.schema());
        if (strGenUriKey == null) {
            ECBaseExceptionMonitor eCBaseExceptionMonitor = ECBaseExceptionMonitor.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(router.getClass().getName());
            sb.append("has wrong schema");
            eCBaseExceptionMonitor.ensureNotReachHere(StringBuilderCache.release(sb));
            return;
        }
        ROUTER_MAP.put(strGenUriKey, router);
    }

    private final void notifyRouterOpen(Uri uri, boolean z) {
        Iterator<C0O3E> it = routerListeners.iterator();
        while (it.hasNext()) {
            it.next().getClass();
            Intrinsics.checkNotNullParameter(uri, "uri");
        }
    }

    private final IECRouter getRouter(Uri uri, boolean z) {
        IECRouter iECRouter;
        String strGenUriKey = ECUriUtil.INSTANCE.genUriKey(uri.getHost(), uri.getPath());
        if (strGenUriKey == null || (iECRouter = ROUTER_MAP.get(strGenUriKey)) == null) {
            return null;
        }
        if (z && !iECRouter.supportDeepLink()) {
            return null;
        }
        return iECRouter;
    }

    private final boolean matchRouterSchema(Uri uri, boolean z) {
        Boolean bool;
        String strGenUriKey = ECUriUtil.INSTANCE.genUriKey(uri.getHost(), uri.getPath());
        if (strGenUriKey == null || (bool = SCHEMA_MAP.get(strGenUriKey)) == null) {
            return false;
        }
        boolean zBooleanValue = bool.booleanValue();
        if (z && !zBooleanValue) {
            return false;
        }
        return true;
    }

    public final boolean match(Uri uri, boolean z) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Iterator<T> it = INTERCEPTORS.iterator();
        while (it.hasNext()) {
            if (((IECRouterInterceptor) it.next()).match(uri, z)) {
                return true;
            }
        }
        if (matchRouterSchema(uri, z) || getRouter(uri, z) != null) {
            return true;
        }
        return false;
    }

    public final boolean open(Context activity, Uri uri, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (uri == null) {
            return false;
        }
        Iterator<T> it = EXTRA_LOGIC_HANDLERS.iterator();
        while (it.hasNext()) {
            ((IECRouterExtraLogicHandler) it.next()).executeBeforeOpen(activity, uri, z, z2);
        }
        for (IECRouterInterceptor iECRouterInterceptor : INTERCEPTORS) {
            if (iECRouterInterceptor.match(uri, z)) {
                boolean zOpen = iECRouterInterceptor.open(activity, uri, z, z2);
                if (zOpen) {
                    INSTANCE.notifyRouterOpen(uri, z);
                }
                return zOpen;
            }
        }
        IECRouter router = getRouter(uri, z);
        if (router == null) {
            return false;
        }
        boolean zOpen2 = router.open(activity, uri, z2);
        if (zOpen2) {
            INSTANCE.notifyRouterOpen(uri, z);
        }
        return zOpen2;
    }
}
