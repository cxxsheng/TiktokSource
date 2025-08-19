package X;

import android.view.MotionEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.argus.api.params.BaseAspectParams;
import com.bytedance.ies.argus.bean.ArgusVerifyAction;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0pdP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1523320pdP extends BaseAspectParams<C1523300pdN> {
    public final MotionEvent LIZIZ;
    public InterfaceC1523310pdO LIZJ;
    public String LIZLLL;
    public final Integer LJ;
    public final String LJFF;
    public final String LJI;
    public final Lazy LJII;

    @Override // com.bytedance.ies.argus.api.params.BaseAspectParams
    public final AbstractC1523690pe0 LJI() {
        return new C1523300pdN(0);
    }

    public final String LJII() {
        Object objCreateFailure;
        String str;
        try {
            int action = this.LIZIZ.getAction();
            if (action != 0) {
                if (action != 1) {
                    if (action != 2) {
                        if (action != 3) {
                            str = "UNKNOWN_ACTION";
                        } else {
                            str = "ACTION_CANCEL";
                        }
                    } else {
                        str = "ACTION_MOVE";
                    }
                } else {
                    str = "ACTION_UP";
                }
            } else {
                str = "ACTION_DOWN";
            }
            objCreateFailure = MapsKt__MapsKt.mapOf(TuplesKt.to("action", str), TuplesKt.to("x", Float.valueOf(this.LIZIZ.getX())), TuplesKt.to("y", Float.valueOf(this.LIZIZ.getY()))).toString();
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.ar.api.par2.ArgusMotionEventParams", "initMotionEventDesc", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (String) objCreateFailure;
    }

    @Override // X.AbstractC1524090pee
    public final JSONObject LIZJ(ArgusVerifyAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        return (JSONObject) this.LJII.getValue();
    }

    @Override // X.AbstractC1524090pee
    public final JSONObject LIZLLL(ArgusVerifyAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        JSONObject jSONObject = (JSONObject) this.LJII.getValue();
        C03BY.LIZIZ("event", this.LJI, jSONObject);
        return jSONObject;
    }

    public C1523320pdP(MotionEvent event, String str, int i) {
        String str2 = null;
        str = (i & 4) != 0 ? null : str;
        Intrinsics.checkNotNullParameter(event, "event");
        this.LIZIZ = event;
        this.LIZJ = null;
        this.LIZLLL = str;
        try {
            this.LJ = Integer.valueOf(event.getDeviceId());
            Integer numValueOf = Integer.valueOf(event.getPointerCount());
            if (numValueOf.intValue() >= 1) {
                numValueOf.intValue();
                int toolType = event.getToolType(0);
                if (toolType != 0) {
                    if (toolType != 1) {
                        if (toolType != 3) {
                            if (toolType == 4) {
                                str2 = "TOOL_TYPE_ERASER";
                            }
                        } else {
                            str2 = "TOOL_TYPE_MOUSE";
                        }
                    } else {
                        str2 = "TOOL_TYPE_FINGER";
                    }
                } else {
                    str2 = "TOOL_TYPE_UNKNOWN";
                }
                this.LJFF = str2;
            }
            this.LJI = LJII();
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.ar.api.par2.ArgusMotionEventParams", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 154));
    }
}
