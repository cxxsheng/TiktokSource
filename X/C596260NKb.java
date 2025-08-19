package X;

import android.content.Context;
import android.graphics.Typeface;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.deepfeed.weights.common.ProductTextView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import defpackage.v2;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NKb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C596260NKb extends LinearLayout {
    public final SimpleDraweeView a;
    public final ProductTextView b;
    public final ProductTextView c;

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.deepfeed.wei.com.ProductRecommendView", "com_bytedance_android_shopping_deepfeed_weights_common_ProductRecommendView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C596260NKb(Context context) {
        int iLIZIZ;
        int iLIZIZ2;
        int iLIZIZ3;
        int iLIZIZ4;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        SimpleDraweeView simpleDraweeView = new SimpleDraweeView(context);
        setGravity(16);
        this.a = simpleDraweeView;
        ProductTextView productTextView = new ProductTextView(context, null, 6, 0);
        productTextView.setGravity(16);
        productTextView.setTextSize(1, 12.0f);
        productTextView.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        productTextView.setIncludeFontPadding(false);
        this.b = productTextView;
        ProductTextView productTextView2 = new ProductTextView(context, null, 6, 0);
        productTextView2.setGravity(16);
        productTextView2.setTextSize(1, 12.0f);
        productTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#B48352"));
        productTextView2.setIncludeFontPadding(false);
        ConcurrentHashMap<String, C0N47> concurrentHashMap = C0N46.LIZ;
        Context context2 = productTextView2.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        Typeface typefaceLIZLLL = C0N46.LIZLLL("DouyinSansBold.otf", 400, context2);
        if (typefaceLIZLLL != null) {
            productTextView2.setTypeface(typefaceLIZLLL);
        }
        productTextView2.setVisibility(8);
        this.c = productTextView2;
        C1108004Ex c1108004Ex = C1108004Ex.LIZJ;
        if (c1108004Ex != null) {
            iLIZIZ = c1108004Ex.LIZIZ(12);
        } else {
            iLIZIZ = C357840Dtj.LIZIZ(12);
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, iLIZIZ);
        if (c1108004Ex != null) {
            iLIZIZ2 = c1108004Ex.LIZIZ(2);
        } else {
            iLIZIZ2 = C357840Dtj.LIZIZ(2);
        }
        layoutParams.rightMargin = iLIZIZ2;
        addView(simpleDraweeView, layoutParams);
        if (c1108004Ex != null) {
            iLIZIZ3 = c1108004Ex.LIZIZ(16);
        } else {
            iLIZIZ3 = C357840Dtj.LIZIZ(16);
        }
        addView(productTextView2, new LinearLayout.LayoutParams(-2, iLIZIZ3));
        if (c1108004Ex != null) {
            iLIZIZ4 = c1108004Ex.LIZIZ(16);
        } else {
            iLIZIZ4 = C357840Dtj.LIZIZ(16);
        }
        addView(productTextView, new LinearLayout.LayoutParams(-2, iLIZIZ4));
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00c4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(X.C596270NKc r14) {
        /*
            r13 = this;
            java.lang.String r0 = "recReason"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            com.bytedance.android.shopping.infeed.data.idl.ImageURL r0 = r14.LIZJ()
            r8 = 0
            if (r0 == 0) goto Lcf
            java.util.List r0 = r0.getUrlList()
            if (r0 == 0) goto Lcf
            java.lang.Object r7 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            java.lang.String r7 = (java.lang.String) r7
        L18:
            boolean r0 = X.C337620D5h.LIZJ(r7)
            r3 = 8
            r2 = 0
            if (r0 == 0) goto Lc9
            com.facebook.drawee.view.SimpleDraweeView r0 = r13.a
            r0.setVisibility(r2)
            com.facebook.drawee.view.SimpleDraweeView r5 = r13.a
            if (r7 == 0) goto L58
            X.0Dc3 r6 = new X.0Dc3
            r6.<init>()
            com.bytedance.android.ec.hybrid.ECHybrid r0 = com.bytedance.android.ec.hybrid.ECHybrid.INSTANCE
            com.bytedance.android.ec.hybrid.hostapi.IHybridHostService r0 = r0.obtainECHostService()
            if (r0 == 0) goto Lc7
            X.0Mxt r4 = r0.getIHybridHostFrescoService()
            if (r4 == 0) goto Lc7
            java.util.HashMap r10 = new java.util.HashMap
            r10.<init>()
            r9 = r8
            r11 = r8
            r12 = r8
            boolean r0 = r4.LIZLLL(r5, r6, r7, r8, r9, r10, r11, r12)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
        L4d:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L58
            r5.setImageURI(r7)
        L58:
            java.lang.String r0 = r14.LJ()
            if (r0 == 0) goto Lc4
            int r0 = r0.length()
            if (r0 == 0) goto Lc4
            com.bytedance.android.shopping.infeed.data.idl.ProductRecReasonCustom r0 = r14.LIZLLL()
            if (r0 == 0) goto L6e
            java.lang.String r8 = r0.getHeaderFlag()
        L6e:
            java.lang.String r1 = java.lang.String.valueOf(r8)
            java.lang.String r0 = "1"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Lc4
            com.bytedance.android.shopping.deepfeed.weights.common.ProductTextView r0 = r13.c
            r0.setVisibility(r2)
            com.bytedance.android.shopping.deepfeed.weights.common.ProductTextView r1 = r13.c
            java.lang.String r0 = r14.LJ()
            r1.setText(r0)
            java.lang.String r4 = " · "
        L8a:
            java.lang.String r1 = r14.LIZ()
            if (r1 == 0) goto Lbe
            com.bytedance.android.shopping.deepfeed.weights.common.ProductTextView r0 = r13.b
            r0.setVisibility(r2)
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r4)
            r0.append(r1)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            com.bytedance.android.shopping.deepfeed.weights.common.ProductTextView r0 = r13.b
            r0.setText(r1)
        La8:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, X.0N47> r0 = X.C0N46.LIZ
            java.lang.String r0 = r14.LIZIZ()
            java.lang.Integer r0 = X.C0N46.LJ(r0)
            if (r0 == 0) goto Lbd
            int r1 = r0.intValue()
            com.bytedance.android.shopping.deepfeed.weights.common.ProductTextView r0 = r13.b
            r0.setTextColor(r1)
        Lbd:
            return
        Lbe:
            com.bytedance.android.shopping.deepfeed.weights.common.ProductTextView r0 = r13.b
            r0.setVisibility(r3)
            goto La8
        Lc4:
            java.lang.String r4 = ""
            goto L8a
        Lc7:
            r1 = r8
            goto L4d
        Lc9:
            com.facebook.drawee.view.SimpleDraweeView r0 = r13.a
            r0.setVisibility(r3)
            goto L58
        Lcf:
            r7 = r8
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C596260NKb.LIZ(X.0NKc):void");
    }
}
