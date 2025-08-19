package com.bytedance.android.bst.impl.inner;

import X.C1CYQ;
import android.view.View;
import com.bytedance.android.bst.api.ext.ExtKt;
import com.bytedance.android.bst.impl.boundview.BSTNode;
import com.bytedance.android.bst.impl.click.ClickCatchTask;
import com.bytedance.android.bst.impl.pipeline.Pipeline;
import com.bytedance.android.btm.api.bst.IBstInnerService;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS522S0200000_50;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class ErrorCodeReportKt {
    public static final void LIZLLL(ClickCatchTask clickCatchTask) {
        IBstInnerService.DefaultImpls.monitor$default(ExtKt.LJFF(), 5007, clickCatchTask.b, null, null, true, false, new ALambdaS934S0100000_50(clickCatchTask, 6), 44, null);
    }

    public static final void LJFF(ClickCatchTask clickCatchTask) {
        IBstInnerService.DefaultImpls.monitor$default(ExtKt.LJFF(), 5008, clickCatchTask.b, clickCatchTask.toString(), null, true, false, new ALambdaS934S0100000_50(clickCatchTask, 7), 40, null);
    }

    public static final void LJI(ClickCatchTask clickCatchTask) {
        IBstInnerService.DefaultImpls.monitor$default(ExtKt.LJFF(), 5000, clickCatchTask.b, null, null, true, false, new ALambdaS934S0100000_50(clickCatchTask, 8), 44, null);
    }

    public static final void LJII(ClickCatchTask clickCatchTask) {
        if (clickCatchTask.e) {
            IBstInnerService.DefaultImpls.monitor$default(ExtKt.LJFF(), 5004, clickCatchTask.b, clickCatchTask.toString(), null, true, false, new ALambdaS934S0100000_50(clickCatchTask, 9), 40, null);
        }
    }

    public static final void LIZJ(BSTNode bSTNode, C1CYQ c1cyq) {
        IBstInnerService.DefaultImpls.monitor$default(ExtKt.LJFF(), 5005, bSTNode.LJIILLIIL, bSTNode.toString(), null, true, false, new ALambdaS522S0200000_50(bSTNode, c1cyq, 2), 40, null);
    }

    public static final void LIZIZ(BSTNode bSTNode, C1CYQ c1cyq) {
        boolean z;
        IBstInnerService iBstInnerServiceLJFF = ExtKt.LJFF();
        String str = bSTNode.LJIILLIIL;
        String string = bSTNode.toString();
        if (c1cyq.LIZJ != null) {
            z = true;
        } else {
            z = false;
        }
        IBstInnerService.DefaultImpls.monitor$default(iBstInnerServiceLJFF, 5006, str, string, null, z, false, new ALambdaS522S0200000_50(bSTNode, c1cyq, 1), 40, null);
    }

    public static final void LJ(final boolean z, final ClickCatchTask clickCatchTask, final Pipeline pipeline) {
        IBstInnerService.DefaultImpls.monitor$default(ExtKt.LJFF(), 5002, clickCatchTask.b, clickCatchTask.toString(), null, clickCatchTask.e, false, new Function1<JSONObject, Unit>() { // from class: com.bytedance.android.bst.impl.inner.ErrorCodeReportKt$reportClickCannotFindNode$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x0060  */
            @Override // kotlin.jvm.functions.Function1
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(org.json.JSONObject r5) throws org.json.JSONException {
                /*
                    r4 = this;
                    org.json.JSONObject r5 = (org.json.JSONObject) r5
                    java.lang.String r1 = "bst_is_from_daemon"
                    boolean r0 = r2
                    r5.put(r1, r0)
                    com.bytedance.android.bst.impl.click.ClickCatchTask r0 = r3
                    android.view.View r1 = r0.a
                    java.lang.String r0 = "btm_bound"
                    com.bytedance.android.bst.impl.inner.ErrorCodeReportKt.LIZ(r1, r0, r5)
                    com.bytedance.android.bst.impl.click.ClickCatchTask r0 = r3
                    android.view.View r1 = r0.d
                    java.lang.String r0 = "send"
                    com.bytedance.android.bst.impl.inner.ErrorCodeReportKt.LIZ(r1, r0, r5)
                    com.bytedance.android.bst.impl.pipeline.Pipeline r3 = r4
                    java.lang.String r2 = "null"
                    if (r3 == 0) goto L60
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    android.app.Activity r0 = r3.LJJI
                    java.lang.Class r0 = r0.getClass()
                    java.lang.String r0 = r0.getName()
                    r1.append(r0)
                    java.lang.String r0 = "_"
                    r1.append(r0)
                    boolean r0 = r3.LJJII
                    if (r0 == 0) goto L5d
                    java.lang.String r0 = "Main"
                L3d:
                    r1.append(r0)
                    java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    if (r1 == 0) goto L60
                L46:
                    java.lang.String r0 = "bst_pipeline"
                    r5.put(r0, r1)
                    com.bytedance.android.bst.impl.pipeline.Pipeline r0 = r4
                    if (r0 == 0) goto L55
                    int r0 = r0.LJJIII
                    java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
                L55:
                    java.lang.String r0 = "bst_pipeline_index"
                    r5.put(r0, r2)
                    kotlin.Unit r0 = kotlin.Unit.INSTANCE
                    return r0
                L5d:
                    java.lang.String r0 = "Sub"
                    goto L3d
                L60:
                    r1 = r2
                    goto L46
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.bst.impl.inner.ErrorCodeReportKt$reportClickCannotFindNode$1.invoke(java.lang.Object):java.lang.Object");
            }
        }, 40, null);
    }

    public static final void LIZ(View view, String str, JSONObject jSONObject) {
        String strRelease;
        String strLJ;
        if (str.length() == 0) {
            strRelease = "";
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("_");
            strRelease = StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("bst_");
        sb2.append(strRelease);
        sb2.append("view_res_id");
        String strRelease2 = StringBuilderCache.release(sb2);
        String name = "null";
        if (view == null || (strLJ = ExtKt.LJ(view.getId())) == null) {
            strLJ = "null";
        }
        jSONObject.put(strRelease2, strLJ);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("bst_");
        sb3.append(strRelease);
        sb3.append("view_class");
        String strRelease3 = StringBuilderCache.release(sb3);
        if (view != null) {
            name = view.getClass().getName();
        }
        jSONObject.put(strRelease3, name);
    }
}
