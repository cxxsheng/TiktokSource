package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.bytedance.ies.android.loki_api.event.ILokiBus;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qp9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public class C1569040qp9 implements InterfaceC1520900pZV {
    public Context LIZ;
    public ILokiBus LIZIZ;
    public Aweme LIZJ;
    public Fragment LIZLLL;
    public InterfaceC21510018zv LJ;

    public Aweme LIZIZ() {
        return this.LIZJ;
    }

    public Context LIZJ() {
        return this.LIZ;
    }

    public Fragment LIZLLL() {
        return this.LIZLLL;
    }

    public InterfaceC21510018zv LJ() {
        return this.LJ;
    }

    public ILokiBus LJFF() {
        return this.LIZIZ;
    }

    public void LJI(Aweme aweme) {
        this.LIZJ = aweme;
    }

    public void LJII(Context context) {
        this.LIZ = context;
    }

    public void LJIIIIZZ(InterfaceC21510018zv interfaceC21510018zv) {
        this.LJ = interfaceC21510018zv;
    }

    public void LJIIIZ(ILokiBus iLokiBus) {
        this.LIZIZ = iLokiBus;
    }

    @Override // X.InterfaceC1520900pZV
    public final void LIZ(InterfaceC21510018zv iLokiComponent) {
        Intrinsics.checkNotNullParameter(iLokiComponent, "iLokiComponent");
        LJIIIIZZ(iLokiComponent);
    }
}
