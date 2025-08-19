package X;

import android.content.Intent;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0L0t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C540280L0t {
    public boolean LIZ = true;
    public final ConcurrentHashMap<Integer, Pair<Integer, Intent>> LIZIZ = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, Function2<Integer, Intent, Unit>> LIZJ = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, Integer> LIZLLL = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<Integer, String> LJ = new ConcurrentHashMap<>();

    public final void LIZ(String str) {
        Integer num = this.LIZLLL.get(str);
        this.LIZJ.remove(str);
        this.LIZLLL.remove(str);
        if (num != null) {
            int iIntValue = num.intValue();
            this.LIZIZ.remove(Integer.valueOf(iIntValue));
            this.LJ.remove(Integer.valueOf(iIntValue));
        }
    }
}
