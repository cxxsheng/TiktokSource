package X;

import android.text.style.ClickableSpan;
import android.view.MotionEvent;
import android.view.View;
import com.ss.android.ugc.aweme.model.TextExtraStruct;

/* renamed from: X.0hhg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public abstract class AbstractC1218450hhg extends ClickableSpan implements InterfaceC1218460hhh {
    public boolean a;

    @Override // X.InterfaceC1218460hhh
    public /* synthetic */ TextExtraStruct LIZ() {
        return null;
    }

    public void LIZIZ(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1 && action != 3) {
                return;
            }
            this.a = false;
            view.invalidate();
            return;
        }
        this.a = true;
        view.invalidate();
    }
}
