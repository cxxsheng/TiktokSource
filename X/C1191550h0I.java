package X;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0h0I, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1191550h0I {
    public static String LIZ(Context context, String str) {
        if (Intrinsics.areEqual(str, "general_search") || !Intrinsics.areEqual(str, "poi")) {
            return "general_search";
        }
        if (C1168140gOX.LJJIFFI(context)) {
            return "life_mall_channel_search";
        }
        return "search_result";
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004d A[Catch: Exception -> 0x008e, TryCatch #0 {Exception -> 0x008e, blocks: (B:16:0x0030, B:20:0x003d, B:21:0x0041, B:23:0x004d, B:24:0x004f, B:26:0x0058, B:28:0x005c, B:29:0x0060), top: B:35:0x0030 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(com.ss.android.ugc.aweme.kiwi.presenter.QContext r7, java.lang.String r8, java.lang.String r9, java.lang.String r10) {
        /*
            java.lang.String r2 = "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.ai.specificbiz.mob.AiChatButtonEvent"
            java.lang.String r0 = "buttonType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            r3 = 0
            if (r7 == 0) goto L2e
            androidx.fragment.app.FragmentActivity r0 = r7.activity()
        Le:
            X.0gIs r0 = X.C1168140gOX.LJIJI(r0)
            com.ss.android.ugc.aweme.search.model.SearchEnterParam r6 = r0.a
            if (r7 == 0) goto L29
            com.ss.android.ugc.aweme.kiwi.ui.QUIManager r0 = r7.getUiManager()
            if (r0 == 0) goto L29
            androidx.fragment.app.Fragment r5 = r0.getFragment()
        L20:
            android.content.Context r0 = r7.context()
        L24:
            java.lang.String r1 = LIZ(r0, r10)
            goto L30
        L29:
            r5 = r3
            if (r7 != 0) goto L20
            r0 = r3
            goto L24
        L2e:
            r0 = r3
            goto Le
        L30:
            com.ss.android.ugc.aweme.search.ai.specificbiz.mob.AiChatButtonClickEvent r4 = new com.ss.android.ugc.aweme.search.ai.specificbiz.mob.AiChatButtonClickEvent     // Catch: java.lang.Exception -> L8e
            r4.<init>()     // Catch: java.lang.Exception -> L8e
            r4.LJJIJIIJI(r1)     // Catch: java.lang.Exception -> L8e
            if (r6 == 0) goto L3b
            goto L3d
        L3b:
            r0 = r3
            goto L41
        L3d:
            java.lang.String r0 = r6.getGroupId()     // Catch: java.lang.Exception -> L8e
        L41:
            r4.LJJIJIL(r0)     // Catch: java.lang.Exception -> L8e
            r4.LJLJL(r1)     // Catch: java.lang.Exception -> L8e
            X.0YYz r0 = X.C880410YYy.LIZ(r5)     // Catch: java.lang.Exception -> L8e
            if (r0 == 0) goto L8b
            java.lang.String r0 = r0.a     // Catch: java.lang.Exception -> L8e
        L4f:
            r4.LJJLL(r0)     // Catch: java.lang.Exception -> L8e
            X.0Z14 r0 = X.C0YSH.LIZ(r5)     // Catch: java.lang.Exception -> L8e
            if (r0 == 0) goto L60
            com.ss.android.ugc.aweme.search.model.SearchResultParam r0 = r0.a     // Catch: java.lang.Exception -> L8e
            if (r0 == 0) goto L60
            java.lang.String r3 = r0.getKeyword()     // Catch: java.lang.Exception -> L8e
        L60:
            r4.LJJZ(r3)     // Catch: java.lang.Exception -> L8e
            java.lang.String r0 = "button_type"
            r4.LJJI(r0, r8)     // Catch: java.lang.Exception -> L8e
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4, r2)     // Catch: java.lang.Exception -> L8e
            java.lang.String r0 = "click_detail"
            r4.LJJI(r0, r9)     // Catch: java.lang.Exception -> L8e
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4, r2)     // Catch: java.lang.Exception -> L8e
            com.bytedance.android.btm.api.BtmSDK r3 = com.bytedance.android.btm.api.BtmSDK.INSTANCE     // Catch: java.lang.Exception -> L8e
            java.lang.String r2 = "c753915.d0"
            com.bytedance.android.btm.api.model.PageFinder r1 = com.bytedance.android.btm.api.model.PageFinder.via(r5)     // Catch: java.lang.Exception -> L8e
            java.lang.String r0 = "via(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Exception -> L8e
            java.util.Map r0 = r3.createReportParams(r2, r1)     // Catch: java.lang.Exception -> L8e
            r4.LJJIIZ(r0)     // Catch: java.lang.Exception -> L8e
            r4.post()     // Catch: java.lang.Exception -> L8e
            goto L8d
        L8b:
            r0 = r3
            goto L4f
        L8d:
            return
        L8e:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.sea.ai.specificbiz.bi.mix1.searchfloat.SearchAiBottomMob"
            java.lang.String r2 = "mcl"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.String r0 = "SearchAiBottomMob mobClick"
            com.bytedance.crash.Ensure.ensureNotReachHere(r4, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1191550h0I.LIZIZ(com.ss.android.ugc.aweme.kiwi.presenter.QContext, java.lang.String, java.lang.String, java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004d A[Catch: Exception -> 0x008e, TryCatch #0 {Exception -> 0x008e, blocks: (B:16:0x0030, B:20:0x003d, B:21:0x0041, B:23:0x004d, B:24:0x004f, B:26:0x0058, B:28:0x005c, B:29:0x0060), top: B:35:0x0030 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(com.ss.android.ugc.aweme.kiwi.presenter.QContext r7, java.lang.String r8, java.lang.String r9, java.lang.String r10) {
        /*
            java.lang.String r2 = "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.ai.specificbiz.mob.AiChatButtonEvent"
            java.lang.String r0 = "buttonType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            r3 = 0
            if (r7 == 0) goto L2e
            androidx.fragment.app.FragmentActivity r0 = r7.activity()
        Le:
            X.0gIs r0 = X.C1168140gOX.LJIJI(r0)
            com.ss.android.ugc.aweme.search.model.SearchEnterParam r6 = r0.a
            if (r7 == 0) goto L29
            com.ss.android.ugc.aweme.kiwi.ui.QUIManager r0 = r7.getUiManager()
            if (r0 == 0) goto L29
            androidx.fragment.app.Fragment r5 = r0.getFragment()
        L20:
            android.content.Context r0 = r7.context()
        L24:
            java.lang.String r1 = LIZ(r0, r10)
            goto L30
        L29:
            r5 = r3
            if (r7 != 0) goto L20
            r0 = r3
            goto L24
        L2e:
            r0 = r3
            goto Le
        L30:
            com.ss.android.ugc.aweme.search.ai.specificbiz.mob.AiChatButtonShowEvent r4 = new com.ss.android.ugc.aweme.search.ai.specificbiz.mob.AiChatButtonShowEvent     // Catch: java.lang.Exception -> L8e
            r4.<init>()     // Catch: java.lang.Exception -> L8e
            r4.LJJIJIIJI(r1)     // Catch: java.lang.Exception -> L8e
            if (r6 == 0) goto L3b
            goto L3d
        L3b:
            r0 = r3
            goto L41
        L3d:
            java.lang.String r0 = r6.getGroupId()     // Catch: java.lang.Exception -> L8e
        L41:
            r4.LJJIJIL(r0)     // Catch: java.lang.Exception -> L8e
            r4.LJLJL(r1)     // Catch: java.lang.Exception -> L8e
            X.0YYz r0 = X.C880410YYy.LIZ(r5)     // Catch: java.lang.Exception -> L8e
            if (r0 == 0) goto L8b
            java.lang.String r0 = r0.a     // Catch: java.lang.Exception -> L8e
        L4f:
            r4.LJJLL(r0)     // Catch: java.lang.Exception -> L8e
            X.0Z14 r0 = X.C0YSH.LIZ(r5)     // Catch: java.lang.Exception -> L8e
            if (r0 == 0) goto L60
            com.ss.android.ugc.aweme.search.model.SearchResultParam r0 = r0.a     // Catch: java.lang.Exception -> L8e
            if (r0 == 0) goto L60
            java.lang.String r3 = r0.getKeyword()     // Catch: java.lang.Exception -> L8e
        L60:
            r4.LJJZ(r3)     // Catch: java.lang.Exception -> L8e
            java.lang.String r0 = "button_type"
            r4.LJJI(r0, r8)     // Catch: java.lang.Exception -> L8e
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4, r2)     // Catch: java.lang.Exception -> L8e
            java.lang.String r0 = "click_detail"
            r4.LJJI(r0, r9)     // Catch: java.lang.Exception -> L8e
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4, r2)     // Catch: java.lang.Exception -> L8e
            com.bytedance.android.btm.api.BtmSDK r3 = com.bytedance.android.btm.api.BtmSDK.INSTANCE     // Catch: java.lang.Exception -> L8e
            java.lang.String r2 = "c753915.d0"
            com.bytedance.android.btm.api.model.PageFinder r1 = com.bytedance.android.btm.api.model.PageFinder.via(r5)     // Catch: java.lang.Exception -> L8e
            java.lang.String r0 = "via(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Exception -> L8e
            java.util.Map r0 = r3.createReportParams(r2, r1)     // Catch: java.lang.Exception -> L8e
            r4.LJJIIZ(r0)     // Catch: java.lang.Exception -> L8e
            r4.post()     // Catch: java.lang.Exception -> L8e
            goto L8d
        L8b:
            r0 = r3
            goto L4f
        L8d:
            return
        L8e:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.sea.ai.specificbiz.bi.mix1.searchfloat.SearchAiBottomMob"
            java.lang.String r2 = "ms"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.String r0 = "SearchAiBottomMob mobShow"
            com.bytedance.crash.Ensure.ensureNotReachHere(r4, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1191550h0I.LIZJ(com.ss.android.ugc.aweme.kiwi.presenter.QContext, java.lang.String, java.lang.String, java.lang.String):void");
    }
}
