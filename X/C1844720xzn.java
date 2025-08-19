package X;

import Y.AConsumerS123S0100000_36;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.ShareScene;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import defpackage.v2;
import io.reactivex.Observable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS104S0110000_36;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xzn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1844720xzn extends FrameLayout {
    public final int a;
    public final String b;
    public final String c;
    public FrameLayout d;
    public ConstraintLayout e;
    public DuxTextView f;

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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.incentive_chat.im.ui.IncentiveCopyShareView", "com_ss_android_ugc_aweme_im_incentive_chat_impl_ui_IncentiveCopyShareView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1844720xzn(Context context, int i, String str, String str2, Integer num) throws Throwable {
        String strLIZIZ;
        Observable<Unit> observableThrottleClick;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = i;
        this.b = str;
        this.c = str2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d14a5, this, true);
        this.d = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e8s);
        this.e = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e8r);
        this.f = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e8u);
        if (num != null) {
            FrameLayout frameLayout = this.d;
            if (frameLayout != null) {
                frameLayout.setBackgroundColor(num.intValue());
            }
        } else {
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = TiktokSkinHelper.isNightMode() ? GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060d72) : GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060d73);
            FrameLayout frameLayout2 = this.d;
            if (frameLayout2 != null) {
                frameLayout2.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
            }
        }
        ShareScene shareScene = ShareScene.PRIVATE;
        if (i == shareScene.getValue()) {
            strLIZIZ = C1844750xzq.LIZ().LIZJ();
            if (strLIZIZ == null) {
                strLIZIZ = getContext().getString(R.string.__res_0x7f1136a5);
                Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getString(...)");
            }
        } else {
            strLIZIZ = C1844750xzq.LIZ().LIZIZ();
            if (strLIZIZ == null) {
                strLIZIZ = getContext().getString(R.string.__res_0x7f1136a4);
                Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getString(...)");
            }
        }
        DuxTextView duxTextView = this.f;
        if (duxTextView != null) {
            duxTextView.setText(strLIZIZ);
        }
        boolean z = i == shareScene.getValue();
        ConstraintLayout constraintLayout = this.e;
        if (constraintLayout != null && (observableThrottleClick = ViewKt.throttleClick(constraintLayout, 1024L)) != null) {
            observableThrottleClick.subscribe(new AConsumerS123S0100000_36((Function1) new ALambdaS104S0110000_36(this, z, 6), 32), new AConsumerS123S0100000_36(new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.im.incentive_chat.impl.ui.IncentiveCopyShareView$initView$2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("shareBtn onclick error:");
                    sb.append(th.getMessage());
                    IMLog.e("IncentiveCopyShareView", StringBuilderCache.release(sb));
                    return Unit.INSTANCE;
                }
            }, 32));
        }
    }
}
