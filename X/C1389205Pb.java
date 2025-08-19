package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05Pb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1389205Pb extends FrameLayout {
    public static final SimpleDateFormat c = new SimpleDateFormat("HH:mm:ss", Locale.CHINA);
    public final Lazy a;
    public final Lazy b;

    private final TextView getTvText() {
        return (TextView) this.a.getValue();
    }

    private final TextView getTvTime() {
        return (TextView) this.b.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1389205Pb(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 371));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 372));
        View.inflate(context, R.layout.__res_0x7f0d2c34, this);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.qr.ass36.log.ScanLogItemView", "com_ss_android_ugc_aweme_qrcode_assist_log_ScanLogItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setItem(C1389305Pc c1389305Pc) {
        if (c1389305Pc == null) {
            return;
        }
        TextView tvTime = getTvTime();
        if (tvTime != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(c.format(new Date(c1389305Pc.LIZJ)));
            sb.append(':');
            tvTime.setText(StringBuilderCache.release(sb));
        }
        TextView tvText = getTvText();
        if (tvText != null) {
            tvText.setText(c1389305Pc.LIZ);
        }
        TextView tvText2 = getTvText();
        if (tvText2 != null) {
            tvText2.setSelected(c1389305Pc.LIZIZ);
        }
    }
}
