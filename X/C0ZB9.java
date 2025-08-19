package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.commodity.view.ECSpanTextView;
import com.ss.android.ugc.aweme.search.mob.SearchCollectionMobEvent;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZB9, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0ZB9 extends FrameLayout {
    public final ECSpanTextView a;
    public final ECSpanTextView b;
    public final View c;
    public C1182040gkx d;
    public int e;

    public final void setUiMode(int i) {
        this.e = i;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.v.ECSearchMisspellView", "com_ss_android_ugc_aweme_discover_commodity_view_ECSearchMisspellView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0ZB9(Context context) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = 16;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2fc8, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._11a_res_0x7f0ab60d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (ECSpanTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._11b_res_0x7f0ab60e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (ECSpanTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e9a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
    }

    public static void LIZ(int i, String actionType, String str, String str2, String str3, String str4) {
        String str5;
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        if (i == 2) {
            str5 = "strong";
        } else {
            str5 = "weak";
        }
        SearchCollectionMobEvent searchCollectionMobEvent = new SearchCollectionMobEvent();
        searchCollectionMobEvent.LJJJJI(actionType);
        searchCollectionMobEvent.LJJLL(str4);
        searchCollectionMobEvent.LJJLIIIJL(C1972707hK.LIZ.LIZIZ(str3));
        searchCollectionMobEvent.LJJI("correction_type", str5);
        searchCollectionMobEvent.LJJI("corrected_keyword", str);
        searchCollectionMobEvent.LJJI("original_keyword", str2);
        searchCollectionMobEvent.post();
    }
}
