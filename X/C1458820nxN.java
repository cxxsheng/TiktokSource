package X;

import Y.AConsumerS117S0100000_30;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.log.FloatWindowDebugLog;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.setting.FloatWindowSetting;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.ViewGravity;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.ViewSize;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.message.anim.MessageController;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* renamed from: X.0nxN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1458820nxN implements InterfaceC1458670nx8 {
    public final Context a;
    public final ViewGravity b;
    public final Function1<ViewSize, Unit> c;
    public final C1458890nxU d;
    public final C1458880nxT e;
    public final int f;
    public final C1457080nuZ g;
    public boolean h;
    public final CompositeDisposable i;
    public MessageController j;

    public final View LIZ() {
        return this.d.g.H1();
    }

    public final float LIZIZ() {
        int iLIZ;
        Integer value = this.g.cl1().getValue();
        if (value != null) {
            iLIZ = value.intValue();
        } else {
            iLIZ = FloatWindowSetting.LIZLLL().LIZ();
        }
        return iLIZ;
    }

    public final void LIZLLL() {
        ViewSize viewSize = ViewSize.LJ;
        LJII(viewSize);
        this.d.g.setVisibility(8);
        this.e.LJFF(viewSize);
        this.e.g.setVisibility(8);
    }

    public final void LJFF() {
        LJII(ViewSize.LJII);
        LIZ().setAlpha(1.0f);
        this.d.g.setVisibility(0);
    }

    public final MessageController LIZJ() {
        if (this.j == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.b);
            sb.append(" Half:");
            this.j = new MessageController(StringBuilderCache.release(sb), this.a, this.b, this.e, this.g, 2, FloatWindowSetting.LIZJ(C1456390ntS.LIZ), this.c);
        }
        return this.j;
    }

    public final void LJ(float f) {
        float f2 = 1 - (f / 100);
        this.d.g.E1().setAlpha(f2);
        this.e.g.getNormalLayout().setAlpha(f2);
    }

    public final void LJI(C1458720nxD position) {
        Intrinsics.checkNotNullParameter(position, "position");
        this.d.LJ(position);
        this.e.LJ(new C1458720nxD(position.LIZ, position.LIZIZ + this.f));
    }

    public final void LJII(ViewSize size) {
        Intrinsics.checkNotNullParameter(size, "size");
        this.d.LJFF(size);
        if (this.h && Intrinsics.areEqual(size, ViewSize.LJ)) {
            this.h = false;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.b);
            sb.append(" onHide");
            FloatWindowDebugLog.LIZIZ("HalfExpandedView", StringBuilderCache.release(sb));
            this.i.clear();
            MessageController messageControllerLIZJ = LIZJ();
            if (messageControllerLIZJ != null) {
                messageControllerLIZJ.LJFF();
            }
        }
        if (!this.h && Intrinsics.areEqual(size, ViewSize.LJII)) {
            this.h = true;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.b);
            sb2.append(" onShow");
            FloatWindowDebugLog.LIZIZ("HalfExpandedView", StringBuilderCache.release(sb2));
            MessageController messageControllerLIZJ2 = LIZJ();
            if (messageControllerLIZJ2 != null) {
                messageControllerLIZJ2.LJI();
            }
            C1457080nuZ c1457080nuZ = this.g;
            C951570alE c951570alE = c1457080nuZ.e;
            KProperty<?>[] kPropertyArr = C1457080nuZ.E;
            RxUtilKt.LIZIZ(((InterfaceC1162204Zt) c951570alE.LIZ(c1457080nuZ, kPropertyArr[3])).onValueChanged().subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 72), 45)), this.i);
            C1457080nuZ c1457080nuZ2 = this.g;
            RxUtilKt.LIZIZ(((InterfaceC1162204Zt) c1457080nuZ2.g.LIZ(c1457080nuZ2, kPropertyArr[5])).onValueChanged().subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 73), 45)), this.i);
            RxUtilKt.LIZIZ(this.g.dl1().onValueChanged().subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 74), 45)), this.i);
            RxUtilKt.LIZIZ(this.g.al1().onValueChanged().subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 75), 45)), this.i);
            this.d.g.D1().setText(this.g.al1().getValue());
            this.d.g.I1().setText(this.g.dl1().getValue());
            LJ(LIZIZ());
        }
    }

    public C1458820nxN(FragmentActivity context, ViewGravity gravity, Function1 safeBorderChecker) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(gravity, "gravity");
        Intrinsics.checkNotNullParameter(safeBorderChecker, "safeBorderChecker");
        this.a = context;
        this.b = gravity;
        this.c = safeBorderChecker;
        this.d = new C1458890nxU(context, gravity);
        this.e = new C1458880nxT(context, gravity);
        this.f = C1621630sBy.LIZJ(34.0f);
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(C1457080nuZ.class);
        Intrinsics.checkNotNull(c1627510sLSLJFF, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.FloatWindowDataContext");
        this.g = (C1457080nuZ) c1627510sLSLJFF;
        this.i = new CompositeDisposable();
    }
}
