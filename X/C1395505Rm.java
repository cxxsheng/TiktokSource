package X;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05Rm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1395505Rm extends TouchDelegate {
    public final List<TouchDelegate> LIZ;

    public C1395505Rm(View view) {
        Rect rect = new Rect();
        Intrinsics.checkNotNullParameter(view, "view");
        super(rect, view);
        this.LIZ = new ArrayList();
    }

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
}
