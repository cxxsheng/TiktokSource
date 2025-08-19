package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.ss.ugc.live.barrage.barrage.AbsBarrage;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS1017S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0roZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public class C1607120roZ extends AbsBarrage {
    public final Context LJIILLIIL;
    public final Function3<Bitmap, Integer, Integer, Unit> LJIIZILJ;
    public int LJIJ;
    public View LJIJI;
    public Bitmap LJIJJ;

    @Override // com.ss.ugc.live.barrage.barrage.AbsBarrage
    public final Bitmap LJII() {
        return this.LJIJJ;
    }

    @Override // com.ss.ugc.live.barrage.barrage.AbsBarrage
    public void LJIIIZ() {
        Bitmap bitmap = this.LJIJJ;
        if (bitmap != null) {
            this.LJIIL.LIZLLL.LIZIZ(bitmap);
        }
    }

    @Override // com.ss.ugc.live.barrage.barrage.AbsBarrage
    public final void LJIIJ() {
        View view = this.LJIJI;
        if (view != null) {
            LJIILLIIL(view);
            return;
        }
        int i = this.LJIJ;
        if (i <= 0) {
            return;
        }
        this.LJIJ = i;
        this.LJIJI = null;
        View viewInflate = LayoutInflater.from(this.LJIILLIIL).inflate(i, (ViewGroup) null);
        Intrinsics.checkExpressionValueIsNotNull(viewInflate, "LayoutInflater.from(context).inflate(id, null)");
        LJIILLIIL(viewInflate);
    }

    @Deprecated(message = "Use non-arg updateView() instead")
    public final void LJIILLIIL(View view) {
        this.LJIJI = view;
        this.LJIJ = -1;
        if (this.LJI == AbsBarrage.State.PREPARING || this.LJI == AbsBarrage.State.VISIBLE) {
            C1607110roY c1607110roY = this.LJIIL;
            c1607110roY.LJ.execute(new RunnableC1607090roW(view, c1607110roY.LIZLLL, this.LJIIZILJ));
        }
    }

    public C1607120roZ(View view, C1607110roY c1607110roY) {
        super(c1607110roY);
        this.LJIIZILJ = new ALambdaS1017S0100000_32(this, 8);
        this.LJIJ = -1;
        this.LJIJI = view;
        Context context = view.getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "view.context");
        this.LJIILLIIL = context;
    }
}
