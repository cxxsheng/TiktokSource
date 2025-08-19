package X;

import Y.AConsumerS117S0100000_30;
import android.content.Context;
import android.graphics.Typeface;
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

/* renamed from: X.0nxM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1458810nxM implements InterfaceC1458670nx8 {
    public final Context a;
    public final ViewGravity b;
    public final Function1<ViewSize, Unit> c;
    public final C1458900nxV d;
    public final C1458880nxT e;
    public final int f;
    public boolean g;
    public final C1457080nuZ h;
    public final CompositeDisposable i;
    public MessageController j;

    public final void LIZIZ() {
        ViewSize viewSize = ViewSize.LJ;
        LJ(viewSize);
        setVisibility(8);
        this.e.LJFF(viewSize);
        this.e.g.setVisibility(8);
    }

    public final MessageController LIZ() {
        if (this.j == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.b);
            sb.append(" Snapped:");
            this.j = new MessageController(StringBuilderCache.release(sb), this.a, this.b, this.e, this.h, 1, FloatWindowSetting.LIZJ(C1456410ntU.LIZ), this.c);
        }
        return this.j;
    }

    public final void LIZJ() {
        int iLongValue = (int) (this.h.ll1().getValue().longValue() - this.h.il1().getValue().longValue());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("total : ");
        sb.append(this.h.ll1().getValue().longValue());
        sb.append(" read count ");
        sb.append(this.h.il1().getValue().longValue());
        FloatWindowDebugLog.LIZIZ("SnappedView", StringBuilderCache.release(sb));
        if (iLongValue <= 0) {
            this.d.LJI().setVisibility(8);
        } else if (iLongValue < 100) {
            this.d.LJI().setVisibility(0);
            this.d.LJI().setText(String.valueOf(iLongValue));
        } else {
            this.d.LJI().setVisibility(0);
            this.d.LJI().setText("99+");
        }
        this.d.LJI().setTypeface(Typeface.DEFAULT_BOLD);
    }

    public final void LIZLLL(C1458720nxD position) {
        int i;
        Intrinsics.checkNotNullParameter(position, "position");
        int i2 = C1458830nxO.LIZ;
        ViewGravity viewGravity = this.b;
        Intrinsics.checkNotNullParameter(viewGravity, "viewGravity");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getMinScreenX:");
        sb.append(C1458830nxO.LJIIJ(viewGravity));
        FloatWindowDebugLog.LIZIZ("WindowSafeBorder", StringBuilderCache.release(sb));
        if (C1458830nxO.LJII) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getOptiSnapX,landscapeNeedMarginSafeInset=true,getOptiSnapX:");
            int i3 = -C1458830nxO.LJ;
            sb2.append(C1458830nxO.LJI + i3);
            FloatWindowDebugLog.LIZIZ("WindowSafeBorder", StringBuilderCache.release(sb2));
            i = i3 + C1458830nxO.LJI;
        } else {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("getOptiSnapX,landscapeNeedMarginSafeInset=false,getOptiSnapX:");
            i = -C1458830nxO.LJ;
            sb3.append(i);
            FloatWindowDebugLog.LIZIZ("WindowSafeBorder", StringBuilderCache.release(sb3));
        }
        if (position.LIZ < i) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("SnappedViewTag,special,position.x:");
            sb4.append(position.LIZ);
            sb4.append(" < snapX:");
            sb4.append(i);
            FloatWindowDebugLog.LIZIZ("WindowSafeBorder", StringBuilderCache.release(sb4));
            this.d.LJ(new C1458720nxD(i, position.LIZIZ));
            this.e.LJ(new C1458720nxD(i + this.f, position.LIZIZ));
            return;
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("normal,position.x:");
        sb5.append(position.LIZ);
        sb5.append(" > snapX:");
        sb5.append(i);
        FloatWindowDebugLog.LIZIZ("WindowSafeBorder", StringBuilderCache.release(sb5));
        this.d.LJ(position);
        this.e.LJ(new C1458720nxD(position.LIZ + this.f, position.LIZIZ));
    }

    public final void LJ(ViewSize size) {
        int iLIZ;
        Intrinsics.checkNotNullParameter(size, "size");
        C1458900nxV c1458900nxV = this.d;
        ViewSize viewSize = c1458900nxV.e;
        c1458900nxV.LJFF(size);
        ViewSize viewSize2 = ViewSize.LJFF;
        if (Intrinsics.areEqual(viewSize, viewSize2) && Intrinsics.areEqual(size, ViewSize.LJ)) {
            this.g = false;
            this.i.clear();
            MessageController messageControllerLIZ = LIZ();
            if (messageControllerLIZ != null) {
                messageControllerLIZ.LJFF();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.b);
            sb.append(" onHide");
            FloatWindowDebugLog.LIZIZ("SnappedView", StringBuilderCache.release(sb));
        }
        if (Intrinsics.areEqual(viewSize, ViewSize.LJ) && Intrinsics.areEqual(size, viewSize2)) {
            this.g = true;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.b);
            sb2.append(" onShow");
            FloatWindowDebugLog.LIZIZ("SnappedView", StringBuilderCache.release(sb2));
            MessageController messageControllerLIZ2 = LIZ();
            if (messageControllerLIZ2 != null) {
                messageControllerLIZ2.LJI();
            }
            if (!FloatWindowSetting.LJFF() && !FloatWindowSetting.LJI()) {
                LIZJ();
                RxUtilKt.LIZIZ(this.h.nl1().onEvent().subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 78), 46)), this.i);
                return;
            }
            this.d.LJI().setVisibility(8);
            C1457080nuZ c1457080nuZ = this.h;
            C951570alE c951570alE = c1457080nuZ.e;
            KProperty<?>[] kPropertyArr = C1457080nuZ.E;
            RxUtilKt.LIZIZ(((InterfaceC1162204Zt) c951570alE.LIZ(c1457080nuZ, kPropertyArr[3])).onValueChanged().subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 76), 46)), this.i);
            C1457080nuZ c1457080nuZ2 = this.h;
            RxUtilKt.LIZIZ(((InterfaceC1162204Zt) c1457080nuZ2.g.LIZ(c1457080nuZ2, kPropertyArr[5])).onValueChanged().subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 77), 46)), this.i);
            Integer value = this.h.cl1().getValue();
            if (value != null) {
                iLIZ = value.intValue();
            } else {
                iLIZ = FloatWindowSetting.LIZLLL().LIZ();
            }
            this.e.g.getNormalLayout().setAlpha(1 - (iLIZ / 100));
        }
    }

    public C1458810nxM(FragmentActivity context, ViewGravity gravity, Function1 safeBorderChecker) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(gravity, "gravity");
        Intrinsics.checkNotNullParameter(safeBorderChecker, "safeBorderChecker");
        this.a = context;
        this.b = gravity;
        this.c = safeBorderChecker;
        this.d = new C1458900nxV(context, gravity);
        this.e = new C1458880nxT(context, gravity);
        this.f = C1621630sBy.LIZJ(38.0f);
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(C1457080nuZ.class);
        Intrinsics.checkNotNull(c1627510sLSLJFF, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.FloatWindowDataContext");
        this.h = (C1457080nuZ) c1627510sLSLJFF;
        this.i = new CompositeDisposable();
    }
}
