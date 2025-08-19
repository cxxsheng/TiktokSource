package X;

import android.view.View;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.teen.base.utils.FloatUtils;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ryg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C717630Ryg {
    public final View LIZ;
    public final C0S1H LIZIZ;
    public final Function3<Float, Float, Float, Unit> LIZJ;
    public final Function4<Integer, Integer, Integer, Integer, Unit> LIZLLL;
    public int LJ;

    public final void LIZ(float f, int i, int i2) {
        if (this.LJ == Integer.MAX_VALUE && FloatUtils.floatsEqual(f, 1.0f)) {
            this.LJ = i2;
        }
        this.LIZJ.invoke(Float.valueOf(f), Float.valueOf(i), Float.valueOf((i2 - this.LJ) + 0.0f));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C717630Ryg(View view, C0S1H c0s1h, Function3<? super Float, ? super Float, ? super Float, Unit> scaleAnimLayouts, Function4<? super Integer, ? super Integer, ? super Integer, ? super Integer, Unit> scaleAnimFirstFrameView) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(scaleAnimLayouts, "scaleAnimLayouts");
        Intrinsics.checkNotNullParameter(scaleAnimFirstFrameView, "scaleAnimFirstFrameView");
        this.LIZ = view;
        this.LIZIZ = c0s1h;
        this.LIZJ = scaleAnimLayouts;
        this.LIZLLL = scaleAnimFirstFrameView;
        this.LJ = UserPublishActiveness.INVALID_VALUE;
    }
}
