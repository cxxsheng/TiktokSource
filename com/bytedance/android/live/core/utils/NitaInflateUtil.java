package com.bytedance.android.live.core.utils;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class NitaInflateUtil {
    public static final NitaInflateUtil LIZ = new NitaInflateUtil();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(321));

    @JvmStatic
    public static final boolean hasCachedView(String nitaTag, int i) {
        Intrinsics.checkNotNullParameter(nitaTag, "nitaTag");
        if (nitaTag.length() == 0) {
            return false;
        }
        LIZ.getClass();
        IMiddlewareHostBusiness iMiddlewareHostBusiness = (IMiddlewareHostBusiness) LIZIZ.getValue();
        if (iMiddlewareHostBusiness == null) {
            return false;
        }
        return iMiddlewareHostBusiness.hasCachedView(nitaTag, i);
    }

    @JvmStatic
    public static final View LIZ(String nitaTag, Activity activity, int i, ViewGroup viewGroup) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        Intrinsics.checkNotNullParameter(nitaTag, "nitaTag");
        Intrinsics.checkNotNullParameter(activity, "activity");
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(nitaTag);
        sb.append(" start to get view");
        ALogger.i("VSNitaInflate", StringBuilderCache.release(sb));
        LIZ.getClass();
        Lazy lazy = LIZIZ;
        if (lazy.getValue() != null && nitaTag.length() > 0) {
            IMiddlewareHostBusiness iMiddlewareHostBusiness = (IMiddlewareHostBusiness) lazy.getValue();
            if (iMiddlewareHostBusiness != null) {
                Boolean bool = Boolean.FALSE;
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = iMiddlewareHostBusiness.tryGetPreLoadLiveLayouts(i, nitaTag, activity, viewGroup, bool, bool, null);
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(activity), i, viewGroup, false);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(nitaTag);
            sb2.append(" get view duration: ");
            sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
            sb2.append("ms");
            ALogger.i("VSNitaInflate", StringBuilderCache.release(sb2));
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(nitaTag);
        sb3.append("  hostBusiness is null or nitaTag is empty.");
        ALogger.w("VSNitaInflate", StringBuilderCache.release(sb3));
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(activity), i, viewGroup, false);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(activity), i, viewGroup, false);
        }
        StringBuilder sb22 = StringBuilderCache.get();
        sb22.append(nitaTag);
        sb22.append(" get view duration: ");
        sb22.append(System.currentTimeMillis() - jCurrentTimeMillis);
        sb22.append("ms");
        ALogger.i("VSNitaInflate", StringBuilderCache.release(sb22));
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
