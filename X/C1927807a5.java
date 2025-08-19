package X;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07a5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1927807a5 extends TouchDelegate {
    public final Map<View, Rect> LIZ;
    public View LIZIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1927807a5(View delegateView) {
        super(null, delegateView);
        Intrinsics.checkNotNullParameter(delegateView, "delegateView");
        this.LIZ = new LinkedHashMap();
    }

    @Override // android.view.TouchDelegate
    public final boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int x = (int) event.getX();
        int y = (int) event.getY();
        int actionMasked = event.getActionMasked();
        View view = null;
        if (actionMasked != 0) {
            if (actionMasked == 3) {
                this.LIZIZ = null;
            }
        } else {
            Iterator it = ((LinkedHashMap) this.LIZ).entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                if (((Rect) entry.getValue()).contains(x, y)) {
                    view = (View) entry.getKey();
                    break;
                }
            }
            this.LIZIZ = view;
        }
        View view2 = this.LIZIZ;
        if (view2 != null) {
            event.setLocation(view2.getWidth() / 2.0f, view2.getHeight() / 2.0f);
            return view2.dispatchTouchEvent(event);
        }
        return false;
    }
}
