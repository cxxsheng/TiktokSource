package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.performance.aapleasure.StrategyScene;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0Av2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C282210Av2 {
    public final String LIZ;
    public InterfaceC282200Av1 LIZIZ;
    public int LIZJ;
    public String LIZLLL;
    public final ConcurrentHashMap<String, Object> LJ;

    public C282210Av2(String label) {
        Intrinsics.checkNotNullParameter(label, "label");
        this.LIZ = label;
        this.LIZLLL = "0";
        this.LJ = new ConcurrentHashMap<>();
    }

    public final void LIZ(int i) {
        Object objCreateFailure;
        String string;
        String string2;
        InterfaceC282240Av5 interfaceC282240Av5;
        Object obj;
        String string3;
        InterfaceC282230Av4 interfaceC282230Av4;
        Object obj2;
        String string4;
        Integer intOrNull;
        int iIntValue;
        InterfaceC282240Av5 interfaceC282240Av52;
        Object obj3;
        String string5;
        InterfaceC282230Av4 interfaceC282230Av42;
        this.LJ.isEmpty();
        try {
            Object obj4 = this.LJ.get(Scene.SCENE_SERVICE);
            objCreateFailure = null;
            if (obj4 != null && (obj4 instanceof String) && (string = obj4.toString()) != null) {
                StrategyScene strategySceneValueOf = StrategyScene.valueOf(string);
                Object obj5 = this.LJ.get("type");
                if (obj5 != null && (obj5 instanceof String)) {
                    string2 = obj5.toString();
                } else {
                    string2 = null;
                }
                if (!strategySceneValueOf.checkPermission(this.LIZ, string2)) {
                    if (new SSettingKey<Boolean>() { // from class: X.0Av3
                        {
                            Boolean bool = Boolean.TRUE;
                        }
                    }.getValue().booleanValue() && i == 2) {
                        return;
                    }
                    InterfaceC282200Av1 interfaceC282200Av1 = this.LIZIZ;
                    if ((interfaceC282200Av1 instanceof InterfaceC282230Av4) && (interfaceC282230Av42 = (InterfaceC282230Av4) interfaceC282200Av1) != null) {
                        interfaceC282230Av42.onLevelChange(0);
                        this.LIZJ = 0;
                    }
                    InterfaceC282200Av1 interfaceC282200Av12 = this.LIZIZ;
                    if ((interfaceC282200Av12 instanceof InterfaceC282240Av5) && (interfaceC282240Av52 = (InterfaceC282240Av5) interfaceC282200Av12) != null && (obj3 = this.LJ.get("strategy")) != null && (obj3 instanceof String) && (string5 = obj3.toString()) != null) {
                        interfaceC282240Av52.LIZIZ();
                        this.LIZLLL = string5;
                        objCreateFailure = Unit.INSTANCE;
                    }
                } else {
                    InterfaceC282200Av1 interfaceC282200Av13 = this.LIZIZ;
                    if ((interfaceC282200Av13 instanceof InterfaceC282230Av4) && (interfaceC282230Av4 = (InterfaceC282230Av4) interfaceC282200Av13) != null && (obj2 = this.LJ.get("level")) != null && (obj2 instanceof String) && (string4 = obj2.toString()) != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(string4)) != null && (iIntValue = intOrNull.intValue()) != this.LIZJ) {
                        interfaceC282230Av4.onPropertyChange(this.LJ);
                        interfaceC282230Av4.onLevelChange(iIntValue);
                        this.LIZJ = iIntValue;
                    }
                    InterfaceC282200Av1 interfaceC282200Av14 = this.LIZIZ;
                    if ((interfaceC282200Av14 instanceof InterfaceC282240Av5) && (interfaceC282240Av5 = (InterfaceC282240Av5) interfaceC282200Av14) != null && (obj = this.LJ.get("strategy")) != null && (obj instanceof String) && (string3 = obj.toString()) != null) {
                        if (!Intrinsics.areEqual(string3, this.LIZLLL)) {
                            interfaceC282240Av5.onPropertyChange(this.LJ);
                            Object obj6 = this.LJ.get("value");
                            if (obj6 != null && (obj6 instanceof String)) {
                                obj6.toString();
                            }
                            interfaceC282240Av5.LIZIZ();
                            this.LIZLLL = string3;
                        }
                        objCreateFailure = Unit.INSTANCE;
                    }
                }
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.pe.aapleasure.AtomicAbilityHolder", "refreshAbility", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            ALogger.d("AAPleasureManager", "update error " + thM1869exceptionOrNullimpl.getMessage() + ' ' + this.LIZ);
        }
    }
}
