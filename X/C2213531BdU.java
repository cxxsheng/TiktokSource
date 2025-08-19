package X;

import com.bytedance.android.livesdk.dynamicstrategy.impl.express.parse.ExpressNodeType;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.1BdU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2213531BdU {
    public static final Map<String, ExpressNodeType> LIZ;

    static {
        ExpressNodeType expressNodeType = ExpressNodeType.OPERATOR_COMPARE;
        LIZ = MapsKt__MapsKt.mapOf(TuplesKt.to("(", ExpressNodeType.LEFT_BRACKET), TuplesKt.to(")", ExpressNodeType.RIGHT_BRACKET), TuplesKt.to("&&", ExpressNodeType.OPERATOR_AND), TuplesKt.to("||", ExpressNodeType.OPERATOR_OR), TuplesKt.to("==", expressNodeType), TuplesKt.to("!=", expressNodeType), TuplesKt.to(">=", expressNodeType), TuplesKt.to(">", expressNodeType), TuplesKt.to("<=", expressNodeType), TuplesKt.to("<", expressNodeType));
    }
}
