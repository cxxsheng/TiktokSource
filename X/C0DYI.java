package X;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DYI, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DYI extends LinearLayout {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final C0N5J f;
    public final List<C0DYH> g;

    public final List<C0DYH> getContentContainers() {
        return this.g;
    }

    public final C0N5J getTitleContainer() {
        return this.f;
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.car.hea1.cha1.cardview.ChannelCardView41", "com_bytedance_android_shopping_mall_homepage_card_headercard_channel_cardview_ChannelCardView41_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0DYI(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        int i = 0;
        ECDensityUtil eCDensityUtil = ECDensityUtil.INSTANCE;
        Context context2 = getContext();
        eCDensityUtil.getClass();
        int iLIZJ = ECDensityUtil.LIZJ(71, context2, true);
        this.a = iLIZJ;
        int iLIZJ2 = ECDensityUtil.LIZJ(1, getContext(), true);
        this.b = iLIZJ2;
        int iLIZJ3 = ECDensityUtil.LIZJ(60, getContext(), true);
        this.c = iLIZJ3;
        this.d = iLIZJ3;
        this.e = ECDensityUtil.LIZJ(5, getContext(), true);
        C0N5J c0n5j = new C0N5J(context);
        this.f = c0n5j;
        this.g = new ArrayList();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new LinearLayout.LayoutParams(-1, ECDensityUtil.LIZJ(90, getContext(), true)));
        setOrientation(0);
        setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0619ed));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iLIZJ, -1);
        layoutParams.setMarginStart(iLIZJ2);
        addView(c0n5j, layoutParams);
        do {
            C0DYH c0dyh = new C0DYH(this, context);
            c0dyh.setGravity(16);
            ((ArrayList) this.g).add(c0dyh);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(this.a, -1);
            layoutParams2.setMarginStart(this.b);
            addView(c0dyh, layoutParams2);
            i++;
        } while (i < 4);
    }
}
