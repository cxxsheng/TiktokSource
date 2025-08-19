package com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.display.view.trade;

import X.C0XNL;
import X.C1471740oID;
import X.C1478400oSx;
import X.C1478410oSy;
import X.C470430IQc;
import X.C918490Zts;
import X.InterfaceC1478440oT1;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS29S0000100_30;
import kotlin.jvm.internal.ALambdaS39S0200100_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class AnchorShelfDisplayTradeLayout extends LinearLayout {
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.min6.she.pag.dis22.v.tra16.AnchorShelfDisplayTradeLayout", "com_bytedance_android_live_openplatform_impl_miniappanchor_shelf_page_display_view_trade_AnchorShelfDisplayTradeLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnchorShelfDisplayTradeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void LIZ(C470430IQc unitList, InterfaceC1478440oT1 config) throws Throwable {
        Intrinsics.checkNotNullParameter(unitList, "unitList");
        Intrinsics.checkNotNullParameter(config, "config");
        if (unitList.LIZIZ.isEmpty()) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        for (C1471740oID unit : unitList.LIZIZ) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d3f75, this, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            C1478410oSy c1478410oSy = new C1478410oSy(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            Intrinsics.checkNotNullParameter(unit, "unit");
            TextView textView = c1478410oSy.LIZIZ;
            long jFloor = (long) Math.floor(C918490Zts.LIZIZ(unit.LIZIZ));
            C1478400oSx c1478400oSx = new C1478400oSx(new SpannableStringBuilder());
            c1478400oSx.LIZLLL(config.LIZ(), new ALambdaS39S0200100_30(jFloor, c1478410oSy, unit, 9));
            if (jFloor >= ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                c1478400oSx.LJ(UtilityKotlinExtentionsKt.LJIIJ(2), 0, AFLambdaS388S0000000_30.get$arr$(194));
                c1478400oSx.LIZLLL(config.LIZIZ(), new ALambdaS29S0000100_30(jFloor, 9));
            }
            textView.setText(new SpannedString(c1478400oSx.LIZ));
            c1478410oSy.LIZJ.setText(unit.LIZ);
            c1478410oSy.LIZJ.setTextSize(config.getTitleTextSize());
            addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
    }
}
