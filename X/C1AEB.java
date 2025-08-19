package X;

import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.1AEB, reason: invalid class name */
/* loaded from: classes42.dex */
public abstract class C1AEB<Item> {
    public Function1<? super Item, Boolean> LIZ;
    public C18EO<Item> LIZIZ;
    public Function1<? super List<? extends Item>, C01FC> LIZJ;
    public int LIZLLL = 1;

    public final void LIZ(int i) {
        if (i >= 1) {
            this.LIZLLL = i;
            return;
        }
        throw new IllegalArgumentException("distance should not be less than 1");
    }
}
