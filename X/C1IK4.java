package X;

import android.content.Context;
import android.view.MotionEvent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IK4, reason: invalid class name */
/* loaded from: classes49.dex */
public class C1IK4 extends C2385661IKj {
    public final int LJ;
    public float LJFF;
    public float LJI;
    public Aweme LJII;
    public Context LJIIIIZZ;

    @Override // X.C2385661IKj
    public boolean LIZ() {
        return false;
    }

    public boolean LIZIZ(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (ev.getAction() == 0) {
            this.LJFF = ev.getX();
            this.LJI = ev.getY();
            return false;
        }
        return true;
    }

    public boolean LIZJ(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (ev.getAction() == 0) {
            this.LJFF = ev.getX();
            this.LJI = ev.getY();
            return false;
        }
        return false;
    }

    public C1IK4(int i, int i2, int i3) {
        super(0, 0, i2, i3);
        this.LJ = i;
    }
}
