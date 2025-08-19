package X;

import Y.AObjectS165S0100000_28;
import Y.AObjectS174S0100000_37;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.newdetail.widget.PoiRepeatTextureBgView;
import com.ss.android.ugc.aweme.poi.model.PoiDetail;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zob, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1914660zob extends BaseDitoView<C943503fi> {
    public int A;
    public final int B;
    public C2226408h9 C;
    public View v;
    public final int w;
    public final int x;
    public final FrameLayout.LayoutParams y;
    public int z;

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onCreate() {
        C2226408h9 c2226408h9;
        View viewLIZ;
        String strLIZ;
        String strLIZ2;
        int iLIZ;
        C1IWJ c1iwj;
        int iLIZLLL;
        PoiRepeatTextureBgView poiRepeatTextureBgView;
        C1IWJ c1iwj2;
        C1299540joT c1299540joT;
        super.onCreate();
        boolean z = getDitoViewModel().z.get("poi_detail") instanceof PoiDetail;
        Object obj = getDitoViewModel().z.get("skin_style");
        C2250708l4 c2250708l4 = null;
        if (obj instanceof C2226408h9) {
            c2226408h9 = (C2226408h9) obj;
        } else {
            c2226408h9 = null;
        }
        this.C = c2226408h9;
        Object obj2 = getDitoViewModel().z.get("inflater_manager");
        if ((obj2 instanceof C1299540joT) && (c1299540joT = (C1299540joT) obj2) != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            viewLIZ = c1299540joT.LIZ(context, R.layout.__res_0x7f0d28ad, this);
        } else {
            viewLIZ = null;
        }
        this.v = viewLIZ;
        C2226408h9 c2226408h92 = this.C;
        if (c2226408h92 != null && (c1iwj2 = c2226408h92.LIZJ) != null) {
            strLIZ = c1iwj2.LIZ();
        } else {
            strLIZ = null;
        }
        if (TextUtils.isEmpty(strLIZ)) {
            iLIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060226);
        } else {
            C2226408h9 c2226408h93 = this.C;
            if (c2226408h93 != null && (c1iwj = c2226408h93.LIZJ) != null) {
                strLIZ2 = c1iwj.LIZ();
            } else {
                strLIZ2 = null;
            }
            iLIZ = C0W7D.LIZ(strLIZ2);
        }
        View view = this.v;
        if (view != null) {
            view.setBackgroundColor(iLIZ);
        }
        View view2 = this.v;
        if (view2 != null && (poiRepeatTextureBgView = (PoiRepeatTextureBgView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._0fc_res_0x7f0aac3c)) != null) {
            C2226408h9 c2226408h94 = this.C;
            if (c2226408h94 != null) {
                c2250708l4 = c2226408h94.LJFF;
            }
            poiRepeatTextureBgView.setManager(c2250708l4);
        }
        addView(this.v, this.y);
        if (this.A == 0) {
            Integer value = getDataCenter().LJJJ().getValue();
            if (value == null || (iLIZLLL = value.intValue()) == 0) {
                iLIZLLL = C1918340zuX.LIZLLL();
            }
            this.A = iLIZLLL;
            this.z = iLIZLLL - this.B;
        }
        getDataCenter().LJJJIL().observe(this, new AObjectS174S0100000_37(this, 72));
        getDataCenter().LJJJJ().observe(this, new AObjectS165S0100000_28(this, 93));
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView, com.bytedance.ies.ugc.aweme.dito.baseview.RoundFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new1.com3.PoiDetailModalBar", "com_ss_android_ugc_aweme_newdetail_component_PoiDetailModalBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1914660zob(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.w = 1;
        int iDip2Px = (int) UIUtils.dip2Px(context, 12.0f);
        this.x = iDip2Px;
        this.y = new FrameLayout.LayoutParams(-1, iDip2Px);
        this.B = 50;
    }
}
