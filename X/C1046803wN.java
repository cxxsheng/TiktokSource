package X;

import android.content.Context;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatTextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03wN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1046803wN extends AppCompatTextView {
    public String a;

    public C1046803wN() {
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1046803wN(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ir.ui.ECCustomizedCountDownView", "com_bytedance_android_livesdk_livecommerce_iron_ui_ECCustomizedCountDownView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJIJJ(long j) {
        int i;
        int i2;
        int i3;
        if (j < 86400000) {
            double d = j;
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
            StringBuilder sb = StringBuilderCache.get();
            sb.append(string);
            sb.append(':');
            sb.append(string2);
            sb.append(':');
            sb.append(string3);
            String strRelease = StringBuilderCache.release(sb);
            if (!Intrinsics.areEqual(this.a, strRelease)) {
                this.a = strRelease;
                setText(strRelease);
                return;
            }
            return;
        }
        String string4 = getContext().getString(R.string.__res_0x7f112816, Integer.valueOf((int) (j / 86400000)));
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        if (Intrinsics.areEqual(this.a, string4)) {
            return;
        }
        this.a = string4;
        setText(string4);
    }
}
