package X;

import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.locallife.aweme.groupon.guesslike.contain.GuessLikeRecyclerView;
import com.bytedance.locallife.aweme.groupon.guesslike.view.viewmodel.GuessLikePageViewModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0baP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C983300baP extends AbstractC991100bmz {
    public static boolean LJ;
    public static String LJFF;
    public static String LJI;
    public final RecyclerView LIZJ;
    public volatile C792150Uva LIZLLL;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b7  */
    @Override // X.AbstractC991100bmz, X.InterfaceC991220bnB
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onPageResume() {
        /*
            r7 = this;
            X.0Uva r1 = r7.LIZLLL
            r6 = 0
            r3 = 0
            if (r1 == 0) goto Lb0
            int r0 = r1.LIZIZ
            X.0boi r2 = r7.LJ(r0)
            boolean r0 = r2 instanceof X.C992170boi
            if (r0 == 0) goto Lb0
            if (r2 == 0) goto Lb0
            com.bytedance.locallife.aweme.groupon.guesslike.data.ditoprotocol.GuessLikeNode r0 = r2.LIZIZ
            java.lang.String r4 = r0.LJIIIIZZ
            java.lang.String r0 = r1.LIZJ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 == 0) goto Lb0
            java.lang.String r4 = X.C983300baP.LJFF
            if (r4 == 0) goto L32
            com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeBizData r0 = r2.LJJI()
            if (r0 == 0) goto Lbd
            java.lang.String r0 = r0.getPoiId()
        L2c:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 != 0) goto L46
        L32:
            java.lang.String r4 = X.C983300baP.LJI
            if (r4 == 0) goto Lbb
            com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeBizData r0 = r2.LJJI()
            if (r0 == 0) goto Lb9
            java.lang.String r0 = r0.getProductId()
        L40:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 == 0) goto Lbb
        L46:
            r5 = 1
        L47:
            java.lang.StringBuilder r4 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "页面resume，cardPoiId = "
            r4.append(r0)
            com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeBizData r0 = r2.LJJI()
            if (r0 == 0) goto Lb7
            java.lang.String r0 = r0.getPoiId()
        L5a:
            r4.append(r0)
            java.lang.String r0 = ",cardProductId = "
            r4.append(r0)
            com.bytedance.locallife.aweme.groupon.guesslike.data.GuessLikeBizData r0 = r2.LJJI()
            if (r0 == 0) goto Lb5
            java.lang.String r0 = r0.getProductId()
        L6c:
            r4.append(r0)
            java.lang.String r0 = "。shoppingPoiId = "
            r4.append(r0)
            java.lang.String r0 = X.C983300baP.LJFF
            r4.append(r0)
            java.lang.String r0 = ", shoppingProductId = "
            r4.append(r0)
            java.lang.String r0 = X.C983300baP.LJI
            r4.append(r0)
            com.bytedance.memoryx.StringBuilderCache.release(r4)
            if (r5 != 0) goto Lb0
            java.lang.String r0 = r1.LIZLLL
            boolean r0 = X.C1009520cGh.LIZ(r0)
            if (r0 == 0) goto Lb0
            boolean r0 = r2 instanceof X.InterfaceC983310baQ
            if (r0 == 0) goto Lb0
            X.0baQ r2 = (X.InterfaceC983310baQ) r2
            java.lang.String r0 = r1.LIZLLL
            r2.LJIIIZ(r0)
            r2.LJIIZILJ()
            r2.LIZIZ()
            androidx.recyclerview.widget.RecyclerView r0 = r7.LIZJ
            androidx.recyclerview.widget.RecyclerView$Adapter r2 = r0.getAdapter()
            if (r2 == 0) goto Lb0
            int r1 = r1.LIZIZ
            java.lang.String r0 = "payload_update_recommend_after_click_data"
            r2.notifyItemChanged(r1, r0)
        Lb0:
            r7.LIZLLL = r3
            X.C983300baP.LJ = r6
            return
        Lb5:
            r0 = r3
            goto L6c
        Lb7:
            r0 = r3
            goto L5a
        Lb9:
            r0 = r3
            goto L40
        Lbb:
            r5 = 0
            goto L47
        Lbd:
            r0 = r3
            goto L2c
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C983300baP.onPageResume():void");
    }

    public final C992170boi LJ(int i) {
        List<C992170boi> list;
        GuessLikePageViewModel guessLikePageViewModel = this.LIZ.c;
        if (guessLikePageViewModel != null && (list = guessLikePageViewModel.f) != null) {
            return (C992170boi) ((ArrayList) list).get(i);
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C983300baP(GuessLikeRecyclerView recyclerView, C991430bnW guessLikeContext) {
        super(guessLikeContext);
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(guessLikeContext, "guessLikeContext");
        this.LIZJ = recyclerView;
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x018d, code lost:
    
        r3 = java.util.UUID.randomUUID().toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, "toString(...)");
        r16.LIZLLL = new X.C792150Uva(r3, r2, r18.LIZIZ.LJIIIIZZ);
        X.C983300baP.LJ = true;
        r2 = new java.util.LinkedHashMap();
        r0 = r16.LIZ.h;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x01b0, code lost:
    
        if (r0 == null) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x01b2, code lost:
    
        r0 = r0.U7();
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x01b6, code lost:
    
        if (r0 == null) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x01b8, code lost:
    
        r2.putAll(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x01bb, code lost:
    
        r2.put(com.bytedance.scene.Scene.SCENE_SERVICE, r16.LIZ.f2771m);
        r2.put("session_id", r16.LIZ.n);
        r0 = r16.LIZ.q;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x01d1, code lost:
    
        if (r0 == null) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x01d3, code lost:
    
        r2.putAll(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x01d6, code lost:
    
        r0 = kotlinx.coroutines.BuildersKt__Builders_commonKt.launch$default(kotlinx.coroutines.GlobalScope.INSTANCE, com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new com.bytedance.locallife.aweme.groupon.guesslike.biz.recommendafter.RecommendAfterClickPlugin$requestRecommend$3(r16, r4, r18, r11, r2, r3, null), 2, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x01ee, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x01ef, code lost:
    
        r11 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x015b, code lost:
    
        r4 = new X.C978500bSf(r13.intValue(), r8, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0164, code lost:
    
        r1 = LJ(r4.LIZIZ);
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x016c, code lost:
    
        if ((r1 instanceof X.InterfaceC983310baQ) == false) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x016e, code lost:
    
        r1 = (X.InterfaceC983310baQ) r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0170, code lost:
    
        if (r1 == null) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0176, code lost:
    
        if (r1.LJIIIIZZ() == null) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0178, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0179, code lost:
    
        r0 = r4.LIZJ;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x017b, code lost:
    
        if (r0 == null) goto L110;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0181, code lost:
    
        if (r0.intValue() <= 0) goto L110;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0183, code lost:
    
        r11 = LJ(r4.LIZJ.intValue());
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC991100bmz, X.InterfaceC991220bnB
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZIZ(android.view.View r17, X.C992170boi r18) {
        /*
            Method dump skipped, instructions count: 513
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C983300baP.LIZIZ(android.view.View, X.0boi):boolean");
    }
}
