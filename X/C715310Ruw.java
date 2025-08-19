package X;

import android.text.TextUtils;
import dmt.av.video.editorfactory.NLECreativeExperiment;
import dmt.av.video.editorfactory.VEVideoEditor;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS542S0200000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ruw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C715310Ruw {
    public static final void LJI(Function0 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        LIZ("VEVideoPublishEditActivity#NLEDebugCautionLight", new ALambdaS848S0100000_17(block, (Function0<Unit>) 1409));
    }

    public static final void LJ(String methodName, Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(block, "block");
        LIZ(methodName, new ALambdaS848S0100000_17(block, (Function0<Unit>) 1407));
    }

    public static final void LIZ(String methodName, Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(block, "block");
        long jCurrentTimeMillis = System.currentTimeMillis();
        block.invoke();
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        NLECreativeExperiment.LIZ.getClass();
        if (!TextUtils.isEmpty(methodName) && jCurrentTimeMillis2 > 2) {
            ConcurrentHashMap<String, List<Long>> concurrentHashMap = NLECreativeExperiment.LJI;
            if (concurrentHashMap.get(methodName) == null) {
                concurrentHashMap.put(methodName, new ArrayList());
            }
            List<Long> list = concurrentHashMap.get(methodName);
            Intrinsics.checkNotNull(list);
            list.add(Long.valueOf(jCurrentTimeMillis2));
        }
    }

    public static final void LIZJ(VEVideoEditor vEVideoEditor, String methodName, Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(vEVideoEditor, "<this>");
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(block, "block");
        LIZ(methodName, new ALambdaS848S0100000_17(block, (Function0<Unit>) 1408));
    }

    public static final void LIZLLL(String methodName, C0S1H veEditor, Function1<? super C712410RqG, Unit> block) {
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(veEditor, "veEditor");
        Intrinsics.checkNotNullParameter(block, "block");
        LIZ(methodName, new ALambdaS542S0200000_17(veEditor, (C0S1H) block, (Function1<? super C712410RqG, Unit>) 138));
    }

    public static final void LIZIZ(VEVideoEditor vEVideoEditor, String methodName, C0S1H veEditor, Function1<? super C712410RqG, Unit> block) {
        Intrinsics.checkNotNullParameter(vEVideoEditor, "<this>");
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(veEditor, "veEditor");
        Intrinsics.checkNotNullParameter(block, "block");
        LIZ(methodName, new ALambdaS542S0200000_17(veEditor, (C0S1H) block, (Function1<? super C712410RqG, Unit>) 139));
    }
}
