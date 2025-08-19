package X;

import Y.AObjectS204S0200000_43;
import Y.AObjectS332S0100000_43;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16su, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20956916su {
    public final ArrayList<String> LIZ;
    public final C909840Zfv<AbstractC20956016sl, AbstractC20957116sw, AbstractC20957716t2> LIZIZ;

    public C20956916su(AObjectS332S0100000_43 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ = new ArrayList<>();
        this.LIZIZ = C909880Zfz.LIZ(new AObjectS204S0200000_43(listener, this, 6));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final AbstractC20957716t2 LIZ(AbstractC20957116sw event) {
        C909820Zft c909820Zft;
        Intrinsics.checkNotNullParameter(event, "event");
        AbstractC909830Zfu abstractC909830ZfuLIZJ = C909840Zfv.LIZJ(this.LIZIZ, event);
        if (!(abstractC909830ZfuLIZJ instanceof C909820Zft) || (c909820Zft = (C909820Zft) abstractC909830ZfuLIZJ) == null) {
            return null;
        }
        return (AbstractC20957716t2) c909820Zft.LIZLLL;
    }
}
