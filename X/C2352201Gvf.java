package X;

import android.view.MotionEvent;
import android.view.View;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.1Gvf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2352201Gvf {
    public final C1H00 LIZ;
    public final Function1<List<String>, Unit> LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C2352201Gvf(C1H00 c1h00, Function1<? super List<String>, Unit> function1) {
        this.LIZ = c1h00;
        this.LIZIZ = function1;
    }

    public final boolean LIZ(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2 || action == 3) {
                    return true;
                }
            } else {
                List<String> listLIZJ = ((C2354731Gzk) this.LIZ).LIZJ(new C405050Fng((int) (motionEvent.getX() - view.getX()), (int) (motionEvent.getY() - view.getY()), view.getMeasuredWidth(), view.getMeasuredHeight()));
                if (listLIZJ != null && !listLIZJ.isEmpty()) {
                    this.LIZIZ.invoke(listLIZJ);
                    return true;
                }
            }
        } else {
            List<String> listLIZJ2 = ((C2354731Gzk) this.LIZ).LIZJ(new C405050Fng((int) (motionEvent.getX() - view.getX()), (int) (motionEvent.getY() - view.getY()), view.getMeasuredWidth(), view.getMeasuredHeight()));
            if (listLIZJ2 == null || listLIZJ2.isEmpty()) {
                return false;
            }
            return true;
        }
        return false;
    }
}
