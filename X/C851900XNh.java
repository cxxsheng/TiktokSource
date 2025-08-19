package X;

import android.app.Application;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XNh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C851900XNh {
    public final Application LIZ;
    public final Function0<Boolean> LIZIZ;
    public final Function2<? super String, ? super Map<String, String>, Unit> LIZJ;
    public final Function3<? super Integer, ? super String, ? super String, Unit> LIZLLL;
    public final Function0<Boolean> LJ;
    public final C0XNM LJFF;
    public final C851910XNi LJI;
    public final C0XNT LJII;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C851900XNh) {
            return CheckNpe.checkEqual(((C851900XNh) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ReplayConfig:%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C851900XNh(Application application, Function0<Boolean> appIsBackground, Function2<? super String, ? super Map<String, String>, Unit> function2, Function3<? super Integer, ? super String, ? super String, Unit> function3, Function0<Boolean> enableFunction, C0XNM collectorConfig, C851910XNi triggerConfig, C0XNT uploadConfig) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(appIsBackground, "appIsBackground");
        Intrinsics.checkNotNullParameter(enableFunction, "enableFunction");
        Intrinsics.checkNotNullParameter(collectorConfig, "collectorConfig");
        Intrinsics.checkNotNullParameter(triggerConfig, "triggerConfig");
        Intrinsics.checkNotNullParameter(uploadConfig, "uploadConfig");
        this.LIZ = application;
        this.LIZIZ = appIsBackground;
        this.LIZJ = function2;
        this.LIZLLL = function3;
        this.LJ = enableFunction;
        this.LJFF = collectorConfig;
        this.LJI = triggerConfig;
        this.LJII = uploadConfig;
    }
}
