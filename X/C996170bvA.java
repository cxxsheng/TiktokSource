package X;

import com.bytedance.locallife.aweme.groupon.guesslike.event.ActionModel;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bvA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C996170bvA {
    public final ActionModel LIZ;
    public final String LIZIZ;
    public final Map<String, Object> LIZJ;
    public final Function1<C409310FuY<Object>, Unit> LIZLLL;
    public final Map<String, Object> LJ;

    public C996170bvA(ActionModel actionModel, String str, Map extMap, Function1 function1) {
        Intrinsics.checkNotNullParameter(actionModel, "actionModel");
        Intrinsics.checkNotNullParameter(extMap, "extMap");
        this.LIZ = actionModel;
        this.LIZIZ = str;
        this.LIZJ = extMap;
        this.LIZLLL = function1;
        actionModel.getType();
        this.LJ = actionModel.getParams();
    }
}
