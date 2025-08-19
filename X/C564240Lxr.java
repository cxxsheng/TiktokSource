package X;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lxr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C564240Lxr extends TouchDelegate {
    public final List<TouchDelegate> LIZ;

    @Override // android.view.TouchDelegate
    public final boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        float x = event.getX();
        float y = event.getY();
        while (true) {
            boolean z = false;
            for (TouchDelegate touchDelegate : this.LIZ) {
                event.setLocation(x, y);
                if (touchDelegate.onTouchEvent(event) || z) {
                    z = true;
                }
            }
            return z;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C564240Lxr(View view, Rect emptyRect) {
        super(emptyRect, view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(emptyRect, "emptyRect");
        this.LIZ = new ArrayList();
    }
}
