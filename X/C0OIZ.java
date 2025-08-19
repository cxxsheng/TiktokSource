package X;

import com.bytedance.android.ec.common.api.jump.model.BaseParams;
import com.bytedance.android.livesdk.livecommerce.utils.EnumEntranceInfoScene;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0OIZ, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OIZ implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ EnumEntranceInfoScene a;
    public final /* synthetic */ Function0<String> b;
    public final /* synthetic */ String c;

    public C0OIZ(EnumEntranceInfoScene enumEntranceInfoScene, String str, Function0 function0) {
        this.a = enumEntranceInfoScene;
        this.b = function0;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object objCreateFailure;
        C622230OLy c622230OLy = new C622230OLy("schema_report", BaseParams.INSTANCE);
        c622230OLy.LIZJ("location", "ecomLive");
        c622230OLy.LIZJ("business", this.a.getValue());
        try {
            objCreateFailure = this.b.invoke();
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.liv.ut.ECLiveEntranceInfoHelperKt$reportEntranceInfoDiff$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        c622230OLy.LIZJ("in_schema", (String) objCreateFailure);
        c622230OLy.LIZJ("out_schema", this.c);
        c622230OLy.LJII(null);
    }
}
