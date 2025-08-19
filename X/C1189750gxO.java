package X;

import android.text.TextUtils;
import android.view.View;
import com.bytedance.dux.text.DuxTextView;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gxO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1189750gxO {
    public static final /* synthetic */ int LJFF = 0;
    public final View LIZ;
    public DuxTextView LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public String LJ;

    public final void LIZIZ() {
        this.LIZ.setVisibility(8);
    }

    public final void LIZLLL() {
        LIZIZ();
        this.LIZIZ = null;
    }

    public C1189750gxO(View contentView) {
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        this.LIZ = contentView;
    }

    public final void LIZJ(Map<String, String> map) {
        if (TextUtils.isEmpty(this.LIZJ)) {
            return;
        }
        C1909230zfq c1909230zfq = new C1909230zfq();
        if (map != null) {
            ((HashMap) c1909230zfq.LIZ).putAll(map);
        }
        c1909230zfq.LJ("enter_from", "product_page");
        c1909230zfq.LJ("enter_from_second", "product_page_search_bar");
        c1909230zfq.LJ("words_source", "search_bar_outer");
        c1909230zfq.LJ("words_position", "0");
        String str = this.LIZJ;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        c1909230zfq.LJ("words_content", str);
        String str3 = this.LIZLLL;
        if (str3 == null) {
            str3 = "";
        }
        c1909230zfq.LJ("group_id", str3);
        String str4 = this.LJ;
        if (str4 != null) {
            str2 = str4;
        }
        c1909230zfq.LIZLLL("impr_id", str2);
        Map<String, String> map2 = c1909230zfq.LIZ;
        Intrinsics.checkNotNullExpressionValue(map2, "eventMapBuilder.builder()");
        C1015280cPz.LIZJ("trending_words_show", map2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(android.content.Context r8, java.lang.String r9, java.lang.String r10, java.lang.String r11, kotlin.jvm.functions.Function1<? super android.view.View, kotlin.Unit> r12) {
        /*
            r7 = this;
            java.lang.String r0 = "onClickListener"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            if (r8 != 0) goto L8
            return
        L8:
            android.view.View r0 = r7.LIZ
            r4 = 0
            r0.setVisibility(r4)
            android.view.View r1 = r7.LIZ
            r0 = 2131377526(0x7f0a3d76, float:1.8375259E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            com.bytedance.dux.text.DuxTextView r1 = (com.bytedance.dux.text.DuxTextView) r1
            r6 = 0
            if (r1 == 0) goto L50
            r0 = 1097859072(0x41700000, float:15.0)
            X.C1111104Gc.LIZJ(r1, r0)
        L21:
            r7.LIZIZ = r1
            android.view.View r2 = r7.LIZ
            Y.ACListenerS40S0100000_2 r1 = new Y.ACListenerS40S0100000_2
            r0 = 1157(0x485, float:1.621E-42)
            r1.<init>(r12, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
            boolean r0 = r8 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto Lc2
            androidx.fragment.app.FragmentActivity r8 = (androidx.fragment.app.FragmentActivity) r8
            X.0gxK r3 = new X.0gxK
            r3.<init>(r4)
            java.lang.String r0 = "90186"
            r3.LIZ = r0
            boolean r0 = X.C028N.LIZ(r10)
            if (r0 == 0) goto L46
            r3.LJFF = r10
        L46:
            if (r9 == 0) goto La8
            boolean r1 = X.C028N.LIZ(r9)
            r0 = 1
            if (r1 != r0) goto La8
            goto L52
        L50:
            r1 = r6
            goto L21
        L52:
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L8c
            r4.<init>()     // Catch: java.lang.Throwable -> L8c
            java.lang.String r0 = "spu_id"
            r4.put(r0, r9)     // Catch: java.lang.Throwable -> L8c
            boolean r0 = android.text.TextUtils.isEmpty(r11)     // Catch: java.lang.Throwable -> L8c
            java.lang.String r2 = "poi_city"
            if (r0 != 0) goto L79
            X.16MH r0 = com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt.LJJIJL()     // Catch: java.lang.Throwable -> L8c
            java.util.Map r0 = r0.getDataForSearch(r11)     // Catch: java.lang.Throwable -> L8c
            java.lang.Object r1 = r0.get(r2)     // Catch: java.lang.Throwable -> L8c
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> L8c
            boolean r0 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Throwable -> L8c
            if (r0 != 0) goto L79
            goto L7b
        L79:
            java.lang.String r1 = ""
        L7b:
            boolean r0 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Throwable -> L8c
            if (r0 != 0) goto L84
            r4.put(r2, r1)     // Catch: java.lang.Throwable -> L8c
        L84:
            java.lang.String r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r4)     // Catch: java.lang.Throwable -> L8c
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L8c
            goto L9f
        L8c:
            r5 = move-exception
            java.lang.String r4 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.lo.pd.v.goo55"
            java.lang.String r0 = "resug1seawo"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r1, r0, r4, r2)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r5)
            kotlin.Result.m1866constructorimpl(r1)
        L9f:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 != 0) goto La6
            r6 = r1
        La6:
            java.lang.String r6 = (java.lang.String) r6
        La8:
            r3.LIZLLL = r6
            java.lang.String r0 = "poi_service"
            r3.LIZIZ = r0
            X.0gxN r2 = com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt.LJJJJJL()
            kotlin.jvm.internal.ALambdaS963S0100000_26 r1 = new kotlin.jvm.internal.ALambdaS963S0100000_26
            r0 = 0
            r1.<init>(r7, r0)
            r0 = 4
            kotlin.jvm.internal.AFLambdaS384S0000000_26 r0 = kotlin.jvm.internal.AFLambdaS384S0000000_26.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS384S0000000_26 r0 = (kotlin.jvm.internal.AFLambdaS384S0000000_26) r0
            r2.LJIIL(r8, r3, r1, r0)
        Lc2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1189750gxO.LIZ(android.content.Context, java.lang.String, java.lang.String, java.lang.String, kotlin.jvm.functions.Function1):void");
    }
}
