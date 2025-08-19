package X;

import androidx.lifecycle.LiveData;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.strategy.api.IStrategyService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0ZWX, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZWX implements C0ZWO {
    public static final C905190ZWg LIZIZ = new InterfaceC905240ZWl() { // from class: X.0ZWg
        @Override // X.InterfaceC905240ZWl
        public final C0ZWO create() {
            return new C0ZWX();
        }
    };
    public final Map<String, String> LIZ = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("no_strategy", ProfileManager.VERSION));

    @Override // X.C0ZWO
    public final void LIZ(C0ZWK params, C0ZWQ result) {
        String str;
        boolean z;
        IStrategyService iStrategyService;
        LiveData factor$default;
        Map map;
        Integer intOrNull;
        Integer intOrNull2;
        Integer intOrNull3;
        int iIntValue;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(result, "result");
        String str2 = params.LIZJ;
        if (Intrinsics.areEqual(str2, "inner_draw")) {
            str = "svcParam";
        } else if (Intrinsics.areEqual(str2, "feed_preview")) {
            str = "preview_svcParam";
        } else {
            str = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("new client created callback, faName:");
        sb.append(str);
        ALogger.i("SvcStreamStrategyNode", StringBuilderCache.release(sb));
        int iIntValue2 = 0;
        boolean z2 = true;
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        C905330ZWu c905330ZWu = null;
        if (!z && (iStrategyService = (IStrategyService) ServiceManager.getService(IStrategyService.class)) != null && (factor$default = IStrategyService.DefaultImpls.getFactor$default(iStrategyService, str, this.LIZ, false, false, 12, null)) != null && (map = (Map) factor$default.getValue()) != null && (!map.isEmpty()) && !Intrinsics.areEqual(map, this.LIZ)) {
            String str3 = (String) map.get("svcEnable");
            if (str3 != null) {
                intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str3);
            } else {
                intOrNull = null;
            }
            String str4 = (String) map.get("svcDiscardMaxTemporalIdOffset");
            if (str4 != null) {
                intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(str4);
            } else {
                intOrNull2 = null;
            }
            String str5 = (String) map.get("svcDiscardInterval");
            if (str5 != null) {
                intOrNull3 = StringsKt__StringNumberConversionsKt.toIntOrNull(str5);
            } else {
                intOrNull3 = null;
            }
            if (intOrNull != null && (intOrNull.intValue() == 1 || intOrNull.intValue() == 0)) {
                if (intOrNull.intValue() != 1) {
                    z2 = false;
                }
                if (intOrNull2 != null) {
                    iIntValue = intOrNull2.intValue();
                } else {
                    iIntValue = 0;
                }
                if (intOrNull3 != null) {
                    iIntValue2 = intOrNull3.intValue();
                }
                c905330ZWu = new C905330ZWu(z2, iIntValue, iIntValue2);
            }
        }
        result.LJIIJJI = c905330ZWu;
    }
}
