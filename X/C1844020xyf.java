package X;

import Y.AConsumerS123S0100000_36;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.mangguo.entrance.OutShareListEntrance;
import defpackage.v2;
import io.reactivex.Observable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xyf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1844020xyf extends LinearLayout {
    public final OutShareListEntrance a;
    public final boolean b;
    public FrameLayout c;
    public DuxTextView d;
    public DuxTextView e;
    public FrameLayout f;
    public DuxTextView g;

    public final OutShareListEntrance getEntrance() {
        return this.a;
    }

    public final boolean getOnlyGroup() {
        return this.b;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.rel.new24.man3.emp.MangoEmptyView", "com_ss_android_ugc_aweme_im_sdk_relations_newpanel_mangguo_empty_MangoEmptyView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1844020xyf(Context context, OutShareListEntrance outShareListEntrance, boolean z, int i) throws Throwable {
        Observable<Unit> observableThrottleClick;
        FrameLayout frameLayout;
        super(context, null, 0);
        outShareListEntrance = (i & 8) != 0 ? null : outShareListEntrance;
        z = (i & 16) != 0 ? false : z;
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = outShareListEntrance;
        this.b = z;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1b8f, this, true);
        this.c = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.how);
        this.d = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.fw6);
        this.e = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ho1);
        this.f = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ip1);
        this.g = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ip2);
        if (PlatformAbility.LIZIZ.getApplication().isNightMode()) {
            DuxTextView duxTextView = this.d;
            if (duxTextView != null) {
                duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
            }
            DuxTextView duxTextView2 = this.e;
            if (duxTextView2 != null) {
                duxTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80FFFFFF"));
            }
            DuxTextView duxTextView3 = this.g;
            if (duxTextView3 != null) {
                duxTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
            }
            FrameLayout frameLayout2 = this.f;
            if (frameLayout2 != null) {
                frameLayout2.setBackgroundResource(R.drawable.__res_0x7f080d2a);
            }
        } else {
            DuxTextView duxTextView4 = this.d;
            if (duxTextView4 != null) {
                duxTextView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
            }
            DuxTextView duxTextView5 = this.e;
            if (duxTextView5 != null) {
                duxTextView5.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#99161823"));
            }
            DuxTextView duxTextView6 = this.g;
            if (duxTextView6 != null) {
                duxTextView6.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
            }
            FrameLayout frameLayout3 = this.f;
            if (frameLayout3 != null) {
                frameLayout3.setBackgroundResource(R.drawable.__res_0x7f080d2b);
            }
        }
        if (outShareListEntrance != null) {
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            View contentView = outShareListEntrance.getContentView(context2, null);
            if (contentView != null && (frameLayout = this.c) != null) {
                frameLayout.addView(contentView);
            }
            FrameLayout frameLayout4 = this.c;
            if (frameLayout4 != null) {
                frameLayout4.setVisibility(0);
            }
        } else {
            FrameLayout frameLayout5 = this.c;
            if (frameLayout5 != null) {
                frameLayout5.setVisibility(8);
            }
        }
        FrameLayout frameLayout6 = this.f;
        if (frameLayout6 != null && (observableThrottleClick = ViewKt.throttleClick(frameLayout6, 1024L)) != null) {
            observableThrottleClick.subscribe(new AConsumerS123S0100000_36((Function1) new ALambdaS920S0100000_36(this, 399), 67), new AConsumerS123S0100000_36((Function1) AFLambdaS383S0000000_25.get$arr$(417), 67));
        }
        if (z) {
            DuxTextView duxTextView7 = this.d;
            if (duxTextView7 != null) {
                duxTextView7.setText("暂时没有满足条件的群聊");
            }
            DuxTextView duxTextView8 = this.e;
            if (duxTextView8 != null) {
                duxTextView8.setText("快去和朋友建群吧");
            }
            FrameLayout frameLayout7 = this.f;
            if (frameLayout7 != null) {
                frameLayout7.setVisibility(8);
            }
        }
    }
}
