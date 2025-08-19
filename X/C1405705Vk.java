package X;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05Vk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1405705Vk extends TouchDelegate {
    public final HashMap<View, TouchDelegate> LIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1405705Vk(View view) {
        super(new Rect(), view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ = new HashMap<>();
    }

    @Override // android.view.TouchDelegate
    public final boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        float x = event.getX();
        float y = event.getY();
        while (true) {
            boolean z = false;
            for (TouchDelegate touchDelegate : this.LIZ.values()) {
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
