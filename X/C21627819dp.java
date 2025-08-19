package X;

import com.ss.android.ugc.aweme.c2recommend.helper.StringIntMap;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.19dp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21627819dp {
    public static final C21627819dp LIZ;
    public static final /* synthetic */ KProperty<Object>[] LIZIZ;
    public static final C704302iE LIZJ;
    public static final StringIntMap LIZLLL;
    public static final StringIntMap LJ;
    public static final HashMap<String, Integer> LJFF;

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(C21627819dp.class, "c2RealShowTimes", "getC2RealShowTimes()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        KProperty[] kPropertyArr = {mutablePropertyReference1Impl};
        LIZIZ = kPropertyArr;
        LIZ = new C21627819dp();
        C704302iE c704302iE = new C704302iE("double_column_repo", "show_times", String.class, 1, 16);
        LIZJ = c704302iE;
        LIZLLL = new StringIntMap((String) c704302iE.LIZ(kPropertyArr[0]));
        LJ = new StringIntMap((String) c704302iE.LIZ(kPropertyArr[0]));
        LJFF = new HashMap<>();
    }

    public static boolean LIZ(String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        if (LJ.LIZ(eventType) < 1) {
            return true;
        }
        return false;
    }
}
