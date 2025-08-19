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
import com.bytedance.locallife.dito.core.BaseDitoView;
import com.bytedance.locallife.model.poi.resp.PoiDetail;
import com.bytedance.locallife.poi.newdetail.widget.PoiRepeatTextureBgView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* renamed from: X.0zog, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1914710zog extends BaseDitoView<C1908780zf7> {
    public int A;
    public final int B;
    public C2226608hB C;
    public View v;
    public final int w;
    public final int x;
    public final FrameLayout.LayoutParams y;
    public int z;

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void onCreate() {
        C2226608hB c2226608hB;
        View viewLIZ;
        String strLIZ;
        String strLIZ2;
        int iLIZIZ;
        C1IWK c1iwk;
        PoiRepeatTextureBgView poiRepeatTextureBgView;
        C1IWK c1iwk2;
        C1018920cVr c1018920cVr;
        super.onCreate();
        boolean z = getDitoViewModel().A.get("poi_detail") instanceof PoiDetail;
        Object obj = getDitoViewModel().A.get("skin_style");
        C2250808l5 c2250808l5 = null;
        if (obj instanceof C2226608hB) {
            c2226608hB = (C2226608hB) obj;
        } else {
            c2226608hB = null;
        }
        this.C = c2226608hB;
        Object obj2 = getDitoViewModel().A.get("inflater_manager");
        if ((obj2 instanceof C1018920cVr) && (c1018920cVr = (C1018920cVr) obj2) != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            viewLIZ = c1018920cVr.LIZ(context, R.layout.__res_0x7f0d2d15, this);
        } else {
            viewLIZ = null;
        }
        this.v = viewLIZ;
        C2226608hB c2226608hB2 = this.C;
        if (c2226608hB2 != null && (c1iwk2 = c2226608hB2.LIZJ) != null) {
            strLIZ = c1iwk2.LIZ();
        } else {
            strLIZ = null;
        }
        if (TextUtils.isEmpty(strLIZ)) {
            iLIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060226);
        } else {
            Regex regex = C1345910l1G.LIZ;
            C2226608hB c2226608hB3 = this.C;
            if (c2226608hB3 != null && (c1iwk = c2226608hB3.LIZJ) != null) {
                strLIZ2 = c1iwk.LIZ();
            } else {
                strLIZ2 = null;
            }
            iLIZIZ = C1345910l1G.LIZIZ(strLIZ2);
        }
        View view = this.v;
        if (view != null) {
            view.setBackgroundColor(iLIZIZ);
        }
        View view2 = this.v;
        if (view2 != null && (poiRepeatTextureBgView = (PoiRepeatTextureBgView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._0fc_res_0x7f0aac3c)) != null) {
            C2226608hB c2226608hB4 = this.C;
            if (c2226608hB4 != null) {
                c2250808l5 = c2226608hB4.LJFF;
            }
            poiRepeatTextureBgView.setManager(c2250808l5);
        }
        addView(this.v, this.y);
        if (this.A == 0) {
            Integer value = getDataCenter().LJJJI().getValue();
            if (value == null) {
                value = 0;
            }
            int iIntValue = value.intValue();
            if (iIntValue == 0) {
                iIntValue = C1918330zuW.LIZLLL();
            }
            this.A = iIntValue;
            this.z = iIntValue - this.B;
        }
        getDataCenter().LJJJJ().observe(this, new AObjectS174S0100000_37(this, 37));
        getDataCenter().LJJJJI().observe(this, new AObjectS165S0100000_28(this, 5));
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView, com.bytedance.locallife.dito.baseview.RoundFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.lo.p.new1.com3.PoiDetailModalBar", "com_bytedance_locallife_poi_newdetail_component_PoiDetailModalBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1914710zog(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.w = 1;
        int iDip2Px = (int) UIUtils.dip2Px(context, 12.0f);
        this.x = iDip2Px;
        this.y = new FrameLayout.LayoutParams(-1, iDip2Px);
        this.B = 50;
    }
}
