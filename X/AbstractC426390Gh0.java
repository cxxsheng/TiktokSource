package X;

import O.O;
import X.InterfaceC426410Gh2;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Gh0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC426390Gh0<E extends InterfaceC426410Gh2<Object>> {
    public final Map<String, Object> LIZ = new LinkedHashMap();
    public final LinkedHashMap<String, E> LIZIZ = new LinkedHashMap<>();

    public abstract String LIZIZ();

    public final Object LIZJ() {
        try {
            new StringBuilder();
            C426430Gh4.LIZ(O.C(LIZIZ(), ": Process Start"));
            for (Map.Entry<String, E> entry : this.LIZIZ.entrySet()) {
                E value = entry.getValue();
                if (!(value instanceof InterfaceC426410Gh2)) {
                    value = null;
                }
                if (value != null) {
                    new StringBuilder();
                    C426430Gh4.LIZ(O.C(LIZIZ(), ": Process ", entry.getKey(), " Start"));
                    value.LIZ(this);
                    new StringBuilder();
                    C426430Gh4.LIZ(O.C(LIZIZ(), ": Process ", entry.getKey(), " End"));
                }
            }
            new StringBuilder();
            C426430Gh4.LIZ(O.C(LIZIZ(), ": Process End"));
            Unit unit = Unit.INSTANCE;
            Result.m1866constructorimpl(unit);
            return unit;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.dr.ser16.wor13.bas200", "pro46j4", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            return objCreateFailure;
        }
    }

    public final void LIZ(Object value, String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZ.put(name, value);
    }

    public final void LIZLLL(String desc, Function0<? extends E> step) {
        Intrinsics.checkNotNullParameter(desc, "desc");
        Intrinsics.checkNotNullParameter(step, "step");
        if (!this.LIZIZ.containsKey(desc)) {
            this.LIZIZ.put(desc, step.invoke());
            return;
        }
        throw new IllegalStateException("duplicated step description");
    }
}
