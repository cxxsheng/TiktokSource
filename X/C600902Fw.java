package X;

import com.bytedance.ies.xbridge.model.idl.IDLXDynamic;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.02Fw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C600902Fw {
    public static final Object LIZ(IDLXDynamic iDLXDynamic) {
        Intrinsics.checkNotNullParameter(iDLXDynamic, "<this>");
        switch (C2369871Hj4.LIZ[iDLXDynamic.getType().ordinal()]) {
            case 1:
                return iDLXDynamic.asString();
            case 2:
                return Double.valueOf(iDLXDynamic.asDouble());
            case 3:
                return Boolean.valueOf(iDLXDynamic.asBoolean());
            case 4:
                return Long.valueOf(iDLXDynamic.asLong());
            case 5:
                return Integer.valueOf(iDLXDynamic.asInt());
            case 6:
                return iDLXDynamic.asMap();
            case 7:
                return iDLXDynamic.asArray();
            case 8:
                return iDLXDynamic.asByteArray();
            case 9:
                return null;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static final Object LIZIZ(IDLXDynamic iDLXDynamic) {
        Intrinsics.checkNotNullParameter(iDLXDynamic, "<this>");
        switch (C2369871Hj4.LIZ[iDLXDynamic.getType().ordinal()]) {
            case 1:
                return iDLXDynamic.asString();
            case 2:
                return Double.valueOf(iDLXDynamic.asDouble());
            case 3:
                return Boolean.valueOf(iDLXDynamic.asBoolean());
            case 4:
                return Long.valueOf(iDLXDynamic.asLong());
            case 5:
                return Integer.valueOf(iDLXDynamic.asInt());
            case 6:
                return C600702Fu.LIZIZ(iDLXDynamic.asMap());
            case 7:
                return C600702Fu.LIZ(iDLXDynamic.asArray());
            case 8:
                return iDLXDynamic.asByteArray();
            case 9:
                return JSONObject.NULL;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
