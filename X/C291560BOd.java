package X;

import android.content.Context;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.model.response.anchorv3.SellingPointInfoStruct;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0BOd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C291560BOd extends C291100BMj<SellingPointInfoStruct> implements InterfaceC339800DDr {
    @Override // X.InterfaceC339800DDr
    public final void onRecycled() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C291560BOd(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        setDividerDrawable(ResUtilKt.getDrawable(R.drawable.__res_0x7f0811ad));
        setDividerPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
    }

    @Override // X.C291100BMj, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.w.InnerFeedSellingPointView", "com_bytedance_android_shopping_feed_widget_InnerFeedSellingPointView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.C291100BMj
    public final void LIZ(List<? extends SellingPointInfoStruct> list) {
        super.LIZ(list);
        if (list != null) {
            for (SellingPointInfoStruct sellingPointInfoStruct : list) {
                TextView serviceView = getServiceView();
                serviceView.setIncludeFontPadding(false);
                serviceView.setGravity(17);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(serviceView, new LinearLayout.LayoutParams(-2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
                float f = 4;
                serviceView.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
                serviceView.setTextColor(ResUtilKt.getColor(R.color.__res_0x7f060861));
                serviceView.setTextSize(1, 11.0f);
                serviceView.setSingleLine();
                serviceView.setBackgroundResource(R.drawable.__res_0x7f0811b9);
                String content = null;
                if ((sellingPointInfoStruct instanceof SellingPointInfoStruct) && sellingPointInfoStruct != null) {
                    content = sellingPointInfoStruct.getContent();
                }
                serviceView.setText(content);
                addView(serviceView);
            }
        }
    }
}
