package X;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05Te, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1399905Te extends TouchDelegate {
    public final View LIZ;
    public final HashMap<View, TouchDelegate> LIZIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1399905Te(View view) {
        super(new Rect(), view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ = view;
        this.LIZIZ = new HashMap<>();
    }

    @Override // android.view.TouchDelegate
    public final boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        float x = event.getX();
        float y = event.getY();
        while (true) {
            boolean z = false;
            for (TouchDelegate touchDelegate : this.LIZIZ.values()) {
                Intrinsics.checkNotNullExpressionValue(touchDelegate, "next(...)");
                event.setLocation(x, y);
                if (touchDelegate.onTouchEvent(event) || z) {
                    z = true;
                }
            }
            return z;
        }
    }
}
