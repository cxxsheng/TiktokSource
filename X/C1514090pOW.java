package X;

import Y.AConsumerS14S0200100_31;
import Y.AConsumerS282S0200000_31;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0pOW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1514090pOW extends AbstractC1506330pC0 {
    public boolean a;

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return "updateLiveAppointment";
    }

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1514090pOW(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
        long j;
        C940590aTW c940590aTW;
        C940590aTW c940590aTW2;
        String strOptString;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        if (this.a) {
            return;
        }
        String strOptString2 = params.optString("type");
        try {
            strOptString = params.optString("group_id");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bul.br.l.liv683", "h", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (strOptString != null) {
            j = Long.parseLong(strOptString);
        } else {
            j = 0;
        }
        this.a = true;
        if (Intrinsics.areEqual(strOptString2, "appoint")) {
            ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
            if (iLiveOuterServiceLLLLLLIL != null && iLiveOuterServiceLLLLLLIL.LLL() != null && (c940590aTW2 = C533910Kq2.LIZ) != null) {
                c940590aTW2.LIZIZ(j, new AConsumerS14S0200100_31(this, iReturn, j, 0), new AConsumerS282S0200000_31(this, iReturn, 7));
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(strOptString2, "cancel")) {
            ILiveOuterService iLiveOuterServiceLLLLLLIL2 = LiveOuterService.LLLLLLIL();
            if (iLiveOuterServiceLLLLLLIL2 == null || iLiveOuterServiceLLLLLLIL2.LLL() == null || (c940590aTW = C533910Kq2.LIZ) == null) {
                return;
            }
            c940590aTW.LIZ(j, new AConsumerS14S0200100_31(this, iReturn, j, 1), new AConsumerS282S0200000_31(this, iReturn, 8));
            return;
        }
        this.a = false;
    }
}
