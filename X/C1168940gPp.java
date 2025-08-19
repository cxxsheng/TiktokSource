package X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.utility.UIUtils;
import com.lynx.tasm.TemplateData;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicDocument;
import kotlin.Pair;

/* renamed from: X.0gPp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1168940gPp {
    public static Pair<Integer, C1168950gPq> LIZ;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0037 A[Catch: all -> 0x0093, TryCatch #0 {all -> 0x0093, blocks: (B:5:0x0012, B:7:0x0016, B:9:0x002b, B:10:0x0037, B:12:0x0053, B:14:0x0059, B:18:0x0064, B:22:0x006e, B:25:0x0075), top: B:35:0x0012 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C1168950gPq LIZ(androidx.fragment.app.FragmentActivity r9) {
        /*
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            boolean r0 = com.ss.android.ugc.aweme.search.utils.DynamicTool.LIZIZ()
            r2 = 0
            java.lang.String r5 = "qqq#getActivityProps"
            if (r0 == 0) goto L12
            com.lynx.tasm.base.TraceEvent.beginSection(r2, r5)
        L12:
            kotlin.Pair<java.lang.Integer, X.0gPq> r0 = X.C1168940gPp.LIZ     // Catch: java.lang.Throwable -> L93
            if (r0 == 0) goto L37
            int r1 = r9.hashCode()     // Catch: java.lang.Throwable -> L93
            kotlin.Pair<java.lang.Integer, X.0gPq> r0 = X.C1168940gPp.LIZ     // Catch: java.lang.Throwable -> L93
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)     // Catch: java.lang.Throwable -> L93
            java.lang.Object r0 = r0.getFirst()     // Catch: java.lang.Throwable -> L93
            java.lang.Number r0 = (java.lang.Number) r0     // Catch: java.lang.Throwable -> L93
            int r0 = r0.intValue()     // Catch: java.lang.Throwable -> L93
            if (r1 != r0) goto L37
            kotlin.Pair<java.lang.Integer, X.0gPq> r0 = X.C1168940gPp.LIZ     // Catch: java.lang.Throwable -> L93
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)     // Catch: java.lang.Throwable -> L93
            java.lang.Object r8 = r0.getSecond()     // Catch: java.lang.Throwable -> L93
            X.0gPq r8 = (X.C1168950gPq) r8     // Catch: java.lang.Throwable -> L93
            goto L89
        L37:
            com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel$Companion r0 = com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel.Companion     // Catch: java.lang.Throwable -> L93
            r0.getClass()     // Catch: java.lang.Throwable -> L93
            com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel r0 = com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel.Companion.LIZIZ(r9)     // Catch: java.lang.Throwable -> L93
            java.lang.String r7 = r0.jl1()     // Catch: java.lang.Throwable -> L93
            int r0 = com.ss.android.ugc.aweme.base.utils.KeyboardUtils.getKeyBoardHeightInPx()     // Catch: java.lang.Throwable -> L93
            float r0 = (float) r0     // Catch: java.lang.Throwable -> L93
            int r6 = com.bytedance.common.utility.UIUtils.px2dip(r9, r0)     // Catch: java.lang.Throwable -> L93
            android.content.res.Resources r0 = r9.getResources()     // Catch: java.lang.Throwable -> L93
            if (r0 == 0) goto L60
            android.content.res.Configuration r0 = r0.getConfiguration()     // Catch: java.lang.Throwable -> L93
            if (r0 == 0) goto L60
            int r0 = r0.orientation     // Catch: java.lang.Throwable -> L93
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L93
            goto L61
        L60:
            r0 = 0
        L61:
            r4 = 1
            if (r0 == 0) goto L6d
            int r1 = r0.intValue()     // Catch: java.lang.Throwable -> L93
            r0 = 2
            if (r1 != r0) goto L6d
            r1 = 1
            goto L6e
        L6d:
            r1 = 0
        L6e:
            boolean r0 = X.C0HHR.LIZIZ(r9)     // Catch: java.lang.Throwable -> L93
            if (r0 != 0) goto L75
            r4 = 0
        L75:
            X.0gPq r8 = new X.0gPq     // Catch: java.lang.Throwable -> L93
            r8.<init>(r7, r6, r1, r4)     // Catch: java.lang.Throwable -> L93
            kotlin.Pair r1 = new kotlin.Pair     // Catch: java.lang.Throwable -> L93
            int r0 = r9.hashCode()     // Catch: java.lang.Throwable -> L93
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L93
            r1.<init>(r0, r8)     // Catch: java.lang.Throwable -> L93
            X.C1168940gPp.LIZ = r1     // Catch: java.lang.Throwable -> L93
        L89:
            boolean r0 = com.ss.android.ugc.aweme.search.utils.DynamicTool.LIZIZ()
            if (r0 == 0) goto L92
            com.lynx.tasm.base.TraceEvent.endSection(r2, r5)
        L92:
            return r8
        L93:
            r1 = move-exception
            boolean r0 = com.ss.android.ugc.aweme.search.utils.DynamicTool.LIZIZ()
            if (r0 == 0) goto L9d
            com.lynx.tasm.base.TraceEvent.endSection(r2, r5)
        L9d:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1168940gPp.LIZ(androidx.fragment.app.FragmentActivity):X.0gPq");
    }

    public static void LIZIZ(TemplateData templateData, DynamicDocument dynamicDocument) {
        FragmentActivity fragmentActivity;
        int screenHeight;
        if (templateData == null || dynamicDocument == null) {
            return;
        }
        Context context = dynamicDocument.a;
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            View view = (View) dynamicDocument.LIZ("parentView");
            if (view != null) {
                screenHeight = view.getHeight();
            } else {
                screenHeight = (ScreenUtils.getScreenHeight(fragmentActivity) - ScreenUtils.getStatusBarHeight()) - ScreenUtils.getNavigationBarHeight(fragmentActivity);
            }
            C1168950gPq c1168950gPqLIZ = LIZ(fragmentActivity);
            int iPx2dip = UIUtils.px2dip(fragmentActivity, screenHeight);
            templateData.put("isKeyBoardShow", c1168950gPqLIZ.LIZ);
            templateData.put("keyBoardHeight", Integer.valueOf(c1168950gPqLIZ.LIZIZ));
            templateData.put("isLandscape", Integer.valueOf(c1168950gPqLIZ.LIZJ));
            templateData.put("isAccessibility", Integer.valueOf(c1168950gPqLIZ.LIZLLL));
            templateData.put("pageSafeHeight", Integer.valueOf(iPx2dip));
        }
    }
}
