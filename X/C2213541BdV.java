package X;

import com.bytedance.android.livesdk.dynamicstrategy.impl.express.parse.ExpressNodeType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BdV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2213541BdV {
    public final ExpressNodeType LIZ;
    public final Object LIZIZ;
    public C2213541BdV LIZJ;
    public C2213541BdV LIZLLL;

    public final boolean LIZ() {
        if (LIZIZ()) {
            if (this.LIZJ != null && this.LIZLLL != null) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final boolean LIZIZ() {
        ExpressNodeType expressNodeType = this.LIZ;
        if (expressNodeType != ExpressNodeType.OPERATOR_COMPARE && expressNodeType != ExpressNodeType.OPERATOR_AND && expressNodeType != ExpressNodeType.OPERATOR_OR) {
            return false;
        }
        return true;
    }

    public final boolean LIZJ() {
        ExpressNodeType expressNodeType = this.LIZ;
        if (expressNodeType != ExpressNodeType.PARAM && expressNodeType != ExpressNodeType.CONST_LONG && expressNodeType != ExpressNodeType.CONST_DOUBLE && expressNodeType != ExpressNodeType.CONST_FLOAT && expressNodeType != ExpressNodeType.CONST_INT && expressNodeType != ExpressNodeType.CONST_BOOLEAN) {
            return false;
        }
        return true;
    }

    public C2213541BdV(ExpressNodeType type, Object value) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZ = type;
        this.LIZIZ = value;
        this.LIZJ = null;
        this.LIZLLL = null;
    }
}
