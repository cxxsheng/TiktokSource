package X;

import android.view.View;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cJ0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1010950cJ0 {
    public final View LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final float LJ;
    public boolean LJFF;

    public C1010950cJ0(View view, int i, int i2) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ = view;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = DuxUnitExtensionKt.dp2px(30);
        this.LJ = view.getTranslationY();
    }
}
