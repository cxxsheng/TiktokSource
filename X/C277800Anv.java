package X;

import android.view.MotionEvent;
import com.bytedance.android.livesdk.widget.LiveVerticalViewPager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Anv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C277800Anv implements C1EYF {
    public float LIZ;
    public final /* synthetic */ LiveVerticalViewPager LIZIZ;
    public final /* synthetic */ C279790Ar8 LIZJ;

    @Override // X.C1EYF
    public final boolean onInterceptTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (ev.getAction() == 0) {
            this.LIZ = ev.getY();
            this.LIZIZ.setIgnoreSpeed(false);
        } else if (ev.getAction() == 2 && this.LIZJ.bl1(ev.getY() - this.LIZ)) {
            this.LIZIZ.requestDisallowInterceptTouchEvent(true);
            return true;
        }
        return false;
    }

    @Override // X.C1EYF
    public final boolean onTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (!this.LIZJ.bl1(ev.getY() - this.LIZ)) {
            return false;
        }
        if (ev.getAction() == 2) {
            return true;
        }
        if (ev.getAction() == 1) {
            this.LIZIZ.setIgnoreSpeed(true);
        }
        return false;
    }

    public C277800Anv(LiveVerticalViewPager liveVerticalViewPager, C279790Ar8 c279790Ar8) {
        this.LIZIZ = liveVerticalViewPager;
        this.LIZJ = c279790Ar8;
    }
}
