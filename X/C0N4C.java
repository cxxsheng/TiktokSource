package X;

import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N4C, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0N4C {
    public final C590830Mze LIZ;
    public final Set<String> LIZIZ;

    public C0N4C(C590830Mze mallContext) {
        Intrinsics.checkNotNullParameter(mallContext, "mallContext");
        this.LIZ = mallContext;
        this.LIZIZ = Collections.synchronizedSet(new LinkedHashSet());
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00e8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(int r6, com.bytedance.android.shopping.mall.homepage.card.headercard.model.ToolVO r7, java.util.Map<java.lang.String, ? extends java.lang.Object> r8) {
        /*
            r5 = this;
            r0 = 12
            kotlin.Pair[] r3 = new kotlin.Pair[r0]
            r4 = 0
            if (r7 == 0) goto Lec
            java.lang.String r1 = r7.getTitle()
        Lb:
            java.lang.String r0 = "module_name"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
            r2 = 0
            r3[r2] = r0
            java.lang.String r1 = "module_type"
            java.lang.String r0 = "icon"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r0)
            r0 = 1
            r3[r0] = r1
            if (r7 == 0) goto Le8
            com.bytedance.android.shopping.mall.homepage.card.headercard.model.ToolVO$Corner r0 = r7.getCorner()
            if (r0 == 0) goto Le0
            com.bytedance.android.shopping.mall.homepage.card.headercard.model.ToolVO$Corner r0 = r7.getCorner()
            if (r0 == 0) goto Ldd
            java.lang.String r1 = r0.getText()
        L31:
            java.lang.String r0 = "notice_name"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
            r0 = 2
            r3[r0] = r1
            java.lang.String r1 = "position"
            java.lang.String r0 = "top"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r0)
            r0 = 3
            r3[r0] = r1
            java.lang.String r1 = "btm_index"
            java.lang.Integer r0 = java.lang.Integer.valueOf(r6)
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r0)
            r0 = 4
            r3[r0] = r1
            if (r7 == 0) goto Lda
            java.lang.String r1 = r7.getTitle()
        L58:
            java.lang.String r0 = "btm_desc"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
            r0 = 5
            r3[r0] = r1
            if (r7 == 0) goto Ld8
            java.lang.String r1 = r7.getTitle()
        L67:
            java.lang.String r0 = "btm_module_name"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
            r0 = 6
            r3[r0] = r1
            if (r7 == 0) goto Ld6
            java.lang.String r1 = r7.getComponentId()
        L76:
            java.lang.String r0 = "component_id"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
            r0 = 7
            r3[r0] = r1
            if (r7 == 0) goto L8b
            com.bytedance.android.shopping.mall.homepage.card.headercard.model.ToolVO$Corner r0 = r7.getCorner()
            if (r0 == 0) goto L8b
            java.lang.String r4 = r0.getType()
        L8b:
            com.bytedance.android.shopping.mall.homepage.card.headercard.model.CornerType r0 = com.bytedance.android.shopping.mall.homepage.card.headercard.model.CornerType.DOT
            java.lang.String r0 = r0.getValue()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.String r0 = "has_red_dot"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
            r0 = 8
            r3[r0] = r1
            java.lang.String r1 = "is_new_layout"
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r0)
            r0 = 9
            r3[r0] = r1
            java.lang.String r1 = "is_more_tool"
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r0)
            r0 = 10
            r3[r0] = r1
            r0 = -1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.String r0 = "relative_index"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
            r0 = 11
            r3[r0] = r1
            java.util.Map r0 = kotlin.collections.MapsKt.mutableMapOf(r3)
            LIZ(r5, r2, r0, r6, r8)
            return
        Ld6:
            r1 = r4
            goto L76
        Ld8:
            r1 = r4
            goto L67
        Lda:
            r1 = r4
            goto L58
        Ldd:
            r1 = r4
            goto L31
        Le0:
            if (r7 == 0) goto Le8
            java.lang.String r1 = r7.getBadge()
            if (r1 != 0) goto L31
        Le8:
            java.lang.String r1 = ""
            goto L31
        Lec:
            r1 = r4
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0N4C.LIZIZ(int, com.bytedance.android.shopping.mall.homepage.card.headercard.model.ToolVO, java.util.Map):void");
    }

    public static void LIZ(C0N4C c0n4c, boolean z, Map map, int i, Map map2) {
        String string;
        String string2;
        String string3;
        String str;
        String string4;
        c0n4c.getClass();
        Object obj = map2.get("enter_from");
        if (obj != null) {
            string = obj.toString();
        } else {
            string = null;
        }
        Object obj2 = map2.get("page_name");
        if (obj2 != null) {
            string2 = obj2.toString();
        } else {
            string2 = null;
        }
        Object obj3 = map2.get("previous_page");
        if (obj3 != null && (string4 = obj3.toString()) != null) {
            string = string4;
        }
        Object obj4 = map.get("component_id");
        if (obj4 == null || (string3 = obj4.toString()) == null) {
            string3 = "";
        }
        map.put("enter_from", string);
        map.put("page_name", string2);
        map.put("EVENT_ORIGIN_FEATURE", "TEMAI");
        map.put("previous_page", string);
        map.put("module_id", "tool_list");
        String strLIZIZ = C0N42.LIZIZ(i, string3, null);
        if (z) {
            str = "click_order_homepage_module_entrance";
        } else {
            str = "show_order_homepage_module_entrance";
        }
        C588530Mvw.LIZ(str, strLIZIZ, map, c0n4c.LIZ, map2, null);
    }
}
