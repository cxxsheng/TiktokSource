package X;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.bytedance.android.livesdk.ktvimpl.mv.KtvMvPlayer;
import com.bytedance.android.livesdk.ktvimpl.mv.opus.MVPreViewDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PfC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C654590PfC implements C0PWN {
    public View LIZ;
    public AbstractC658040Pkl<?> LIZIZ;
    public C654640PfH LIZJ;
    public Function1<? super TextView, Unit> LIZLLL;
    public Function1<? super Boolean, Unit> LJ;

    @Override // X.InterfaceC656590PiQ
    public final C654590PfC LIZ(C654640PfH i) {
        Intrinsics.checkNotNullParameter(i, "i");
        this.LIZJ = i;
        return this;
    }

    @Override // X.InterfaceC656590PiQ
    public final void LIZIZ(Function1<? super Boolean, Unit> l) {
        Intrinsics.checkNotNullParameter(l, "l");
        this.LJ = l;
    }

    @Override // X.InterfaceC656590PiQ
    public final C654590PfC LIZJ(Function1 t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
        this.LIZLLL = t2;
        return this;
    }

    @Override // X.InterfaceC656590PiQ
    public final C654590PfC LIZLLL(AbstractC658040Pkl playerClient) {
        Intrinsics.checkNotNullParameter(playerClient, "playerClient");
        this.LIZIZ = playerClient;
        return this;
    }

    @Override // X.InterfaceC656590PiQ
    public final C654590PfC LJFF(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        this.LIZ = v;
        return this;
    }

    @Override // X.InterfaceC656590PiQ
    public final MVPreViewDialog LJ(Context context, Function0 selectedListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(selectedListener, "selectedListener");
        C654640PfH c654640PfH = this.LIZJ;
        if (c654640PfH == null) {
            Intrinsics.throwUninitializedPropertyAccessException("info");
            c654640PfH = null;
        }
        String str = c654640PfH.LIZ;
        C654640PfH c654640PfH2 = this.LIZJ;
        if (c654640PfH2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("info");
            c654640PfH2 = null;
        }
        String str2 = c654640PfH2.LIZIZ;
        View view = this.LIZ;
        AbstractC658040Pkl<?> abstractC658040Pkl = this.LIZIZ;
        AbstractC658040Pkl<?> abstractC658040Pkl2 = abstractC658040Pkl;
        if (abstractC658040Pkl == null) {
            KtvMvPlayer ktvMvPlayer = new KtvMvPlayer(context, null);
            ktvMvPlayer.LJIILLIIL().setIsMute(true);
            abstractC658040Pkl2 = ktvMvPlayer;
        }
        MVPreViewDialog mVPreViewDialog = new MVPreViewDialog(str, str2, view, abstractC658040Pkl2, selectedListener);
        mVPreViewDialog.setPlayClickListener(this.LJ);
        mVPreViewDialog.setBottomBtnInitConfig(this.LIZLLL);
        return mVPreViewDialog;
    }
}
