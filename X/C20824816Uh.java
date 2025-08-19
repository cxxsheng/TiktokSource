package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16Uh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20824816Uh implements InterfaceC20824416Ud {
    public final String LIZ;
    public final InterfaceC20824416Ud LIZIZ;
    public final /* synthetic */ C20825216Ul LIZJ;

    @Override // X.InterfaceC20824416Ud
    public final void LIZ() {
        InterfaceC20824416Ud interfaceC20824416Ud = this.LIZIZ;
        if (interfaceC20824416Ud != null) {
            interfaceC20824416Ud.LIZ();
        }
        final C20825216Ul c20825216Ul = this.LIZJ;
        c20825216Ul.f.post(new Runnable() { // from class: X.16Uj
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                c20825216Ul.LJFF(this.LIZ);
            }
        });
    }

    public C20824816Uh(C20825216Ul c20825216Ul, String uniqueTag, InterfaceC20824416Ud interfaceC20824416Ud) {
        Intrinsics.checkNotNullParameter(uniqueTag, "uniqueTag");
        this.LIZJ = c20825216Ul;
        this.LIZ = uniqueTag;
        this.LIZIZ = interfaceC20824416Ud;
    }
}
