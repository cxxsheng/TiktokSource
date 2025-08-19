package X;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.poi.MallShopPoiStruct;
import com.ss.android.ugc.aweme.feed.model.poi.SimplePoiInfoStruct;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import defpackage.v2;
import java.util.Arrays;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cIY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1010670cIY extends FrameLayout implements InterfaceC1010580cIP {
    public final DmtTextView a;
    public final DmtTextView b;
    public final DmtTextView c;
    public final DmtTextView d;
    public final DmtTextView e;
    public final SmartImageView f;
    public final DmtTextView g;
    public final SmartImageView h;
    public final DmtTextView i;

    @Override // X.InterfaceC1010580cIP
    public View getItemView() {
        return this;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.fu.fee3.v.PoiMallCardStyleNewListItemView", "com_ss_android_ugc_aweme_bizmodule_fullfeed_feedCard_view_PoiMallCardStyleNewListItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1010670cIY(Context context) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d26df, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._2yo_res_0x7f0abbed);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._2yi_res_0x7f0abbe7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._2ym_res_0x7f0abbeb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.c = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._2yj_res_0x7f0abbe8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.d = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._2yl_res_0x7f0abbea);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.e = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ncx);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.f = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._2yk_res_0x7f0abbe9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.g = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ncy);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.h = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._2yn_res_0x7f0abbec);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.i = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
    }

    @Override // X.InterfaceC1010580cIP
    public final void LIZ(int i, MallShopPoiStruct mallShopPoiStruct) throws Resources.NotFoundException, NumberFormatException {
        SimplePoiInfoStruct poiInfo;
        String str;
        String floor;
        String string = null;
        if (mallShopPoiStruct != null) {
            poiInfo = mallShopPoiStruct.getPoiInfo();
        } else {
            poiInfo = null;
        }
        if (poiInfo == null) {
            setVisibility(8);
            return;
        }
        C1010680cIZ.LIZJ(this.f, poiInfo.getCover());
        C1010680cIZ.LJ(this.e, poiInfo.getPoiName());
        C1010680cIZ.LJ(this.d, poiInfo.getOptionName());
        if (poiInfo.getCost() > 0.0d) {
            String string2 = getContext().getResources().getString(R.string.__res_0x7f1161c5);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            str = String.format(string2, Arrays.copyOf(new Object[]{Integer.valueOf((int) Math.ceil(poiInfo.getCost()))}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        } else {
            str = null;
        }
        C1010680cIZ.LJ(this.c, str);
        if (SimpleLocationHelper.Companion.isLocationEnabled()) {
            if (i != 1) {
                if (i == 2 && (floor = poiInfo.getFloor()) != null && floor.length() != 0) {
                    string = getContext().getResources().getString(R.string.__res_0x7f1161cf, floor);
                }
            } else {
                String distance = poiInfo.getDistance();
                if (distance != null) {
                    int i2 = Integer.parseInt(distance);
                    if (i2 > 1000) {
                        string = getContext().getResources().getString(R.string.__res_0x7f1161ce, Float.valueOf(i2 / 1000.0f));
                    } else if (i2 > 0) {
                        string = getContext().getResources().getString(R.string.__res_0x7f1161cd, Integer.valueOf(i2));
                    }
                }
            }
            C1010680cIZ.LJ(this.b, string);
        } else {
            this.b.setVisibility(8);
        }
        C1010680cIZ.LJ(this.a, mallShopPoiStruct.getPoiTag());
        C1010680cIZ.LIZLLL(this.h, mallShopPoiStruct.getHotTagIconUrl(), new ALambdaS854S0100000_23(this, 284));
        C1010680cIZ.LJ(this.g, mallShopPoiStruct.getCornerDesc());
        C1010680cIZ.LJ(this.i, mallShopPoiStruct.getSpuDiscount());
    }
}
