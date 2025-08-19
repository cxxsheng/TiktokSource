package X;

import com.bytedance.ilasdk.jni.ValudeWrapperVector;
import com.bytedance.ilasdk.jni.ValueType;
import com.bytedance.ilasdk.jni.ValueWrapper;
import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0wCu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1775970wCu {
    public static final int LIZ(Integer num) {
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public static final JSONObject LIZIZ(ValudeWrapperVector valudeWrapperVector) throws JSONException {
        Object objValueOf;
        if (valudeWrapperVector == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        Iterator<ValueWrapper> it = valudeWrapperVector.iterator();
        while (it.hasNext()) {
            ValueWrapper next = it.next();
            String key_name_ = next.getKey_name_();
            ValueType type_ = next.getType_();
            Intrinsics.checkNotNull(type_);
            int i = C1756680vhn.LIZ[type_.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        objValueOf = next.getStr_value_();
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    objValueOf = Float.valueOf(next.getFloat_value_());
                }
            } else {
                objValueOf = Integer.valueOf(next.getInt_value_());
            }
            Intrinsics.checkNotNullExpressionValue(objValueOf, "when (type_!!) {\n       …tring -> str_value_\n    }");
            jSONObject.put(key_name_, objValueOf);
        }
        return jSONObject;
    }
}
