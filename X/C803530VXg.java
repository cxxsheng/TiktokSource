package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.goldbooster_api.IRealNameService;
import com.ss.android.ugc.aweme.goldbooster_api.dummy.RealNameDummyServiceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0VXg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C803530VXg extends AbstractC1506330pC0 {
    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return "realNameAuth";
    }

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C803530VXg(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
        IRealNameService iRealNameServiceLIZ;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        try {
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IRealNameService.class, false);
            if (serviceFromMap != null) {
                iRealNameServiceLIZ = (IRealNameService) serviceFromMap;
            } else {
                iRealNameServiceLIZ = RealNameDummyServiceImpl.LIZ();
            }
            if (iRealNameServiceLIZ.showRealNameDialogWithIcon(params)) {
                iReturn.onSuccess(null, 1, "show real name dialog success");
            } else {
                iReturn.onFailed(0, "show real name dialog fail");
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ver.sho109", "h", "java/lang/Exception", ProfileManager.VERSION);
            iReturn.onFailed(0, e.getMessage());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
