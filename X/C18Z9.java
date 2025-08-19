package X;

import android.content.Context;

/* renamed from: X.18Z9, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18Z9 implements InterfaceC496340JRt {
    public static final /* synthetic */ int LIZJ = 0;
    public final Context LIZ;
    public InterfaceC1095160eUp LIZIZ;

    /* JADX WARN: Type inference failed for: r0v0, types: [X.18Z8] */
    @Override // X.InterfaceC496340JRt
    public final C18Z1 LIZ() {
        return new C18Z1(this.LIZ, new C18Z5() { // from class: X.18Z8
            @Override // X.C18Z5
            public final InterfaceC1095160eUp LIZ() {
                return this.LIZ.LIZIZ;
            }
        });
    }

    public C18Z9(Context context) {
        this.LIZ = context;
    }
}
