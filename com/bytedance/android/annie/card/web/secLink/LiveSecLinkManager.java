package com.bytedance.android.annie.card.web.secLink;

import X.C1996507lA;
import X.C1996607lB;
import android.net.Uri;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.ng.AnnieBizConfig;
import com.bytedance.android.annie.service.setting.AnnieConfigSettingKeys;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class LiveSecLinkManager {
    public static final C1996607lB LIZ = new C1996507lA() { // from class: X.07lB
    };
    public static final List<String> LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"https", "http"});
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(3));

    public static Integer LIZ() {
        return (Integer) LIZJ.getValue();
    }

    @JvmStatic
    public static final boolean LIZJ() {
        Boolean boolLIZ = AnnieConfigSettingKeys.OPEN_HYBRID_SECLINK_CONFIG.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "OPEN_HYBRID_SECLINK_CONFIG.value");
        return boolLIZ.booleanValue();
    }

    @JvmStatic
    public static final boolean LIZIZ(final String url, final String str, final String bizKey) {
        Integer numLIZ;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bizKey, "bizKey");
        if (StringsKt__StringsKt.isBlank(url) || (((numLIZ = LIZ()) != null && numLIZ.intValue() == 0) || CollectionsKt___CollectionsKt.contains(LIZIZ, Uri.parse(url).getScheme()))) {
            return false;
        }
        Integer numLIZ2 = LIZ();
        if (numLIZ2 == null || numLIZ2.intValue() != 1) {
            return true;
        }
        Schedulers.computation().scheduleDirect(new Runnable() { // from class: X.0nCZ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1429820nCb c1429820nCb;
                String str2;
                String str3 = "host";
                String str4 = str;
                String str5 = url;
                String str6 = bizKey;
                try {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("invalid scheme ");
                    sb.append(str4);
                    C1484260ocP.LIZIZ("LiveSecLinkManager", StringBuilderCache.release(sb), false);
                    InterfaceC1458630nx4 interfaceC1458630nx4LJZ = ((InterfaceC1482660oZp) Annie.LJIIIZ(InterfaceC1482660oZp.class, "host")).LJZ();
                    JSONObject jSONObject = new JSONObject();
                    if (str5 != null) {
                        jSONObject.put("url", str5);
                    }
                    JSONObject jSONObject2 = new JSONObject();
                    AnnieBizConfig annieBizConfig = C1482800oa3.LIZJ.get(str6);
                    if (annieBizConfig != null && (c1429820nCb = annieBizConfig.LIZIZ) != null && (str2 = c1429820nCb.LIZ) != null) {
                        str3 = str2;
                    }
                    jSONObject2.put("virtual_aid", str3);
                    interfaceC1458630nx4LJZ.LIZIZ(null, "ttlive_hybrid_invalid_scheme", null, jSONObject, null, null, jSONObject2, 0, null);
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.ann.car.web.secLink.LiveSecLinkManager$isInvalidUrl$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        });
        return false;
    }
}
