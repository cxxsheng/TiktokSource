package X;

import com.bytedance.salamander.anniex.ValidateResultCode;
import com.bytedance.salamander.anniex.ValidationAction;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Hv9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public class C2377361Hv9<VALUE> {
    public final Map<String, C2377381HvB> LIZ;

    public C2377371HvA<VALUE> LIZIZ(VALUE value, C2377381HvB c2377381HvB) {
        throw null;
    }

    public void LIZLLL(Map<String, C2377381HvB> map) {
        throw null;
    }

    public C2377361Hv9() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.LIZ = linkedHashMap;
        LIZLLL(linkedHashMap);
    }

    public final Object LIZJ(Object obj, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return LIZ(obj, key).LIZIZ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final C2377351Hv8 LIZ(Object obj, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (C950360ajH.LIZJ(key, this.LIZ)) {
            C2377381HvB c2377381HvB = (C2377381HvB) ((LinkedHashMap) this.LIZ).get(key);
            Intrinsics.checkNotNull(c2377381HvB);
            C2377371HvA<VALUE> c2377371HvALIZIZ = LIZIZ(obj, c2377381HvB);
            ValidationAction validationAction = c2377381HvB.LIZIZ;
            if (validationAction == null) {
                Intrinsics.throwUninitializedPropertyAccessException("action");
                validationAction = null;
            }
            int i = C2377391HvC.LIZ[validationAction.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            return new C2377351Hv8("validate success with none action", ValidateResultCode.Success, c2377371HvALIZIZ.LIZIZ);
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    int i2 = c2377371HvALIZIZ.LIZ;
                    int i3 = c2377381HvB.LIZ;
                    if (i2 <= i3) {
                        return new C2377351Hv8("validate success", ValidateResultCode.Success, c2377371HvALIZIZ.LIZIZ);
                    }
                    return new C2377351Hv8(true, "validate success and the field is truncated", ValidateResultCode.Invalid_input, i3, c2377371HvALIZIZ.LIZIZ);
                }
                int i4 = c2377371HvALIZIZ.LIZ;
                int i5 = c2377381HvB.LIZ;
                if (i4 <= i5) {
                    return new C2377351Hv8("validate success", ValidateResultCode.Success, c2377371HvALIZIZ.LIZIZ);
                }
                return new C2377351Hv8(ValidateResultCode.Fail, i5);
            }
            int i6 = c2377371HvALIZIZ.LIZ;
            int i7 = c2377381HvB.LIZ;
            if (i6 <= i7) {
                return new C2377351Hv8("validate success", ValidateResultCode.Success, c2377371HvALIZIZ.LIZIZ);
            }
            return new C2377351Hv8(false, "validate failed and throw exception", ValidateResultCode.Invalid_input, i7, c2377371HvALIZIZ.LIZIZ);
        }
        return new C2377351Hv8("don't need to validate", ValidateResultCode.Success, obj);
    }
}
