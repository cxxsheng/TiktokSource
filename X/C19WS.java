package X;

import Y.AObserverS401S0200000_44;
import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.ability.UploadReason;
import com.ss.android.ugc.aweme.homepage.experiment.HomeScrollMonitorConfigExp;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19WS, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19WS {
    public static final int LJII;
    public final int LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public float LIZLLL;
    public float LJ;
    public int LJFF;
    public Boolean LJI;

    static {
        C21330118Sq c21330118Sq = HomeScrollMonitorConfigExp.LIZ;
        LJII = HomeScrollMonitorConfigExp.LIZLLL;
    }

    public C19WS(FragmentActivity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = ViewConfiguration.get(context).getScaledTouchSlop();
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1((Context) context, 263));
        this.LIZIZ = lazy;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(613));
        AbstractC21647719h2 abstractC21647719h2 = (AbstractC21647719h2) lazy.getValue();
        if (abstractC21647719h2 != null) {
            abstractC21647719h2.ul1(context, new AObserverS401S0200000_44(abstractC21647719h2, this, 2));
        }
    }

    public final void onMonitorTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        if (motionEvent == null) {
            return;
        }
        int action = motionEvent.getAction();
        Boolean bool = null;
        if (action != 0) {
            boolean z3 = false;
            if (action != 1) {
                if (action == 2 && this.LJI == null) {
                    float x = motionEvent.getX() - this.LIZLLL;
                    float y = motionEvent.getY() - this.LJ;
                    if (x < 0.0f && Math.abs(x) > this.LIZ && Math.abs(x) * 0.5f > Math.abs(y)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (x > 0.0f && Math.abs(x) > this.LIZ) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (Math.abs(y) > this.LIZ && Math.abs(x) * 0.5f < Math.abs(y)) {
                        z3 = true;
                    }
                    if (z) {
                        bool = Boolean.TRUE;
                    } else if (z2 || z3) {
                        bool = Boolean.FALSE;
                    }
                    this.LJI = bool;
                    return;
                }
                return;
            }
            if (this.LIZLLL - motionEvent.getX() > this.LIZ * 3 && Intrinsics.areEqual(this.LJI, Boolean.TRUE)) {
                int i = this.LJFF + 1;
                this.LJFF = i;
                if (i < LJII) {
                    return;
                }
                this.LJFF = 0;
                C19WV c19wv = (C19WV) this.LIZJ.getValue();
                if (c19wv == null) {
                    return;
                }
                c19wv.Lj(UploadReason.LEFT_SLIDE_TO_THRESHOLD);
                return;
            }
            if (!Intrinsics.areEqual(this.LJI, Boolean.FALSE)) {
                return;
            }
            this.LJFF = 0;
            return;
        }
        this.LIZLLL = motionEvent.getX();
        this.LJ = motionEvent.getY();
        this.LJI = null;
    }
}
