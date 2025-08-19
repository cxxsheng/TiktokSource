package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16Ui, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20824916Ui implements InterfaceC20824516Ue {
    public final String LIZ;
    public final InterfaceC20824516Ue LIZIZ;
    public final /* synthetic */ C20825316Um LIZJ;

    @Override // X.InterfaceC20824516Ue
    public final void LIZ() {
        InterfaceC20824516Ue interfaceC20824516Ue = this.LIZIZ;
        if (interfaceC20824516Ue != null) {
            interfaceC20824516Ue.LIZ();
        }
        final C20825316Um c20825316Um = this.LIZJ;
        c20825316Um.f.post(new Runnable() { // from class: X.16Uk
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                c20825316Um.LJ(this.LIZ);
            }
        });
    }

    public C20824916Ui(C20825316Um c20825316Um, String uniqueTag, InterfaceC20824516Ue interfaceC20824516Ue) {
        Intrinsics.checkNotNullParameter(uniqueTag, "uniqueTag");
        this.LIZJ = c20825316Um;
        this.LIZ = uniqueTag;
        this.LIZIZ = interfaceC20824516Ue;
    }
}
