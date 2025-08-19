package X;

import Y.AConsumerS133S0100000_46;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.longlyrics.indicatorlyrics.indicator.UpdateIndicatorViewType;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.longlyrics.theme.LongLyricsTheme;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AuU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2198591AuU extends AbstractC2198651Aua<C2198781Aun> implements InterfaceC2255908lu {
    public Disposable c;
    public LongLyricsTheme d;

    @Override // X.InterfaceC2255908lu
    public void onReceiveFirstMoveEvent() {
        C2198841Aut.onReceiveFirstMoveEvent(this);
    }

    @Override // X.InterfaceC2255908lu
    public void onReceiveUpEvent() {
        C2198841Aut.onReceiveUpEvent(this);
    }

    public C2198591AuU() {
        super(null);
        this.d = LongLyricsTheme.f11286J;
    }

    @Override // X.AbstractC2198651Aua
    public final void LIZ() {
        Disposable disposable = this.c;
        if (disposable != null) {
            disposable.dispose();
        }
        super.LIZ();
    }

    @Override // X.InterfaceC2255908lu
    public final void y70(Integer num, Integer num2) {
        if (num2 != null) {
            float fIntValue = this.d.v * num2.intValue();
            int i = C2198541AuP.LIZ[this.d.y.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                fIntValue -= this.d.w * 0.5f;
            }
            LIZIZ(new C2198781Aun(UpdateIndicatorViewType.INIT, Integer.valueOf((int) fIntValue), "", false, false));
        }
    }

    public final void LIZJ(Boolean bool, boolean z, int i, long j, boolean z2, UpdateIndicatorViewType updateIndicatorViewType) {
        Integer num;
        Intrinsics.checkNotNullParameter(updateIndicatorViewType, "updateIndicatorViewType");
        if (!Intrinsics.areEqual(bool, Boolean.TRUE)) {
            return;
        }
        Integer num2 = null;
        String str = null;
        if (!z && i == 0) {
            Disposable disposable = this.c;
            if (disposable != null && !disposable.isDisposed()) {
                return;
            }
            UpdateIndicatorViewType updateIndicatorViewType2 = UpdateIndicatorViewType.COUNT_DOWN_TIME_UP;
            C2198781Aun c2198781Aun = (C2198781Aun) this.a.getValue();
            if (c2198781Aun != null) {
                num = c2198781Aun.LIZIZ;
            } else {
                num = null;
            }
            C2198781Aun c2198781Aun2 = (C2198781Aun) this.a.getValue();
            if (c2198781Aun2 != null) {
                str = c2198781Aun2.LIZJ;
            }
            this.c = Observable.just(new C2198781Aun(updateIndicatorViewType2, num, str, false, true)).delay(PageSessionHandleDelay.DEFAULT, TimeUnit.MILLISECONDS).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(this, 566), 100), new AConsumerS133S0100000_46((Function1) AFLambdaS387S0000000_29.get$arr$(149), 100));
            return;
        }
        Disposable disposable2 = this.c;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        if (!this.d.x) {
            return;
        }
        C2198781Aun c2198781Aun3 = (C2198781Aun) this.a.getValue();
        if (c2198781Aun3 != null) {
            num2 = c2198781Aun3.LIZIZ;
        }
        LIZIZ(new C2198781Aun(updateIndicatorViewType, num2, C21754619yH.LIZ(3, j), z2, false));
    }
}
