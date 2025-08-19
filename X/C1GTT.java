package X;

import android.graphics.Rect;
import com.bytedance.qss.common.blackinfodata.BlackInfoData;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GTT, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GTT {
    public static Rect LIZ = new Rect(0, 0, 0, 0);
    public static Function0<BlackInfoData> LIZIZ;
    public static Function0<BlackInfoData> LIZJ;
    public static Function4<? super String, ? super String, ? super String, ? super String, Unit> LIZLLL;
    public static final List<Function2<String, String, Unit>> LJ;

    static {
        List<Function2<String, String, Unit>> listSynchronizedList = Collections.synchronizedList(new ArrayList());
        Intrinsics.checkExpressionValueIsNotNull(listSynchronizedList, "Collections.synchronizedList(mutableListOf())");
        LJ = listSynchronizedList;
    }
}
