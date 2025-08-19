package X;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lxu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C564270Lxu extends TouchDelegate {
    public static final Rect LIZLLL = new Rect();
    public final View LIZ;
    public final ArrayList<TouchDelegate> LIZIZ;
    public TouchDelegate LIZJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C564270Lxu(View mAnchorView) {
        super(LIZLLL, mAnchorView);
        Intrinsics.checkNotNullParameter(mAnchorView, "mAnchorView");
        this.LIZ = mAnchorView;
        this.LIZIZ = new ArrayList<>();
    }

    @Override // android.view.TouchDelegate
    public final boolean onTouchEvent(MotionEvent event) {
        TouchDelegate next;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getAction() == 0) {
            Iterator<TouchDelegate> it = this.LIZIZ.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (next.onTouchEvent(event)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            TouchDelegate touchDelegate = next;
            this.LIZJ = touchDelegate;
            if (touchDelegate != null) {
                return true;
            }
            return false;
        }
        TouchDelegate touchDelegate2 = this.LIZJ;
        if (touchDelegate2 != null && touchDelegate2.onTouchEvent(event)) {
            return true;
        }
        return false;
    }
}
