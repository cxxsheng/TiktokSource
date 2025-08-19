package com.bytedance.android.live.recharge.view;

import X.AbstractC21156117jw;
import X.C0XNL;
import X.C1148780ftJ;
import X.C17QG;
import X.C21155217jn;
import X.C21155417jp;
import X.C21156417jz;
import X.C21157217k7;
import X.C21163917lC;
import X.C21175917n8;
import X.C274780Aj3;
import X.InterfaceC1162704Zy;
import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.recharge.order.Order;
import com.bytedance.android.live.recharge.platform.business.model.diamond.CouponBarInfo;
import com.bytedance.android.live.recharge.platform.business.model.diamond.IPanelExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.HashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public final class FastPayView extends FrameLayout {
    public static final /* synthetic */ int l = 0;
    public TextView a;
    public TextView b;
    public ImageView c;
    public Activity d;
    public long e;
    public String f;
    public String g;
    public C21157217k7 h;
    public AbstractC21156117jw i;
    public String j;
    public HashMap<String, String> k;

    public final Activity getMActivity() {
        return this.d;
    }

    public final AbstractC21156117jw getMChargeDeal() {
        return this.i;
    }

    public final String getMChargeReason() {
        return this.j;
    }

    public final String getMChargeScene() {
        return this.g;
    }

    public final HashMap<String, String> getMExtraData() {
        return this.k;
    }

    public final TextView getMFastMsg() {
        return this.a;
    }

    public final ImageView getMFastOtherPayArrow() {
        return this.c;
    }

    public final TextView getMFastOtherPayHint() {
        return this.b;
    }

    public final String getMRequestPage() {
        return this.f;
    }

    public final long getMRoomId() {
        return this.e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ() {
        String strLIZLLL;
        String desc;
        C21155217jn c21155217jn;
        long jLongValue;
        C21155217jn c21155217jn2;
        Map<String, String> mapEmptyMap;
        InterfaceC1162704Zy<Order> interfaceC1162704ZyCl1;
        C21156417jz c21156417jz;
        PropertyOwner propertyOwner;
        String preCalcInfo;
        CouponBarInfo couponBarInfo;
        Activity activity = this.d;
        AbstractC21156117jw abstractC21156117jw = this.i;
        if (activity != null && abstractC21156117jw != null) {
            IPanelExtraInfo iPanelExtraInfoLIZJ = C21175917n8.LIZJ(abstractC21156117jw);
            HashMap<String, String> map = this.k;
            if (iPanelExtraInfoLIZJ == null || (strLIZLLL = iPanelExtraInfoLIZJ.getDiamondDesc()) == null) {
                strLIZLLL = abstractC21156117jw.LIZLLL();
            }
            map.put("giving_diamond_badge", strLIZLLL);
            HashMap<String, String> map2 = this.k;
            String str = "";
            if (iPanelExtraInfoLIZJ == null || (couponBarInfo = iPanelExtraInfoLIZJ.getCouponBarInfo()) == null || (desc = couponBarInfo.getDesc()) == null) {
                desc = "";
            }
            map2.put("giving_diamond_bar", desc);
            HashMap<String, String> map3 = this.k;
            if (iPanelExtraInfoLIZJ != null && (preCalcInfo = iPanelExtraInfoLIZJ.getPreCalcInfo()) != null) {
                str = preCalcInfo;
            }
            map3.put("pre_calc_info", str);
            Context context = getContext();
            HashMap<String, String> map4 = this.k;
            C21157217k7 c21157217k7 = this.h;
            if (c21157217k7 != null) {
                c21155217jn = c21157217k7.n;
            } else {
                c21155217jn = null;
            }
            if (c21157217k7 != null && (c21156417jz = c21157217k7.f) != null && (propertyOwner = c21156417jz.LIZJ) != null) {
                jLongValue = ((Number) propertyOwner.c).longValue();
            } else {
                jLongValue = -1;
            }
            Order orderLIZ = C21163917lC.LIZ(abstractC21156117jw, context, map4, c21155217jn, false, 0, false, false, jLongValue, null, null, "", new JSONObject());
            C21157217k7 c21157217k72 = this.h;
            if (c21157217k72 != null && (interfaceC1162704ZyCl1 = c21157217k72.cl1()) != null) {
                interfaceC1162704ZyCl1.setValue(orderLIZ);
            }
            HashMap map5 = new HashMap();
            C21157217k7 c21157217k73 = this.h;
            if (c21157217k73 == null || (c21155217jn2 = c21157217k73.n) == null) {
                c21155217jn2 = C21155217jn.LJIILL;
            }
            C21155417jp.LIZIZ(map5, c21155217jn2, C17QG.class);
            C21157217k7 c21157217k74 = this.h;
            if (c21157217k74 == null || (mapEmptyMap = c21157217k74.fl1("livesdk_recharge_page_pay_click")) == null) {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            map5.putAll(mapEmptyMap);
            C1148780ftJ.LIZLLL("livesdk_rd_fast_pay_other_click", map5, IRoom.class, C274780Aj3.class);
        }
    }

    public final void setMActivity(Activity activity) {
        this.d = activity;
    }

    public final void setMChargeDeal(AbstractC21156117jw abstractC21156117jw) {
        this.i = abstractC21156117jw;
    }

    public final void setMChargeReason(String str) {
        this.j = str;
    }

    public final void setMChargeScene(String str) {
        this.g = str;
    }

    public final void setMFastMsg(TextView textView) {
        this.a = textView;
    }

    public final void setMFastOtherPayArrow(ImageView imageView) {
        this.c = imageView;
    }

    public final void setMFastOtherPayHint(TextView textView) {
        this.b = textView;
    }

    public final void setMRequestPage(String str) {
        this.f = str;
    }

    public final void setMRoomId(long j) {
        this.e = j;
    }

    public final void setMExtraData(HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.k = map;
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.rec5.v.FastPayView", "com_bytedance_android_live_recharge_view_FastPayView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FastPayView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = "";
        this.g = "";
        this.k = new HashMap<>();
        View viewInflate = FrameLayout.inflate(getContext(), R.layout.__res_0x7f0d40a3, this);
        this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ibk);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ibl);
        this.c = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ibm);
    }
}
