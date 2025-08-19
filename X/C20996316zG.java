package X;

import Y.AObjectS521S0100000_43;
import android.content.Context;
import android.widget.FrameLayout;
import androidx.lifecycle.MutableLiveData;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16zG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20996316zG {
    public final Context LIZ;
    public final FrameLayout LIZIZ;
    public final MutableLiveData<List<C20971516vG>> LIZJ;
    public final Lazy LIZLLL;
    public boolean LJ;

    public C20996316zG(Context context, FrameLayout container, MutableLiveData<List<C20971516vG>> windowStatus) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(windowStatus, "windowStatus");
        this.LIZ = context;
        this.LIZIZ = container;
        this.LIZJ = windowStatus;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new AObjectS521S0100000_43(this, 3));
    }
}
