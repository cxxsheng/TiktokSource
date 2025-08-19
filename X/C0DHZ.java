package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.drawable.ScalingUtils;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS532S0200000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0DHZ, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DHZ extends FrameLayout {
    public C0DE8 a;
    public boolean b;
    public final LinearLayout c;
    public final ECDraweeView d;
    public final Lazy e;

    public final C0DE8 getAnchorInflowFeedItem() {
        return this.a;
    }

    public final ECDraweeView getBackgroundSDV() {
        return this.d;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:129:0x0411. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:121:0x03d5  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x03e6  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x040b  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x043b A[PHI: r7
      0x043b: PHI (r7v33 X.0DHt) = (r7v29 X.0DHt), (r7v34 X.0DHt), (r7v35 X.0DHt), (r7v39 X.0DHt), (r7v43 X.0DHt), (r7v44 X.0DHt) binds: [B:159:0x04f5, B:133:0x0439, B:155:0x04c7, B:151:0x049a, B:147:0x0467, B:146:0x0461] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0447  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x04fc  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x04ff  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0502  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0515  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0523  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0526  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0529  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0541 A[Catch: Exception -> 0x0548, TRY_LEAVE, TryCatch #5 {Exception -> 0x0548, blocks: (B:170:0x0535, B:172:0x053d, B:174:0x0541), top: B:378:0x0535 }] */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0567 A[Catch: Exception -> 0x056d, TRY_LEAVE, TryCatch #1 {Exception -> 0x056d, blocks: (B:178:0x0552, B:180:0x0563, B:182:0x0567), top: B:370:0x0552 }] */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0595 A[Catch: Exception -> 0x059b, TRY_LEAVE, TryCatch #3 {Exception -> 0x059b, blocks: (B:186:0x0580, B:188:0x0591, B:190:0x0595), top: B:374:0x0580 }] */
    /* JADX WARN: Removed duplicated region for block: B:198:0x05c3 A[Catch: Exception -> 0x05c9, TRY_LEAVE, TryCatch #4 {Exception -> 0x05c9, blocks: (B:194:0x05ae, B:196:0x05bf, B:198:0x05c3), top: B:376:0x05ae }] */
    /* JADX WARN: Removed duplicated region for block: B:214:0x060c  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0618  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0698  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x082a  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x083a  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0369  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(X.C0DE8 r25) {
        /*
            Method dump skipped, instructions count: 2464
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0DHZ.LIZIZ(X.0DE8):void");
    }

    private final C0DHY getLynxClickEventSubscriber() {
        return (C0DHY) this.e.getValue();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.b) {
            ECLiveHybridUtil.LJII("click_ecom_inflow_card", getLynxClickEventSubscriber());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.b) {
            ECLiveHybridUtil.unregisterJsEventSubscriber("click_ecom_inflow_card", getLynxClickEventSubscriber());
        }
    }

    public final void setAnchorInflowFeedItem(C0DE8 c0de8) {
        this.a = c0de8;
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.res8.v.ResourceCardView", "com_bytedance_android_shopping_feed_resourcecard_view_ResourceCardView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0DHZ(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        LinearLayout linearLayout = new LinearLayout(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new FrameLayout.LayoutParams(-1, -1));
        linearLayout.setOrientation(1);
        linearLayout.setDividerDrawable(ResourceHelper.Companion.getDrawable(context, R.drawable.__res_0x7f081257));
        linearLayout.setShowDividers(2);
        this.c = linearLayout;
        ECDraweeView eCDraweeView = new ECDraweeView(context, null, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(eCDraweeView, new FrameLayout.LayoutParams(-1, -1));
        eCDraweeView.getHierarchy().setActualImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
        eCDraweeView.setCornerRadius(eCDraweeView.getDp(8));
        this.d = eCDraweeView;
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS532S0200000_7(this, context, 104));
        setBackgroundDrawable(null);
        addView(eCDraweeView);
        addView(linearLayout);
    }

    public final void LIZ(View view, C0DIM c0dim) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new FrameLayout.LayoutParams(-1, -2));
        if (c0dim.LIZ() < this.c.getChildCount()) {
            this.c.addView(view, c0dim.LIZ());
        } else {
            this.c.addView(view);
        }
    }

    public final String LIZJ(C0DE8 c0de8, JSONObject jSONObject) {
        String strOptString;
        C0DHV c0dhvLJIIIIZZ;
        Integer numValueOf;
        if (c0de8 != null && (c0dhvLJIIIIZZ = c0de8.LJIIIIZZ()) != null && (numValueOf = Integer.valueOf(c0dhvLJIIIIZZ.LJIIZILJ())) != null && (numValueOf.intValue() == 7 || numValueOf.intValue() == 9)) {
            strOptString = "a1.b7365.c2695.d3104";
        } else {
            if (jSONObject != null && (strOptString = jSONObject.optString("btm")) != null) {
            }
            return null;
        }
        if (strOptString.length() != 0) {
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            BtmItemBuilder btmItemBuilder = new BtmItemBuilder(strOptString, Boolean.FALSE);
            btmItemBuilder.withView(this);
            return btmSDK.createBtmId(btmItemBuilder.build());
        }
        return null;
    }
}
