package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0enT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1106720enT extends AbstractC1506330pC0 {
    public final String a;

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1106720enT(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "shouldShowLynxDialog";
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        super.handle(params, iReturn);
        try {
            if (params.has("id") && params.has("result")) {
                String strOptString = params.optString("id");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                boolean zOptBoolean = params.optBoolean("result");
                ConcurrentHashMap<String, Function1<Boolean, Unit>> concurrentHashMap = C1017170cT2.LIZ;
                Function1<Boolean, Unit> function1 = concurrentHashMap.get(strOptString);
                if (function1 != null) {
                    function1.invoke(Boolean.valueOf(zOptBoolean));
                }
                concurrentHashMap.remove(strOptString);
                ALog.i("PopViewManager", "shouldShowLynxDialog id: " + strOptString + ", result:" + zOptBoolean);
                return;
            }
            ALog.i("PopViewManager", "shouldShowLynxDialog failed because id or result is empty.");
            iReturn.onFailed(0, "no params found");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mai.dia13.set45", "h", "java/lang/Exception", ProfileManager.VERSION);
            iReturn.onFailed(0, e.getMessage());
        }
    }
}
