package com.bytedance.android.ec.hybrid.data.gecko;

import X.C02AD;
import X.C0NFS;
import X.C5643021u;
import X.C587800Mul;
import X.C587830Muo;
import X.C587850Muq;
import X.C588510Mvu;
import X.InterfaceC587790Muk;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.data.entity.ECHybridConfigDTO;
import com.bytedance.android.ec.hybrid.data.entity.ECHybridNetworkDTO;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.forest.model.RequestParams;
import com.bytedance.forest.model.ResourceFrom;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import io.reactivex.Observable;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.ALambdaS111S1000000_14;
import kotlin.jvm.internal.ALambdaS20S2300000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes7.dex */
public final class KevaGeckoDataLoader implements InterfaceC587790Muk {
    public static final KevaGeckoDataLoader a = new KevaGeckoDataLoader();
    public static final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(64));
    public static final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(63));
    public static final Keva d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ec_hybrid_config_repo", 0);
    public static final Keva e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ec_hybrid_prefetch_api_config_repo", 0);
    public static final Lazy f = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(65));
    public static final Lazy g = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(62));
    public static final Lazy h = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(61));
    public static final HashMap<String, C587850Muq> i = new HashMap<>();

    @Override // com.bytedance.android.ec.hybrid.list.ability.IAbility
    public final void release() {
        LIZIZ().release();
    }

    public static DefaultGeckoDataLoader LIZIZ() {
        return (DefaultGeckoDataLoader) g.getValue();
    }

    @Override // X.InterfaceC587790Muk
    public final Observable<String> Nl(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return LIZIZ().Nl(url);
    }

    public static boolean LIZ(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (!StringsKt__StringsJVMKt.endsWith$default(url, "config.json", false, 2, null) || !StringsKt__StringsKt.contains$default((CharSequence) url, (CharSequence) "ecom_mall_cards", false, 2, (Object) null)) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC587790Muk
    public final void Ou(String url, C588510Mvu c588510Mvu) {
        Intrinsics.checkNotNullParameter(url, "url");
        LIZIZ().Ou(url, c588510Mvu);
    }

    public static C587830Muo LIZJ(final String url, final String hostVersionName) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(hostVersionName, "hostVersionName");
        Lazy lazy = h;
        if (((Map) lazy.getValue()).containsKey(url)) {
            C587830Muo c587830Muo = (C587830Muo) ((Map) lazy.getValue()).get(url);
            ((Map) lazy.getValue()).remove(url);
            return c587830Muo;
        }
        return (C587830Muo) C5643021u.LIZ(null, new Function0<C587830Muo>() { // from class: com.bytedance.android.ec.hybrid.data.gecko.KevaGeckoDataLoader$readPrefetchApiConfigLoadResult$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C587830Muo invoke() {
                boolean z;
                String string;
                Map<String, ECHybridNetworkDTO> map;
                String str;
                if (url.length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z || (string = KevaGeckoDataLoader.e.getString(url, "")) == null || string.length() == 0) {
                    return null;
                }
                String str2 = hostVersionName;
                KevaGeckoDataLoader.a.getClass();
                C587830Muo c587830Muo2 = (C587830Muo) GsonProtectorUtils.fromJson((Gson) KevaGeckoDataLoader.f.getValue(), string, C587830Muo.class);
                if (c587830Muo2 == null || (map = c587830Muo2.LIZJ) == null || map.isEmpty() || (str = c587830Muo2.LIZIZ) == null || C02AD.LIZ(str2, str) < 0) {
                    return null;
                }
                String str3 = url;
                KevaGeckoDataLoader.a.getClass();
                ((Map) KevaGeckoDataLoader.h.getValue()).put(str3, c587830Muo2);
                return c587830Muo2;
            }
        });
    }

    @Override // X.InterfaceC587790Muk
    public final void Ci(String url, Boolean bool, RequestParams requestParams, C587800Mul c587800Mul) {
        String str;
        boolean zBooleanValue = bool.booleanValue();
        Intrinsics.checkNotNullParameter(url, "url");
        if (LIZ(url)) {
            Lazy lazy = ECMallLogUtil.LIZ;
            C0NFS c0nfs = C0NFS.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("KevaGeckoDataLoader#loadGeckoByUrl(), load from keva, url = ");
            sb.append(url);
            ECMallLogUtil.LIZ(c0nfs, StringBuilderCache.release(sb));
            C587850Muq c587850Muq = (C587850Muq) C5643021u.LIZ(null, new ALambdaS111S1000000_14(url, 0));
            if (c587850Muq != null && (str = c587850Muq.LIZIZ) != null && str.length() != 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("KevaGeckoDataLoader#loadGeckoByUrl(), load from keva success, url = ");
                sb2.append(url);
                ECMallLogUtil.LIZ(c0nfs, StringBuilderCache.release(sb2));
                c587800Mul.LIZ(true, c587850Muq.LIZIZ, c587850Muq.LIZJ, c587850Muq.LIZLLL, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("is_from_keva", Boolean.TRUE)));
                if (Unit.INSTANCE != null) {
                    return;
                }
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("KevaGeckoDataLoader#loadGeckoByUrl(), load from keva failed, because result is null or invalid, going to load from default, url = ");
            sb3.append(url);
            ECMallLogUtil.LIZ(c0nfs, StringBuilderCache.release(sb3));
            a.getClass();
            LIZIZ().LIZ(url, zBooleanValue, requestParams, c587800Mul);
            return;
        }
        Lazy lazy2 = ECMallLogUtil.LIZ;
        C0NFS c0nfs2 = C0NFS.LIZIZ;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("KevaGeckoDataLoader#loadGeckoByUrl(), load from default, url = ");
        sb4.append(url);
        ECMallLogUtil.LIZ(c0nfs2, StringBuilderCache.release(sb4));
        LIZIZ().LIZ(url, zBooleanValue, requestParams, c587800Mul);
    }

    public static void LIZLLL(String url, String result, ResourceFrom resourceFrom, Long l, ECHybridConfigDTO config) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(config, "config");
        C5643021u.LIZIZ(new ALambdaS20S2300000_14(url, result, resourceFrom, l, config, 1));
    }
}
