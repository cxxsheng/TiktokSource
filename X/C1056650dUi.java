package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dUi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1056650dUi implements InterfaceC1059160dYl {
    public final Context LIZ;
    public VideoCommentPageParam LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public float LJ;
    public float LJFF;
    public boolean LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public long LJIIIZ;
    public boolean LJIIJ;

    @Override // X.InterfaceC1059160dYl
    public final void LIZ(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!C1052960dOl.LJFF()) {
            return;
        }
        this.LJIIIIZZ = false;
        this.LJIIJ = false;
        this.LJIIIZ = System.currentTimeMillis();
        this.LJI = false;
        this.LJII = false;
        this.LJFF = event.getX();
        this.LJ = event.getY();
    }

    @Override // X.InterfaceC1059160dYl
    public final boolean LIZIZ(MotionEvent event) {
        boolean z;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!C1052960dOl.LJFF()) {
            return false;
        }
        float x = this.LJFF - event.getX();
        float y = this.LJ - event.getY();
        if (!this.LJI && !this.LJII && (y >= ((Number) this.LIZLLL.getValue()).intValue() || x >= ((Number) this.LIZLLL.getValue()).intValue())) {
            if (y >= ((Number) this.LIZLLL.getValue()).intValue() && Math.abs(x) * 0.5f < Math.abs(y)) {
                z = true;
            } else {
                z = false;
            }
            this.LJI = z;
            this.LJII = !z;
        }
        if (System.currentTimeMillis() - this.LJIIIZ >= ViewConfiguration.getLongPressTimeout()) {
            this.LJIIJ = true;
        }
        if (!this.LJI || this.LJIIIIZZ || this.LJIIJ) {
            return false;
        }
        this.LJIIIIZZ = true;
        C1052960dOl.LJIIIIZZ(this.LIZ, "comment_login_guide_slide", this.LIZIZ, null);
        return true;
    }

    public C1056650dUi(FragmentActivity context, VideoCommentPageParam commentParam) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(commentParam, "commentParam");
        this.LIZ = context;
        this.LIZIZ = commentParam;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 364));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 363));
    }
}
