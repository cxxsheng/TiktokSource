package X;

import bolts.Continuation;
import bolts.Task;
import com.ss.android.ugc.aweme.services.external.ability.IAVEffectService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Map;

/* renamed from: X.0kxL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1343480kxL implements Continuation<C0GU1, Void> {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ IAVEffectService b;
    public final /* synthetic */ InterfaceC1343580kxV c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ C1343360kx9 e;

    @Override // bolts.Continuation
    public final Void then(Task<C0GU1> task) {
        final Map<String, String> mapLJJIIZI = this.e.LJJIIZI();
        this.e.LJJIIZ(new Runnable() { // from class: X.0kxI
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String str;
                InterfaceC1343690kxg interfaceC1343690kxg;
                C1343480kxL c1343480kxL = this.b;
                if (c1343480kxL.a) {
                    IAVEffectService iAVEffectService = c1343480kxL.b;
                    C1343360kx9 c1343360kx9 = c1343480kxL.e;
                    iAVEffectService.fetchEffectListResource(c1343360kx9.LIZJ, mapLJJIIZI, false, c1343360kx9.LIZ, c1343360kx9.LJJLIIIIJ);
                    return;
                }
                ArrayList<String> arrayList = c1343480kxL.e.LIZJ;
                if (arrayList != null) {
                    str = arrayList.get(0);
                } else {
                    str = null;
                }
                C1343480kxL c1343480kxL2 = this.b;
                C1343360kx9 c1343360kx92 = c1343480kxL2.e;
                c1343360kx92.LJIJJLI = c1343480kxL2.c;
                InterfaceC1343540kxR interfaceC1343540kxRLJJIJIIJIL = c1343360kx92.LJJIJIIJIL();
                Map<String, String> map = mapLJJIIZI;
                C1343480kxL c1343480kxL3 = this.b;
                if (c1343480kxL3.d) {
                    interfaceC1343690kxg = c1343480kxL3.e.LJJLIIIJILLIZJL;
                } else {
                    interfaceC1343690kxg = c1343480kxL3.e.LJJLIIIJ;
                }
                interfaceC1343540kxRLJJIJIIJIL.LIZ(map, interfaceC1343690kxg, c1343480kxL3.e.LJJJIL, str);
            }
        });
        return null;
    }

    public C1343480kxL(C1343360kx9 c1343360kx9, boolean z, IAVEffectService iAVEffectService, InterfaceC1343580kxV interfaceC1343580kxV, boolean z2) {
        this.e = c1343360kx9;
        this.a = z;
        this.b = iAVEffectService;
        this.c = interfaceC1343580kxV;
        this.d = z2;
    }
}
