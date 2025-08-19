package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* renamed from: X.0ppr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1531040ppr extends AbstractC1531060ppt {
    public Call<?> LIZLLL;

    @Override // X.AbstractC1531060ppt
    public final void LIZ() {
        Unit unit;
        try {
            Call<?> call = this.LIZLLL;
            if (call != null) {
                call.cancel();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.for2.pollyfill.DefaultForestNetAPI$DefaultRequest", "can1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public C1531040ppr(String str, Map map) {
        super(str, map);
    }

    public C1531040ppr(String str, Map map, int i) {
        super(str, map);
    }
}
