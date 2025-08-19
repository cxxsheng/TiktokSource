package X;

import android.os.Bundle;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.1C9V, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1C9V {
    public final String LIZ;
    public CharSequence LIZLLL;
    public CharSequence[] LJ;
    public final Set<String> LIZIZ = new HashSet();
    public final Bundle LIZJ = new Bundle();
    public boolean LJFF = true;
    public int LJI = 0;

    public C1C9V(String str) {
        if (str != null) {
            this.LIZ = str;
            return;
        }
        throw new IllegalArgumentException("Result key can't be null");
    }
}
