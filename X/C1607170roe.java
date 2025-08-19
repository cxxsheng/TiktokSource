package X;

import android.graphics.PointF;
import android.view.View;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.live.barrage.barrage.AbsBarrage;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0roe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1607170roe implements C07T3 {
    public final View LIZ;
    public final Function2<AbsBarrage, PointF, Unit> LIZIZ;
    public boolean LIZJ;
    public final RunnableC1607190rog LIZLLL;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0rog] */
    public C1607170roe(View view, Function2<? super AbsBarrage, ? super PointF, Unit> onClickMethod) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(onClickMethod, "onClickMethod");
        this.LIZ = view;
        this.LIZIZ = onClickMethod;
        this.LIZJ = true;
        this.LIZLLL = new Runnable() { // from class: X.0rog
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZJ = true;
            }
        };
    }
}
