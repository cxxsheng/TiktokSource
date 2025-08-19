package X;

import android.graphics.Rect;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GTK, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GTK {
    public static final Map<String, Function0<Boolean>> LIZ = new LinkedHashMap();
    public static final Map<String, Function0<Rect>> LIZIZ = new LinkedHashMap();
    public static final Map<String, Function0<Boolean>> LIZJ = new LinkedHashMap();
    public static Function0<Integer> LIZLLL;
    public static Function0<Boolean> LJ;
    public static Function3<? super String, ? super String, ? super String, Unit> LJFF;
    public static final List<Function2<String, String, Unit>> LJI;

    static {
        List<Function2<String, String, Unit>> listSynchronizedList = Collections.synchronizedList(new ArrayList());
        Intrinsics.checkExpressionValueIsNotNull(listSynchronizedList, "Collections.synchronizedList(mutableListOf())");
        LJI = listSynchronizedList;
    }
}
