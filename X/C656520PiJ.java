package X;

import X.C656520PiJ;
import X.InterfaceC656540PiL;
import Y.AConsumerS102S0100000_15;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatTextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS488S0200000_15;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PiJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C656520PiJ extends AppCompatTextView {
    public Disposable a;

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        Disposable disposable;
        super.onDetachedFromWindow();
        Disposable disposable2 = this.a;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.a) != null) {
            disposable.dispose();
        }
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.sol.v.CountDownTextView", "com_bytedance_android_live_soloktv_view_CountDownTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJIJJ(final C653570PdY c653570PdY) {
        final long j = 3;
        final long j2 = 0;
        this.a = C1631590sS2.LIZIZ(0L, 1L, TimeUnit.SECONDS).take(4L).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS102S0100000_15((Function1) new Function1<Long, Unit>() { // from class: com.bytedance.android.live.soloktv.view.CountDownTextView$startCountDown$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Long l) {
                InterfaceC656540PiL interfaceC656540PiL;
                InterfaceC656540PiL interfaceC656540PiL2;
                Long l2 = l;
                if (l2 != null && l2.longValue() == 0 && (interfaceC656540PiL2 = c653570PdY) != null) {
                    interfaceC656540PiL2.LIZIZ(this);
                }
                C656520PiJ c656520PiJ = this;
                long j3 = j;
                Intrinsics.checkNotNull(l2);
                c656520PiJ.setText(String.valueOf(j3 - l2.longValue()));
                InterfaceC656540PiL interfaceC656540PiL3 = c653570PdY;
                if (interfaceC656540PiL3 != null) {
                    C656520PiJ c656520PiJ2 = this;
                    l2.longValue();
                    interfaceC656540PiL3.LIZJ(c656520PiJ2);
                }
                if (l2.longValue() == j - j2 && (interfaceC656540PiL = c653570PdY) != null) {
                    interfaceC656540PiL.LIZ(this);
                }
                return Unit.INSTANCE;
            }
        }, 162), new AConsumerS102S0100000_15((Function1) new ALambdaS488S0200000_15(c653570PdY, this, 57), 162), new Action() { // from class: X.0PiK
            @Override // io.reactivex.functions.Action
            public final void run() {
                InterfaceC656540PiL interfaceC656540PiL = c653570PdY;
                if (interfaceC656540PiL != null) {
                    interfaceC656540PiL.LIZ(this);
                }
                Disposable disposable = this.a;
                if (disposable != null) {
                    disposable.dispose();
                }
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C656520PiJ(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        setTextSize(C1621630sBy.LIZJ(15.0f));
        setTextColor(-1);
        setGravity(17);
        setIncludeFontPadding(false);
        setVisibility(8);
    }
}
