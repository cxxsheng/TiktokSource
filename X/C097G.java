package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.store.status.ECShopEmptyPageType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.097G, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C097G extends LinearLayout {
    public final ECShopEmptyPageType a;
    public boolean b;
    public final ImageView c;
    public final TextView d;
    public final TextView e;

    public final ECShopEmptyPageType getPageType() {
        return this.a;
    }

    public final void LIZ() {
        if (this.b) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new LinearLayout.LayoutParams(-1, -1));
            setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
            setPadding(0, 0, 0, 0);
            ImageView imageView = this.c;
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            layoutParams.height = C0NV7.LIZ(120);
            layoutParams.width = C0NV7.LIZ(120);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams);
            this.d.setTextSize(2, 17.0f);
            TextView textView = this.d;
            ECDensityUtil eCDensityUtil = ECDensityUtil.INSTANCE;
            C333070Cus.LJFF(textView, eCDensityUtil.getDp(8));
            this.e.setTextSize(2, 14.0f);
            C333070Cus.LJFF(this.e, eCDensityUtil.getDp(8));
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new LinearLayout.LayoutParams(-1, -2));
        ECDensityUtil eCDensityUtil2 = ECDensityUtil.INSTANCE;
        setPadding(0, eCDensityUtil2.getDp(40), 0, eCDensityUtil2.getDp(40));
        ImageView imageView2 = this.c;
        ViewGroup.LayoutParams layoutParams2 = imageView2.getLayoutParams();
        layoutParams2.height = C0NV7.LIZ(80);
        layoutParams2.width = C0NV7.LIZ(80);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView2, layoutParams2);
        this.d.setTextSize(2, 15.0f);
        C333070Cus.LJFF(this.d, eCDensityUtil2.getDp(6));
        this.e.setTextSize(2, 13.0f);
        C333070Cus.LJFF(this.e, eCDensityUtil2.getDp(6));
    }

    public final void setBigSize(boolean z) {
        this.b = z;
    }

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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.sta12.ECShopEmptyStatusView", "com_bytedance_android_shopping_store_status_ECShopEmptyStatusView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C097G(Context context, ECShopEmptyPageType pageType, boolean z) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.a = pageType;
        this.b = z;
        ShoppingAsyncInflater.Companion.get(context).getView(R.layout.__res_0x7f0d0e43, this, true);
        setGravity(17);
        setOrientation(1);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.g3l);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.c = imageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.g3n);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.d = textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.g3m);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        TextView textView2 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.e = textView2;
        int i = C097H.LIZ[pageType.ordinal()];
        if (i != 1) {
            if (i == 2) {
                imageView.setImageResource(R.drawable.__res_0x7f081ac4);
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                textView.setText(PluginResourcesKt.string(context2, R.string.__res_0x7f11291e));
                Context context3 = getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                textView2.setText(PluginResourcesKt.string(context3, R.string.__res_0x7f11291d));
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            imageView.setImageResource(R.drawable.__res_0x7f081a86);
            Context context4 = getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            textView.setText(PluginResourcesKt.string(context4, R.string.__res_0x7f1128dd));
            Context context5 = getContext();
            Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
            textView2.setText(PluginResourcesKt.string(context5, R.string.__res_0x7f1128dc));
        }
        LIZ();
    }
}
