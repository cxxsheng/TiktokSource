package X;

import android.app.Application;
import android.content.Context;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.AttachUserData;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.Npth;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxEnv;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ofl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1486340ofl {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Type inference failed for: r0v10, types: [T, kotlin.Unit] */
    public static void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (LynxEnv.inst().hasInited()) {
            return;
        }
        if (!(context instanceof Application)) {
            Context applicationContext = context.getApplicationContext();
            if (!(applicationContext instanceof Application) || applicationContext == null) {
                return;
            }
        }
        ((IHostAction) ServiceManager.LJIIJ(IHostAction.class)).initLynxEnv();
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        try {
            Npth.addAttachUserData(new AttachUserData() { // from class: X.0ofk
                @Override // com.bytedance.crash.AttachUserData
                public final Map<? extends String, ? extends String> getUserData(CrashType crashType) {
                    HashMap map = new HashMap();
                    map.put("last_lynx_url", "");
                    map.put("lynx_sdk_version", "");
                    return map;
                }
            }, CrashType.ALL);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.ly.ini.lyn98", "doin", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
