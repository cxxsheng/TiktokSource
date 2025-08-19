package X;

import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS421S0000000_8;

/* renamed from: X.0F6t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C388960F6t {
    public final C0F71 LIZ;
    public final AbstractC389020F6z LIZIZ;
    public final ParcelableSnapshotMutableFloatState LIZJ;
    public final C0F7E LIZLLL;

    public C388960F6t(C0F7O c0f7o, C0F7P c0f7p) {
        final AFLambdaS421S0000000_8 aFLambdaS421S0000000_8 = AFLambdaS421S0000000_8.get$arr$(0);
        final boolean z = true;
        C0F7E c0f7e = new C0F7E(aFLambdaS421S0000000_8, z) { // from class: X.0F6x
            public final boolean LIZ;
            public final Function2<C0F47, C0F47, InterfaceC386160EyJ<C0F47>> LIZIZ;

            @Override // X.C0F7E
            public final boolean LIZIZ() {
                return this.LIZ;
            }

            {
                this.LIZ = z;
                this.LIZIZ = aFLambdaS421S0000000_8;
            }

            @Override // X.C0F7E
            public final InterfaceC386160EyJ<C0F47> LIZJ(long j, long j2) {
                return this.LIZIZ.invoke(new C0F47(j), new C0F47(j2));
            }
        };
        this.LIZ = c0f7o;
        this.LIZIZ = c0f7p;
        this.LIZJ = C386670Ez8.LIZ(0.0f);
        this.LIZLLL = c0f7e;
    }
}
