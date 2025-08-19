package X;

import android.content.Context;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatTextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.api.common.TickListener;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OKA, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OKA extends AppCompatTextView implements TickListener {
    public final long a;
    public C0OK8 b;
    public StringBuilder c;
    public Function0<Unit> d;

    public final C0OK8 getCountDown() {
        return this.b;
    }

    public final StringBuilder getStringBuilder() {
        return this.c;
    }

    public final void setCountDown(C0OK8 c0ok8) {
        this.b = c0ok8;
    }

    public final void setStringBuilder(StringBuilder sb) {
        this.c = sb;
    }

    public final void setOnCountFinishCallback(Function0<Unit> finishAction) {
        Intrinsics.checkNotNullParameter(finishAction, "finishAction");
        this.d = finishAction;
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.pro17.car6.inf7.w.ECNewCountDownView", "com_bytedance_android_livesdk_livecommerce_promotion_cardV2_info_widget_ECNewCountDownView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.android.shopping.api.common.TickListener
    public final boolean onTick(long j) {
        int i;
        int i2;
        int i3;
        C0OK8 c0ok8 = this.b;
        if (c0ok8 != null) {
            long j2 = this.a;
            if (j < j2) {
                long j3 = j2 - j;
                String strLIZIZ = c0ok8.LIZIZ();
                String str = "";
                if (strLIZIZ == null) {
                    strLIZIZ = "";
                }
                String strLIZLLL = c0ok8.LIZLLL();
                if (strLIZLLL != null) {
                    str = strLIZLLL;
                }
                StringBuilder sb = this.c;
                double d = j3;
                if (d > 0.0d) {
                    i2 = (int) (d / 3600000);
                    double d2 = d - (3600000 * i2);
                    i3 = (int) (d2 / 60000);
                    i = (int) ((d2 - (60000 * i3)) / 1000);
                } else {
                    i = 0;
                    i2 = 0;
                    i3 = 0;
                }
                String string = getContext().getString(R.string.__res_0x7f1128a4, Integer.valueOf(i2));
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String string2 = getContext().getString(R.string.__res_0x7f1128a4, Integer.valueOf(i3));
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                String string3 = getContext().getString(R.string.__res_0x7f1128a4, Integer.valueOf(i));
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                if (sb != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(i2);
                    sb2.append(" 小时，");
                    sb2.append(i3);
                    sb2.append(" 分钟，");
                    sb2.append(i);
                    sb2.append(" 秒");
                    sb.append(StringBuilderCache.release(sb2));
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(strLIZIZ);
                sb3.append(string);
                sb3.append(':');
                sb3.append(string2);
                sb3.append(':');
                sb3.append(string3);
                sb3.append(str);
                setText(StringBuilderCache.release(sb3));
                return true;
            }
            Function0<Unit> function0 = this.d;
            if (function0 != null) {
                function0.invoke();
            }
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0OKA(Context context, long j) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = j;
    }
}
