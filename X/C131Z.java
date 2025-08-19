package X;

import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.131Z, reason: invalid class name */
/* loaded from: classes36.dex */
public abstract class C131Z {
    public final String LIZ;

    public C19948512ue LIZ(String method, C19948512ue c19948512ue) {
        Intrinsics.checkNotNullParameter(method, "method");
        return null;
    }

    public boolean LIZIZ() {
        return this instanceof C132Z;
    }

    public boolean LIZJ() {
        return true;
    }

    public abstract boolean LIZLLL();

    public abstract void LJ();

    public void LJI(SmartInputData inputData, SmartService.Callback callback) {
        Intrinsics.checkNotNullParameter(inputData, "inputData");
    }

    public SmartOutputData LJII(SmartInputData inputData) {
        Intrinsics.checkNotNullParameter(inputData, "inputData");
        return null;
    }

    public boolean LJIIIIZZ() {
        return this instanceof C132Z;
    }

    public void LJFF() {
        LJ();
    }

    public C131Z(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = name;
    }
}
