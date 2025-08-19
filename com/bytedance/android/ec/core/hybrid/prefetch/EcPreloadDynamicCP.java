package com.bytedance.android.ec.core.hybrid.prefetch;

import X.C0NIV;
import X.C0NIW;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.host.api.service.IECHostService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;

/* loaded from: classes7.dex */
public final class EcPreloadDynamicCP {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(13));

    public static C0NIW LIZIZ() {
        return (C0NIW) LIZ.getValue();
    }

    public static String LIZJ(String str) {
        try {
            Uri uri = Uri.parse(str);
            if (!StringsKt__StringsJVMKt.startsWith$default(str, "http", false, 2, null)) {
                uri = Uri.parse(uri.getQueryParameter("url"));
            }
            return StringUtilsKt.takeIfNotEmpty(uri.getPath());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.hy.pre3.ecp8", "innch", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return null;
        }
    }

    public static String LIZ(String url) {
        String strLIZJ;
        Map<String, C0NIV> mapLIZJ;
        C0NIV c0niv;
        String strLIZJ2;
        String strLIZLLL;
        IEShoppingHostService iEShoppingHostService;
        String strPrefetchMallGul;
        String strLIZ;
        Intrinsics.checkNotNullParameter(url, "url");
        if (url.length() != 0 && (strLIZJ = LIZJ(url)) != null && strLIZJ.length() != 0 && (mapLIZJ = LIZIZ().LIZJ()) != null && (c0niv = mapLIZJ.get(strLIZJ)) != null) {
            Integer numLJFF = c0niv.LJFF();
            if (numLJFF != null && numLJFF.intValue() == 1) {
                Uri.Builder builderAppendQueryParameter = Uri.parse(url).buildUpon().appendQueryParameter("use_na_gyl", ProfileManager.VERSION);
                Integer numLIZIZ = c0niv.LIZIZ();
                Boolean boolValueOf = null;
                if ((numLIZIZ == null || numLIZIZ.intValue() != 1) && (strLIZLLL = c0niv.LIZLLL()) != null && (iEShoppingHostService = (IEShoppingHostService) ECSdk.INSTANCE.getService(IEShoppingHostService.class)) != null && (strPrefetchMallGul = iEShoppingHostService.prefetchMallGul(url, strLIZLLL)) != null) {
                    builderAppendQueryParameter.appendQueryParameter("gyl_request_id", strPrefetchMallGul);
                }
                IECHostService iECHostService = (IECHostService) ECSdk.INSTANCE.getService(IECHostService.class);
                if (iECHostService != null) {
                    boolValueOf = Boolean.valueOf(iECHostService.getRecommendStatus());
                }
                if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                    strLIZ = LIZIZ().LIZLLL();
                } else {
                    strLIZ = LIZIZ().LIZ();
                }
                if (strLIZ != null) {
                    builderAppendQueryParameter.appendQueryParameter("gyl_title", strLIZ);
                }
                String string = builderAppendQueryParameter.build().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                return string;
            }
            Integer numLJ = c0niv.LJ();
            if (numLJ != null && numLJ.intValue() == 1) {
                String strLIZJ3 = c0niv.LIZJ();
                if (strLIZJ3 == null) {
                    strLIZJ3 = LIZIZ().LIZIZ();
                }
                c0niv.LJI(strLIZJ3);
                String strLIZJ4 = c0niv.LIZJ();
                if (strLIZJ4 != null) {
                    Uri.Builder builderBuildUpon = Uri.parse(url).buildUpon();
                    Integer numLIZ = c0niv.LIZ();
                    if (numLIZ != null && numLIZ.intValue() == 1 && (strLIZJ2 = c0niv.LIZJ()) != null && strLIZJ2.length() > 0) {
                        builderBuildUpon.appendQueryParameter("dynamic_url", strLIZJ2);
                    }
                    String string2 = UUID.randomUUID().toString();
                    Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                    builderBuildUpon.appendQueryParameter("ec_register_lynx_lifecycle", string2);
                    EcRegisterDynamicCP ecRegisterDynamicCP = new EcRegisterDynamicCP();
                    IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
                    if (iAdapterService != null) {
                        iAdapterService.ecAnnieLifeCallback(string2, ecRegisterDynamicCP);
                    }
                    NativePrefetchUtil nativePrefetchUtil = NativePrefetchUtil.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("start get resource url is ");
                    sb.append(strLIZJ4);
                    String strRelease = StringBuilderCache.release(sb);
                    nativePrefetchUtil.getClass();
                    NativePrefetchUtil.LJIIJ("ECPreloadDynamic", strRelease);
                    if (strLIZJ4.length() == 0) {
                        ecRegisterDynamicCP.LIZJ(-1, strLIZJ4, false);
                    } else {
                        final Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new EcPreloadDynamicCP$getResourceAndDecode$job$1(strLIZJ4, ecRegisterDynamicCP, System.currentTimeMillis(), null), 2, null);
                        NativePrefetchUtil.LIZJ.postDelayed(new Runnable() { // from class: X.0LPn
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                Job.DefaultImpls.cancel$default(jobLaunch$default, (CancellationException) null, 1, (Object) null);
                            }
                        }, PageSessionHandleDelay.DEFAULT);
                    }
                    String string3 = builderBuildUpon.build().toString();
                    Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
                    return string3;
                }
            } else {
                return url;
            }
        }
        return url;
    }
}
