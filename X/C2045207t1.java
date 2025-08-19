package X;

import androidx.lifecycle.MutableLiveData;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;

/* renamed from: X.07t1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2045207t1 {
    public static Map<String, String> LIZ = new LinkedHashMap();
    public static boolean LIZIZ;
    public static final MutableLiveData<Pair<Boolean, Boolean>> LIZJ;
    public static final MutableLiveData<Pair<Boolean, Boolean>> LIZLLL;

    static {
        Boolean bool = Boolean.FALSE;
        Boolean bool2 = Boolean.TRUE;
        LIZJ = new MutableLiveData<>(TuplesKt.to(bool, bool2));
        LIZLLL = new MutableLiveData<>(TuplesKt.to(bool, bool2));
    }
}
