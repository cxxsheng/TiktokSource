package X;

import android.content.Context;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hDf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1199840hDf implements InterfaceC1199880hDj {
    public static final C1199840hDf LIZ = new C1199840hDf();
    public static final List<C0YN5> LIZIZ = new ArrayList();

    @Override // X.InterfaceC1199880hDj
    public final void reset() {
        ((ArrayList) LIZIZ).clear();
    }

    @Override // X.InterfaceC1199880hDj
    public final C0YN5 LIZIZ() {
        List<C0YN5> list = LIZIZ;
        if (list != null && ((ArrayList) list).size() != 0) {
            return (C0YN5) ((ArrayList) list).remove(0);
        }
        return null;
    }

    public static void LIZLLL(final C0QLV inflaterOwner) {
        Intrinsics.checkNotNullParameter(inflaterOwner, "inflaterOwner");
        C1179530ggu.LIZ.post(new Runnable() { // from class: X.0hDh
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC1017790cU2 inflater = inflaterOwner.getInflater();
                if (inflater instanceof AbstractC673860QOn) {
                    C673850QOm c673850QOmLJ = ((AbstractC673860QOn) inflater).LJ();
                    C1199840hDf.LIZ.getClass();
                    c673850QOmLJ.LIZ(R.layout.__res_0x7f0d2fe1, 15);
                    c673850QOmLJ.LIZ(R.layout.__res_0x7f0d2fe3, 1);
                    c673850QOmLJ.LIZIZ.LIZLLL(c673850QOmLJ, 0L);
                }
            }
        });
    }

    @Override // X.InterfaceC1199880hDj
    public final void LIZ(Context context) {
        if (context != null) {
            int i = 0;
            do {
                ((ArrayList) LIZIZ).add(new C0YN5(context));
                i++;
            } while (i < 16);
        }
    }

    @Override // X.InterfaceC1199880hDj
    public final void LIZJ(final C0QLV inflaterOwner, boolean z) {
        Intrinsics.checkNotNullParameter(inflaterOwner, "inflaterOwner");
        C1179530ggu.LIZ.post(new Runnable() { // from class: X.0hDg
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC1017790cU2 inflater = inflaterOwner.getInflater();
                if (inflater instanceof AbstractC673860QOn) {
                    C673850QOm c673850QOmLJ = ((AbstractC673860QOn) inflater).LJ();
                    C1199840hDf.LIZ.getClass();
                    c673850QOmLJ.LIZ(R.layout.__res_0x7f0d2fda, 1);
                    c673850QOmLJ.LIZ(R.layout.__res_0x7f0d2fe1, 12);
                    c673850QOmLJ.LIZ(R.layout.__res_0x7f0d2f4b, 6);
                    c673850QOmLJ.LIZ(R.layout.__res_0x7f0d2f50, 6);
                    c673850QOmLJ.LIZ(R.layout.__res_0x7f0d2f5d, 6);
                    c673850QOmLJ.LIZ(R.layout.__res_0x7f0d2f6c, 6);
                    c673850QOmLJ.LIZIZ.LIZLLL(c673850QOmLJ, 0L);
                }
            }
        });
    }
}
