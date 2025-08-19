package X;

import android.graphics.PointF;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.campaign.float_pendant.FloatViewLayout;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fLz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1128120fLz {
    public final InterfaceC1128130fM0 LIZ;
    public final FloatViewLayout LIZIZ;
    public final Function1<PointF, Unit> LIZJ;
    public InterfaceC1129220fNl LIZLLL;
    public final MutableLiveData<Integer> LJ;
    public View LJFF;

    public final void LIZIZ(int i) {
        this.LIZ.getView().setVisibility(i);
        this.LIZIZ.setVisibility(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1128120fLz(InterfaceC1128130fM0 floatView, FloatViewLayout frameLayout, Function1<? super PointF, Unit> viewPositionChangeCallback) {
        Intrinsics.checkNotNullParameter(floatView, "floatView");
        Intrinsics.checkNotNullParameter(frameLayout, "frameLayout");
        Intrinsics.checkNotNullParameter(viewPositionChangeCallback, "viewPositionChangeCallback");
        this.LIZ = floatView;
        this.LIZIZ = frameLayout;
        this.LIZJ = viewPositionChangeCallback;
        this.LJ = frameLayout.getMState();
    }

    public final void LIZ(float f, float f2, boolean z) {
        Pair<Float, Float> pairLJIJ;
        if ((this.LIZIZ.getFloatViewConfig().LJIIJ || this.LIZIZ.getFloatViewConfig().LJIIJJI) && this.LIZIZ.getParent() != null) {
            pairLJIJ = this.LIZIZ.LJIJ(new Pair<>(Float.valueOf(f), Float.valueOf(f2)));
        } else {
            pairLJIJ = new Pair<>(Float.valueOf(f), Float.valueOf(f2));
        }
        this.LIZIZ.setX(pairLJIJ.getFirst().floatValue());
        this.LIZIZ.setY(pairLJIJ.getSecond().floatValue());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setPosition：");
        sb.append(new Pair(Float.valueOf(f), Float.valueOf(f2)));
        sb.append("  ");
        sb.append(pairLJIJ);
        sb.append(' ');
        sb.append(this.LIZIZ.getY());
        C1102220egD.LIZJ("FloatLayerInfo", StringBuilderCache.release(sb));
        if (z) {
            this.LIZJ.invoke(new PointF(pairLJIJ.getFirst().floatValue(), pairLJIJ.getSecond().floatValue()));
        }
    }
}
