package X;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.shopping.feed.event.FeedProductEventTracker;
import com.bytedance.android.shopping.feed.event.goodprice.enums.LocationType;
import com.bytedance.android.shopping.feed.view.GoodPriceStrip;
import com.bytedance.android.shopping.widget.RemoteRoundImageView;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DIV, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DIV extends C341030DIk {
    public final ECDraweeView a;
    public final FrameLayout b;
    public final ECDraweeView c;
    public final FrameLayout d;
    public final View e;
    public final RemoteRoundImageView f;
    public final GoodPriceStrip g;
    public final FrameLayout h;
    public final ImageView i;

    /* JADX WARN: Removed duplicated region for block: B:5:0x0004  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void i2(X.C0DE8 r7) {
        /*
            r6 = this;
            r5 = 0
            if (r7 == 0) goto L4
            goto L6
        L4:
            r1 = r5
            goto L17
        L6:
            java.lang.String r2 = r7.LJJIIZI     // Catch: java.lang.Throwable -> L1b
            if (r2 == 0) goto L4
            com.google.gson.Gson r1 = new com.google.gson.Gson     // Catch: java.lang.Throwable -> L1b
            r1.<init>()     // Catch: java.lang.Throwable -> L1b
            java.lang.Class<X.0DIa> r0 = X.C340930DIa.class
            java.lang.Object r1 = r1.fromJson(r2, r0)     // Catch: java.lang.Throwable -> L1b
            X.0DIa r1 = (X.C340930DIa) r1     // Catch: java.lang.Throwable -> L1b
        L17:
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L1b
            goto L2e
        L1b:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.sh.inf6.v.mai33"
            java.lang.String r2 = "ugoo1pri1str13"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r1)
        L2e:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 != 0) goto L35
            r5 = r1
        L35:
            X.0DIa r5 = (X.C340930DIa) r5
            if (r5 == 0) goto L4a
            com.bytedance.android.shopping.feed.view.GoodPriceStrip r1 = r6.g
            X.0DIU r0 = new X.0DIU
            r0.<init>(r6, r7)
            r1.LIZ(r0, r5)
            com.bytedance.android.shopping.feed.view.GoodPriceStrip r1 = r6.g
            r0 = 0
            r1.setVisibility(r0)
            return
        L4a:
            com.bytedance.android.shopping.feed.view.GoodPriceStrip r1 = r6.g
            r0 = 8
            r1.setVisibility(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0DIV.i2(X.0DE8):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0DIV(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.image);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (ECDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.lgx);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.lf__res_0x7f0a4dcb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.c = (ECDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.lf_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.d = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.gdn);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.e = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.a6a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.f = (RemoteRoundImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.j6o);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.g = (GoodPriceStrip) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.kkc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.h = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.kj_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.i = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
    }

    public static void h2(C0DE8 c0de8, C340930DIa c340930DIa, String str) {
        String str2;
        Map<String, String> map;
        C0DIY c0diy;
        String strLIZIZ;
        String jSONString = ECHybridGsonUtilKt.toJSONString(CollectionsKt__CollectionsKt.emptyList());
        List<C0DIY> listLIZ = c340930DIa.LIZ();
        String str3 = null;
        if (listLIZ != null && (c0diy = (C0DIY) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZ)) != null && (strLIZIZ = c0diy.LIZIZ()) != null && strLIZIZ.length() != 0) {
            jSONString = ECHybridGsonUtilKt.toJSONString(CollectionsKt__CollectionsJVMKt.listOf(strLIZIZ));
        }
        FeedProductEventTracker feedProductEventTracker = FeedProductEventTracker.LIZ;
        String type = LocationType.INFLOW_MAIN_CARD_TAG.getType();
        if (c0de8 != null && (map = c0de8.LJJIJ) != null) {
            str2 = map.get("sim_product_id");
        } else {
            str2 = null;
            if (c0de8 != null) {
            }
            feedProductEventTracker.getClass();
            FeedProductEventTracker.LJJ(str, c0de8, jSONString, type, "c12364.d943130", str2, str3);
        }
        Map<String, String> map2 = c0de8.LJJIJ;
        if (map2 != null) {
            str3 = map2.get("request_id");
        }
        feedProductEventTracker.getClass();
        FeedProductEventTracker.LJJ(str, c0de8, jSONString, type, "c12364.d943130", str2, str3);
    }
}
