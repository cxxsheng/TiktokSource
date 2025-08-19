package X;

import android.view.ViewGroup;
import com.ss.ugc.android.editor.bottom.DefaultBottomPanel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SId, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C723160SId {
    public final Function1<DefaultBottomPanel, Unit> LIZ;
    public final Function2<C0SIX, ViewGroup, Unit> LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C723160SId(Function1<? super DefaultBottomPanel, Unit> onUIInitFinish, Function2<? super C0SIX, ? super ViewGroup, Unit> dispatchRegister) {
        Intrinsics.checkNotNullParameter(onUIInitFinish, "onUIInitFinish");
        Intrinsics.checkNotNullParameter(dispatchRegister, "dispatchRegister");
        this.LIZ = onUIInitFinish;
        this.LIZIZ = dispatchRegister;
    }
}
