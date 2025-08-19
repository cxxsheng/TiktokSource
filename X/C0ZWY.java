package X;

import androidx.lifecycle.LiveData;
import com.bytedance.android.live.strategy.api.IStrategyService;
import com.bytedance.android.live.utility.ServiceManager;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZWY, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZWY implements C0ZWO {
    public static final C905170ZWe LIZIZ = new InterfaceC905240ZWl() { // from class: X.0ZWe
        @Override // X.InterfaceC905240ZWl
        public final C0ZWO create() {
            return new C0ZWY();
        }
    };
    public final Map<String, Object> LIZ = MapsKt__MapsKt.emptyMap();

    @Override // X.C0ZWO
    public final void LIZ(C0ZWK params, C0ZWQ result) {
        String str;
        boolean z;
        IStrategyService iStrategyService;
        LiveData factor$default;
        Map map;
        Float fValueOf;
        Integer numValueOf;
        Float fValueOf2;
        Integer numValueOf2;
        Double d;
        Double d2;
        Double d3;
        Double d4;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(result, "result");
        String str2 = params.LIZJ;
        if (Intrinsics.areEqual(str2, "inner_draw")) {
            str = "inner_draw_player_speed_range_params";
        } else if (Intrinsics.areEqual(str2, "feed_preview")) {
            str = "preview_player_speed_range_params";
        } else {
            str = "";
        }
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        C906120ZZv c906120ZZv = null;
        if (!z && (iStrategyService = (IStrategyService) ServiceManager.getService(IStrategyService.class)) != null && (factor$default = IStrategyService.DefaultImpls.getFactor$default(iStrategyService, str, this.LIZ, false, false, 12, null)) != null && (map = (Map) factor$default.getValue()) != null && (!map.isEmpty()) && !Intrinsics.areEqual(map, this.LIZ)) {
            Object obj = map.get("upRatio");
            if ((obj instanceof Double) && (d4 = (Double) obj) != null) {
                fValueOf = Float.valueOf((float) d4.doubleValue());
            } else {
                fValueOf = null;
            }
            Object obj2 = map.get("upBuffer");
            if ((obj2 instanceof Double) && (d3 = (Double) obj2) != null) {
                numValueOf = Integer.valueOf((int) d3.doubleValue());
            } else {
                numValueOf = null;
            }
            Object obj3 = map.get("downRatio");
            if ((obj3 instanceof Double) && (d2 = (Double) obj3) != null) {
                fValueOf2 = Float.valueOf((float) d2.doubleValue());
            } else {
                fValueOf2 = null;
            }
            Object obj4 = map.get("downBuffer");
            if ((obj4 instanceof Double) && (d = (Double) obj4) != null) {
                numValueOf2 = Integer.valueOf((int) d.doubleValue());
            } else {
                numValueOf2 = null;
            }
            if (fValueOf != null && numValueOf != null && fValueOf2 != null && numValueOf2 != null && fValueOf.floatValue() > 0.0f && fValueOf2.floatValue() > 0.0f) {
                c906120ZZv = new C906120ZZv(fValueOf.floatValue(), fValueOf2.floatValue(), numValueOf.intValue(), numValueOf2.intValue());
            }
        }
        result.LJIIL = c906120ZZv;
    }
}
