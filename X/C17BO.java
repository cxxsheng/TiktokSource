package X;

import Y.AObjectS180S0100000_43;
import android.graphics.RectF;
import android.view.View;
import androidx.lifecycle.MediatorLiveData;
import com.bytedance.android.livesdkapi.view.IRenderView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17BO, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17BO {
    public final C17C3 LIZ;
    public final View LIZIZ;
    public final Function1<RectF, Unit> LIZJ;
    public final Function1<Float, Unit> LIZLLL;
    public final C17CS LJ;
    public final AObjectS180S0100000_43 LJFF;
    public IRenderView LJI;
    public Float LJII;

    public final void LIZ() {
        View selfView;
        IRenderView iRenderView = this.LJI;
        if (iRenderView != null && (selfView = iRenderView.getSelfView()) != null) {
            float scaleX = selfView.getScaleX();
            if (scaleX != selfView.getScaleY() || Intrinsics.areEqual(scaleX, this.LJII)) {
                return;
            }
            this.LIZLLL.invoke(Float.valueOf(scaleX));
            this.LJII = Float.valueOf(scaleX);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C17BO(C17C3 scope, View container, Function1<? super RectF, Unit> callback, Function1<? super Float, Unit> pkScaleCallback) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(pkScaleCallback, "pkScaleCallback");
        this.LIZ = scope;
        this.LIZIZ = container;
        this.LIZJ = callback;
        this.LIZLLL = pkScaleCallback;
        this.LJ = new C17CS(container, callback);
        this.LJFF = new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 152);
    }
}
