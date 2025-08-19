package X;

import android.app.Activity;
import android.content.Context;
import com.bytedance.android.live.recharge.order.BusinessType;
import com.bytedance.android.live.recharge.order.Order;
import com.bytedance.android.live.recharge.panel.RechargeBizScene;
import com.bytedance.android.live.recharge.platform.model.NoPasswordPayType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONObject;

/* renamed from: X.17lC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21163917lC {
    public static Order LIZ(AbstractC21156117jw deal, Context context, HashMap extra, C21155217jn c21155217jn, boolean z, int i, boolean z2, boolean z3, long j, String str, NoPasswordPayType noPasswordPayType, String oneStepPayScene, JSONObject bizExtra) {
        String str2;
        Object obj;
        Object obj2;
        String str3;
        String str4;
        String str5;
        int i2;
        RechargeBizScene rechargeBizScene;
        String str6;
        C21181417o1 c21181417o1;
        NoPasswordPayType noPasswordPayType2 = noPasswordPayType;
        Context context2 = context;
        Intrinsics.checkNotNullParameter(deal, "deal");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(oneStepPayScene, "oneStepPayScene");
        Intrinsics.checkNotNullParameter(bizExtra, "bizExtra");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("submitOrder promotionId: ");
        sb.append(str);
        C20878916gK.LJ("ttlive_recharge", StringBuilderCache.release(sb));
        extra.put("given_scores", String.valueOf(deal.LJII()));
        String str7 = "";
        if (c21155217jn == null || (str2 = c21155217jn.LJIILIIL) == null) {
            str2 = "";
        }
        extra.put("session_id", str2);
        extra.put("default_id", String.valueOf(j));
        long jLIZIZ = deal.LIZIZ();
        long jLJIILJJIL = deal.LIZJ().LJIILJJIL();
        String str8 = ProfileManager.VERSION;
        if (jLIZIZ != jLJIILJJIL) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        extra.put("is_recommend_package", obj);
        if (c21155217jn == null || (c21181417o1 = c21155217jn.LJIIJ) == null || c21181417o1.LIZJ != 1 || c21155217jn.LIZLLL == 0) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        extra.put("is_vipopen_package", obj2);
        if (!C21105217bj.LIZ().LIZ()) {
            str8 = "0";
        }
        extra.put("counter_opt_enable", str8);
        if (c21155217jn == null || (str3 = c21155217jn.LJIIJJI) == null) {
            str3 = "";
        }
        extra.put("promotion_source", str3);
        extra.put("diamond_extra_safe", deal.LIZJ().LJ());
        if (str != null) {
            extra.put("promotion_id", str);
        }
        C21166217lZ c21166217lZ = new C21166217lZ(extra);
        if (c21155217jn == null || (str4 = c21155217jn.LIZJ) == null) {
            str4 = "";
        }
        c21166217lZ.LJIIIIZZ(str4);
        if (c21155217jn == null || (str5 = c21155217jn.LJII) == null) {
            str5 = "";
        }
        c21166217lZ.LJI(str5);
        if (c21155217jn != null && (str6 = c21155217jn.LIZIZ) != null) {
            str7 = str6;
        }
        c21166217lZ.LJ(str7);
        if (c21155217jn != null) {
            Map<String, String> map = c21155217jn.LJIIL;
            if (map != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    C460901k4.LIZ(bizExtra, entry.getKey(), entry.getValue());
                }
            }
            if (!C17QO.LIZJ(c21155217jn) && !C17QO.LIZ(c21155217jn)) {
                if (C17QO.LIZIZ()) {
                    rechargeBizScene = RechargeBizScene.SCENE_PK_NOPASSWORD;
                } else {
                    rechargeBizScene = RechargeBizScene.SCENE_NORMAL;
                }
            } else {
                rechargeBizScene = RechargeBizScene.SCENE_FANS_NOPASSWORD;
            }
            C460901k4.LIZ(bizExtra, "biz_scene", String.valueOf(rechargeBizScene.getScene()));
        }
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("recharge_channel", C21179017nd.LIZ(c21155217jn).LIZ()));
        int i3 = -1;
        if (c21155217jn != null) {
            i2 = c21155217jn.LJI;
            i3 = c21155217jn.LJFF;
        } else {
            i2 = -1;
        }
        if (noPasswordPayType2 == null) {
            noPasswordPayType2 = NoPasswordPayType.NOT_USE_NO_PASSWORD;
        }
        C21167817lp c21167817lp = new C21167817lp(c21166217lZ, oneStepPayScene, z, i, z2, z3, i2, i3, bizExtra, noPasswordPayType2, mapMutableMapOf, 2048);
        InterfaceC21154717ji interfaceC21154717jiLIZIZ = C21163017l3.LIZIZ();
        Intrinsics.checkNotNullParameter(interfaceC21154717jiLIZIZ, "<this>");
        C21160917ki c21160917ki = (C21160917ki) interfaceC21154717jiLIZIZ.LJIIIZ(Reflection.getOrCreateKotlinClass(C21160917ki.class));
        if (!(context2 instanceof Activity)) {
            context2 = null;
        }
        c21160917ki.LIZIZ(context2);
        return C21160317kc.LJII(C21163017l3.LIZIZ()).LJIJ(deal, c21167817lp, BusinessType.Generic);
    }
}
