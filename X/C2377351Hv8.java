package X;

import com.bytedance.salamander.anniex.ValidateResultCode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Hv8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2377351Hv8<VALUE> {
    public final boolean LIZ;
    public final ValidateResultCode LIZIZ;
    public final int LIZJ;
    public final VALUE LIZLLL;

    public final long LIZ() {
        return this.LIZIZ.getValue();
    }

    public final VALUE LIZIZ() {
        if (this.LIZ) {
            return this.LIZLLL;
        }
        return null;
    }

    public final boolean LIZJ() {
        if (this.LIZIZ.getValue() == ValidateResultCode.Invalid_input.getValue()) {
            return true;
        }
        return false;
    }

    public C2377351Hv8(ValidateResultCode code, int i) {
        Intrinsics.checkNotNullParameter(code, "code");
        this.LIZIZ = ValidateResultCode.Fail;
        this.LIZ = false;
        this.LIZIZ = code;
        this.LIZJ = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2377351Hv8(String reason, ValidateResultCode code, Object obj) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(code, "code");
        this.LIZIZ = ValidateResultCode.Fail;
        this.LIZ = true;
        this.LIZIZ = code;
        this.LIZLLL = obj;
    }

    public C2377351Hv8(boolean z, String reason, ValidateResultCode code, int i, VALUE value) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(code, "code");
        this.LIZIZ = ValidateResultCode.Fail;
        this.LIZ = z;
        this.LIZIZ = code;
        this.LIZJ = i;
        this.LIZLLL = value;
    }
}
