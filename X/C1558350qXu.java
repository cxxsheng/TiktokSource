package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.core.model.context.IContextProvider;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.commercialize.feed.loki.LokiXBridgeMethodServiceImpl;
import com.ss.android.ugc.aweme.commercialize.service.ILokiXBridgeMethodService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0qXu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1558350qXu extends AbstractC1506330pC0 {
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
    public C1558350qXu(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "feedLearnMoreButtonClick";
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
        int iHashCode;
        String strLIZ;
        Object objProvideInstance;
        ILokiXBridgeMethodService iLokiXBridgeMethodServiceLIZLLL;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        C1567870qnG c1567870qnG = (C1567870qnG) getContextProviderFactory().provideInstance(C1567870qnG.class);
        int iHashCode2 = 0;
        if (c1567870qnG != null && c1567870qnG.LIZ()) {
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILokiXBridgeMethodService.class, false);
            if (serviceFromMap != null) {
                iLokiXBridgeMethodServiceLIZLLL = (ILokiXBridgeMethodService) serviceFromMap;
            } else {
                iLokiXBridgeMethodServiceLIZLLL = LokiXBridgeMethodServiceImpl.LIZLLL();
            }
            iLokiXBridgeMethodServiceLIZLLL.LIZIZ(getContextProviderFactory(), params, iReturn);
            return;
        }
        IContextProvider provider = getContextProviderFactory().getProvider(BulletContainerView.class);
        if (provider != null && (objProvideInstance = provider.provideInstance()) != null) {
            iHashCode = objProvideInstance.hashCode();
        } else {
            iHashCode = 0;
        }
        IContextProvider provider2 = getContextProviderFactory().getProvider(AnnieXLynxView.class);
        if (provider2 != null) {
            Object objProvideInstance2 = provider2.provideInstance();
            if (objProvideInstance2 != null) {
                iHashCode2 = objProvideInstance2.hashCode();
            }
            iHashCode = iHashCode2;
        }
        C1569170qpM c1569170qpM = (C1569170qpM) GsonUtil.fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(params), C1569170qpM.class);
        try {
            if (c1569170qpM == null || (strLIZ = c1569170qpM.LIZ()) == null) {
                strLIZ = "{}";
            }
            JSONObject jSONObject = new JSONObject(strLIZ);
            jSONObject.put("is_annie", true);
            jSONObject.put("is_from_component", 1);
            if (c1569170qpM != null) {
                c1569170qpM.LJII(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bul.br.ad.fee229", "h", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        Intrinsics.checkNotNull(c1569170qpM);
        EventBusWrapper.post(new C1566690qlM(c1569170qpM, iHashCode));
    }
}
