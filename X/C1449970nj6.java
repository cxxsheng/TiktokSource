package X;

import android.view.View;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.Rect;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0nj6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1449970nj6 {
    public static final /* synthetic */ int LIZ = 0;

    public static Rect LIZ(View view) {
        if (view != null) {
            return new Rect(MathKt__MathJVMKt.roundToInt(view.getX()), MathKt__MathJVMKt.roundToInt(view.getY()), view.getWidth(), view.getHeight());
        }
        return new Rect(0, 0, 0, 0);
    }
}
