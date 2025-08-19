package X;

import com.bytedance.android.live.openplatform.impl.base.perf.PerformanceScene;
import com.bytedance.android.live.openplatform.impl.miniappanchor.choose.scope.MiniAppChooseScope;
import com.bytedance.scene.Scene;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0oE5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1469180oE5 implements C07VH {
    public final MiniAppChooseScope a;
    public boolean b;
    public boolean c;
    public boolean d;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
        LIZIZ(this, "cancel", null, null, 14);
    }

    public C1469180oE5(MiniAppChooseScope scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.a = scope;
        this.c = true;
        this.d = true;
    }

    public final void LIZLLL(boolean z) {
        if (z) {
            if (this.c) {
                this.c = false;
                C1470070oFW c1470070oFW = (C1470070oFW) C1468990oDm.LIZIZ(this.a, C1470070oFW.class);
                if (c1470070oFW != null) {
                    C1470080oFX c1470080oFXLIZIZ = C1473370oKq.LIZIZ(PerformanceScene.CHOOSE_PAGE_LIST);
                    c1470080oFXLIZIZ.LIZIZ();
                    c1470070oFW.LJI(c1470080oFXLIZIZ.LIZLLL("view_created", "start"), c1470080oFXLIZIZ.LIZLLL("list_request_data_end", "list_request_data_begin"), c1470080oFXLIZIZ.LIZLLL("finish", "start"), "miniapp", c1470080oFXLIZIZ.LJIIIIZZ(""));
                    return;
                }
                return;
            }
            return;
        }
        if (!this.d) {
            return;
        }
        this.d = false;
        C1470070oFW c1470070oFW2 = (C1470070oFW) C1468990oDm.LIZIZ(this.a, C1470070oFW.class);
        if (c1470070oFW2 == null) {
            return;
        }
        C1470080oFX c1470080oFXLIZIZ2 = C1473370oKq.LIZIZ(PerformanceScene.CHOOSE_PAGE_LYNX);
        c1470080oFXLIZIZ2.LIZIZ();
        c1470070oFW2.LJI(c1470080oFXLIZIZ2.LIZLLL("view_created", "start"), c1470080oFXLIZIZ2.LIZLLL("list_request_data_end", "list_request_data_begin"), c1470080oFXLIZIZ2.LIZLLL("finish", "start"), "promotion_task", c1470080oFXLIZIZ2.LJIIIIZZ(""));
    }

    public static void LIZJ(String mpId, String enterPosition, boolean z, Integer num, String str) {
        Intrinsics.checkNotNullParameter(mpId, "mpId");
        Intrinsics.checkNotNullParameter(enterPosition, "enterPosition");
        C2359291HGy.LIZLLL().sendLogWithPrefixCheck("mp_show", false, LIZ(mpId, enterPosition, z, num, str), new Object[0]);
    }

    public static void LIZIZ(C1469180oE5 c1469180oE5, String stage, String stageDesc, String pageType, int i) {
        if ((i & 2) != 0) {
            stageDesc = "";
        }
        if ((i & 8) != 0) {
            pageType = "";
        }
        c1469180oE5.getClass();
        Intrinsics.checkNotNullParameter(stage, "stage");
        Intrinsics.checkNotNullParameter(stageDesc, "stageDesc");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        int iHashCode = stage.hashCode();
        if (iHashCode == -1867169789 ? stage.equals("success") : !(iHashCode == -1367724422 ? !stage.equals("cancel") : !(iHashCode == 3135262 && stage.equals("fail")))) {
            if (c1469180oE5.b) {
                return;
            } else {
                c1469180oE5.b = true;
            }
        }
        C1439540nSH.LIZIZ("native", stage, stageDesc, pageType, null);
    }

    public static Map LIZ(String str, String str2, boolean z, Integer num, String str3) {
        String str4;
        Pair[] pairArr = new Pair[9];
        pairArr[0] = TuplesKt.to("mp_id", str);
        pairArr[1] = TuplesKt.to("_param_for_special", "micro_app");
        pairArr[2] = TuplesKt.to(Scene.SCENE_SERVICE, "023009");
        pairArr[3] = TuplesKt.to("launch_from", "live");
        pairArr[4] = TuplesKt.to("location", "preview");
        pairArr[5] = TuplesKt.to("enter_position", str2);
        pairArr[6] = TuplesKt.to("entrance_form", "solid_entrance");
        pairArr[7] = TuplesKt.to("enter_from_merge", "live_take_page");
        if (z) {
            str4 = "in_live";
        } else {
            str4 = "before_live";
        }
        pairArr[8] = TuplesKt.to("live_status", str4);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        if (str3 != null && !StringsKt__StringsKt.isBlank(str3)) {
            mapMutableMapOf.put("recommend_reason", str3);
        }
        if (num != null) {
            num.intValue();
            mapMutableMapOf.put("bind_mp_order", num.toString());
        }
        return mapMutableMapOf;
    }
}
