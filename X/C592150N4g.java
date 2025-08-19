package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* renamed from: X.0N4g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C592150N4g extends ECBaseBridgeMethod {
    @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
    public final String getName() {
        return "ec.readPerfSession";
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final void LIZ(ECBaseBridgeMethod.IReturn iReturn, String str) {
        try {
            iReturn.onFailed(0, str);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.hy.bri.ECPerfSessionReadMethod", "ofa", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003a A[Catch: all -> 0x0068, TryCatch #1 {all -> 0x0068, blocks: (B:7:0x002d, B:9:0x0033, B:12:0x0042, B:17:0x0062, B:13:0x0048, B:16:0x0056, B:10:0x003a, B:14:0x004c), top: B:26:0x002d, inners: #0 }] */
    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handle(org.json.JSONObject r7, com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod.IReturn r8) {
        /*
            r6 = this;
            java.lang.String r4 = "1"
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "c.b.a.e.co.hy.bri.ECPerfSessionReadMethod"
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "iReturn"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "session_id"
            java.lang.String r5 = r7.optString(r0)
            java.lang.String r0 = "stage"
            java.lang.String r1 = r7.optString(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            boolean r0 = kotlin.text.StringsKt.isBlank(r5)
            if (r0 == 0) goto L2b
            java.lang.String r0 = "invalid session id"
            r6.LIZ(r8, r0)
            return
        L2b:
            if (r1 == 0) goto L3a
            boolean r0 = kotlin.text.StringsKt.isBlank(r1)     // Catch: java.lang.Throwable -> L68
            if (r0 != 0) goto L3a
            com.bytedance.android.ec.opt.session.ECPerfSessionManager r0 = com.bytedance.android.ec.opt.session.ECPerfSessionManager.LIZ     // Catch: java.lang.Throwable -> L68
            X.0N4c r0 = r0.LIZJ(r5, r1)     // Catch: java.lang.Throwable -> L68
            goto L40
        L3a:
            com.bytedance.android.ec.opt.session.ECPerfSessionManager r0 = com.bytedance.android.ec.opt.session.ECPerfSessionManager.LIZ     // Catch: java.lang.Throwable -> L68
            X.0N4c r0 = r0.LIZIZ(r5)     // Catch: java.lang.Throwable -> L68
        L40:
            if (r0 != 0) goto L48
            java.lang.String r0 = "no session info"
            r6.LIZ(r8, r0)     // Catch: java.lang.Throwable -> L68
            goto L62
        L48:
            org.json.JSONObject r0 = r0.LIZIZ()     // Catch: java.lang.Throwable -> L68
            r8.onRawSuccess(r0)     // Catch: java.lang.Throwable -> L55
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L55
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L55
            goto L62
        L55:
            r1 = move-exception
            java.lang.String r0 = "osu"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r2, r0, r3, r4)     // Catch: java.lang.Throwable -> L68
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r1)     // Catch: java.lang.Throwable -> L68
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L68
        L62:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L68
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L68
            goto L75
        L68:
            r1 = move-exception
            java.lang.String r0 = "h"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r2, r0, r3, r4)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r1)
            kotlin.Result.m1866constructorimpl(r0)
        L75:
            java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r0)
            if (r0 == 0) goto L88
            java.lang.String r1 = "read session fail: "
            java.lang.String r0 = r0.getMessage()
            java.lang.String r0 = O.O.C(r1, r0)
            r6.LIZ(r8, r0)
        L88:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C592150N4g.handle(org.json.JSONObject, com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod$IReturn):void");
    }
}
