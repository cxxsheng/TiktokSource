package X;

import android.view.MotionEvent;
import android.view.View;
import com.ss.android.ugc.aweme.search.voice.component.VosComponentImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gWu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1173330gWu extends AbstractViewOnTouchListenerC1173270gWo {
    public final /* synthetic */ C1173310gWs i;

    public C1173330gWu(C1173310gWs c1173310gWs) {
        this.i = c1173310gWs;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View v, MotionEvent event) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(event, "event");
        int action = event.getAction();
        if (action != 0) {
            if (action == 1 || action == 6) {
                if (this.i.LIZIZ().getVisibility() == 4) {
                    return false;
                }
                if (event.getY() - this.g > ((Number) this.i.LIZIZ.getValue()).doubleValue()) {
                    ((VosComponentImpl) this.i.LIZ.LIZ).LJIIZILJ();
                    return true;
                }
            }
            return true;
        }
        this.f = event.getX();
        this.g = event.getY();
        return true;
    }
}
