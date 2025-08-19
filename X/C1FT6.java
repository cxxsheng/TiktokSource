package X;

import android.view.View;
import android.view.ViewGroup;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FT6, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FT6 {
    public final View LIZ;
    public final ViewGroup LIZIZ;
    public final List<? extends View> LIZJ;
    public View LIZLLL;
    public View LJ;
    public int LJFF;

    public C1FT6(View observeView, ViewGroup buttons, List<? extends View> changeViewList) {
        Intrinsics.checkNotNullParameter(observeView, "observeView");
        Intrinsics.checkNotNullParameter(buttons, "buttons");
        Intrinsics.checkNotNullParameter(changeViewList, "changeViewList");
        this.LIZ = observeView;
        this.LIZIZ = buttons;
        this.LIZJ = changeViewList;
    }
}
