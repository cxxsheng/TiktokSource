package X;

import android.content.Context;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.broadcast.datalayer.RoomStats;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Zk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1925707Zk extends FrameLayout {
    public final TextView a;
    public final TextView b;
    public final TextView c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1925707Zk(Context context) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d37a4, this, true);
        this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.lqn);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.lqt);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.jai);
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro.w.IndicatorView", "com_bytedance_android_live_broadcast_widget_IndicatorView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(RoomStats info) {
        Intrinsics.checkNotNullParameter(info, "info");
        TextView textView = this.a;
        if (textView != null) {
            textView.setText(info.getStatsTitle());
        }
        TextView textView2 = this.b;
        if (textView2 != null) {
            textView2.setText(info.getStatsValue());
        }
        TextView textView3 = this.c;
        if (textView3 != null) {
            textView3.setText("");
        }
        Text text = info.getText();
        if (text != null) {
            AnonymousClass0671.LIZ.getClass();
            C1596210rWy.LIZIZ.LJ(text, null, new C15812060x(0.0f), new InterfaceC1596470rXO() { // from class: X.07Zl
                @Override // X.InterfaceC1596470rXO
                public final void LIZ(IImageModel model) {
                    Intrinsics.checkNotNullParameter(model, "model");
                }

                @Override // X.InterfaceC1596470rXO
                public final void LIZJ(SpannableString spannable, C1596560rXX info2) {
                    Intrinsics.checkNotNullParameter(spannable, "spannable");
                    Intrinsics.checkNotNullParameter(info2, "info");
                    TextView textView4 = this.LIZ.c;
                    if (textView4 != null) {
                        textView4.setText(spannable);
                    }
                }
            });
        }
    }
}
