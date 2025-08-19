package X;

import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0NkA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C606710NkA extends C0NPE {
    public static final /* synthetic */ int k = 0;
    public final List<C606780NkH> j;

    public C606710NkA() {
        super(2509);
        this.j = new ArrayList();
    }

    public final void LIZLLL(long j, Boolean bool) {
        boolean z;
        for (C606780NkH c606780NkH : this.j) {
            long j2 = c606780NkH.LIZ;
            if (j == j2) {
                z = true;
            } else {
                z = false;
            }
            c606780NkH.LJ = z;
            if (j == j2 && bool != null) {
                c606780NkH.LIZLLL = bool.booleanValue();
            }
        }
    }
}
