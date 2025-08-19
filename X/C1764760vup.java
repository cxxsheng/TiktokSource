package X;

import android.app.Application;
import android.content.Context;
import androidx.lifecycle.LifecycleObserver;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.vesdk.VECameraCapture;
import com.ss.android.vesdk.VERecorder;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vup, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1764760vup {
    public final Context LIZ;
    public final C1770650w4K LIZIZ;
    public final Function1<? super VERecorder, ? extends LifecycleObserver> LIZJ;
    public final Function1<? super InterfaceC1765840vwZ, ? extends LifecycleObserver> LIZLLL;
    public Function0<? extends VERecorder> LJ;
    public Function0<? extends VECameraCapture> LJFF;
    public Function0<? extends C1764010vtc> LJI;
    public Function0<Boolean> LJII;

    public C1764760vup() {
        throw null;
    }

    public C1764760vup(Function1 function1, Function1 function12, Function0 interceptCallbacks) {
        Application context = CukaieManifest.LIZ();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(interceptCallbacks, "interceptCallbacks");
        this.LIZ = context;
        this.LIZIZ = null;
        this.LIZJ = function1;
        this.LIZLLL = function12;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
        this.LJII = interceptCallbacks;
    }
}
