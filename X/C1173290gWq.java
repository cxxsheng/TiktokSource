package X;

import android.view.MotionEvent;
import android.view.View;
import com.ss.android.ugc.aweme.search.voice.component.VosComponentImpl;
import com.ss.android.ugc.aweme.search.voice.panel.FullPanel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gWq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1173290gWq extends AbstractViewOnTouchListenerC1173270gWo {
    public final /* synthetic */ FullPanel i;

    public C1173290gWq(FullPanel fullPanel) {
        this.i = fullPanel;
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
                if (event.getX() - this.f > ((Number) this.i.LIZIZ.getValue()).doubleValue() || event.getY() - this.g > ((Number) this.i.LIZJ.getValue()).doubleValue()) {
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
