package X;

import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13g2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20112713g2 {
    public boolean LIZLLL;
    public String LJ;
    public long LJFF;
    public long LIZ = -1;
    public int LIZIZ = -1;
    public int LIZJ = -1;
    public final HashMap<String, Object> LJI = new HashMap<>();

    public final void LIZ(Object obj, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (obj != null) {
            this.LJI.put(key, obj);
        }
    }
}
