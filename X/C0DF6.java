package X;

import Y.ACListenerS20S0200000_7;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS44S0100000_7;
import android.content.Context;
import android.content.res.Resources;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncCacheInflater;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.feed.adapter.ProductFeedAdapter;
import com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DF6, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DF6 extends FrameLayout {
    public static final /* synthetic */ int j = 0;
    public Map<Integer, View> a;
    public final View b;
    public boolean c;
    public ProductFeedAdapter d;
    public boolean e;
    public boolean f;
    public ProductFeedViewModel g;
    public final int h;
    public final int i;

    public final int getEndColor() {
        return this.i;
    }

    public final int getStartColor() {
        return this.h;
    }

    public final ProductFeedAdapter getAdapter() {
        ProductFeedAdapter productFeedAdapter = this.d;
        if (productFeedAdapter != null) {
            return productFeedAdapter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("adapter");
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006a  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onAttachedToWindow() {
        /*
            r4 = this;
            super.onAttachedToWindow()
            com.bytedance.android.shopping.feed.adapter.ProductFeedAdapter r0 = r4.getAdapter()
            int r0 = r0.y
            if (r0 == 0) goto L65
            boolean r0 = r4.f
            if (r0 != 0) goto L65
            X.0DFQ r3 = new X.0DFQ
            r3.<init>()
            com.bytedance.android.shopping.feed.adapter.ProductFeedAdapter r0 = r4.getAdapter()
            int r0 = r0.A
            java.lang.String r0 = X.C0DGU.LIZ(r0)
            r3.e = r0
            com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel r0 = r4.g
            r2 = 0
            if (r0 == 0) goto L6c
            com.bytedance.android.shopping.anchorv3.AnchorV3Param r0 = r0.al1()
            if (r0 == 0) goto L6c
            com.bytedance.android.shopping.api.anchorv3.ECLogExtraData r1 = r0.getLogExtraData()
            if (r1 == 0) goto L6d
            java.lang.String r0 = r1.getEnterFrom()
        L35:
            r3.a = r0
            if (r1 == 0) goto L6a
            java.lang.String r0 = r1.getEComEntranceForm()
        L3d:
            r3.b = r0
            com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel r0 = r4.g
            if (r0 == 0) goto L68
            com.bytedance.android.shopping.anchorv3.AnchorV3Param r0 = r0.al1()
            if (r0 == 0) goto L68
            java.lang.String r0 = r0.getAuthorId()
        L4d:
            r3.c = r0
            com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel r0 = r4.g
            if (r0 == 0) goto L66
            com.bytedance.android.shopping.anchorv3.AnchorV3Param r0 = r0.al1()
            if (r0 == 0) goto L66
            java.lang.String r0 = r0.getVideoId()
        L5d:
            r3.d = r0
            r3.post(r2, r2)
            r0 = 1
            r4.f = r0
        L65:
            return
        L66:
            r0 = r2
            goto L5d
        L68:
            r0 = r2
            goto L4d
        L6a:
            r0 = r2
            goto L3d
        L6c:
            r1 = r2
        L6d:
            r0 = r2
            goto L35
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0DF6.onAttachedToWindow():void");
    }

    public final void LIZIZ() {
        if (getAdapter().A == 0) {
            TextView textView = (TextView) LIZ(R.id.oyv);
            ResourceHelper.Companion companion = ResourceHelper.Companion;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            textView.setText(companion.getString(context, R.string.__res_0x7f11824d, new Object[0]));
            ImageView imageView = (ImageView) LIZ(R.id.oyu);
            if (imageView != null) {
                imageView.setImageResource(R.drawable.__res_0x7f081269);
                return;
            }
            return;
        }
        if (getAdapter().A == 1) {
            TextView textView2 = (TextView) LIZ(R.id.oyv);
            ResourceHelper.Companion companion2 = ResourceHelper.Companion;
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            textView2.setText(companion2.getString(context2, R.string.__res_0x7f11833d, new Object[0]));
            ImageView imageView2 = (ImageView) LIZ(R.id.oyu);
            if (imageView2 == null) {
                return;
            }
            imageView2.setImageResource(R.drawable.__res_0x7f08126b);
            return;
        }
        TextView textView3 = (TextView) LIZ(R.id.oyv);
        ResourceHelper.Companion companion3 = ResourceHelper.Companion;
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        textView3.setText(companion3.getString(context3, R.string.__res_0x7f11833d, new Object[0]));
        ImageView imageView3 = (ImageView) LIZ(R.id.oyu);
        if (imageView3 == null) {
            return;
        }
        imageView3.setImageResource(R.drawable.__res_0x7f08126a);
    }

    public final void setAdapter(ProductFeedAdapter productFeedAdapter) {
        Intrinsics.checkNotNullParameter(productFeedAdapter, "<set-?>");
        this.d = productFeedAdapter;
    }

    public final void setCopyWriting(String copyWriting) {
        Intrinsics.checkNotNullParameter(copyWriting, "copyWriting");
        ((TextView) LIZ(R.id.utq)).setText(copyWriting);
    }

    public final View LIZ(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.w.ProductFeedDividerView", "com_bytedance_android_shopping_feed_widget_ProductFeedDividerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setTextAndDividerColor(int i) {
        ((TextView) LIZ(R.id.utq)).setTextColor(i);
        LIZ(R.id.on3).setBackgroundColor(i);
        LIZ(R.id.v_9_res_0x7f0a91ac).setBackgroundColor(i);
    }

    public final void setStyle(boolean z) throws Resources.NotFoundException {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor;
        if (this.c != z) {
            this.c = z;
            if (z) {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f06088f);
            } else {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f061906);
            }
            setTextAndDividerColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
            if (z) {
                ((ImageView) LIZ(R.id.d91)).setImageResource(R.drawable.__res_0x7f081188);
            } else {
                ((ImageView) LIZ(R.id.d91)).setImageResource(R.drawable.__res_0x7f081187);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0DF6(Context context) throws Resources.NotFoundException {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        boolean zLJ = C337520D4x.LJ(C337520D4x.LIZ());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new FrameLayout.LayoutParams(-1, -2));
        if (C337190D3q.LIZ()) {
            ShoppingAsyncCacheInflater.Companion.get(context).getView(R.layout.__res_0x7f0d0d7c, this, true);
        } else {
            ShoppingAsyncInflater.Companion.get(context).getView(R.layout.__res_0x7f0d0d7c, this, true);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.qmg);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        setStyle(zLJ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id.d91), new ACListenerS20S0200000_7(context, this, 25));
        View viewLIZ = LIZ(R.id.oyt);
        if (viewLIZ != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLIZ, new ACListenerS44S0100000_7(this, 34));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id.znx), new ACListenerS40S0100000_2(this, 877));
        this.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f06088f);
        this.i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f061928);
    }
}
