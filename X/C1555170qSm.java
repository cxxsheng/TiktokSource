package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.core.model.context.IContextProvider;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ad.hybrid.impl.bridges.nagivate.CommercialAdNavigateMethod;
import com.ss.android.ugc.aweme.ad.hybrid.impl.bridges.nagivate.LogData;
import com.ss.android.ugc.aweme.ad.hybrid.impl.bridges.nagivate.NavigateModel;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0qSm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1555170qSm extends AbstractC1506330pC0 {
    public static final WeakHashMap<BulletContainerView, WeakReference<AbstractC1506330pC0>> a = new WeakHashMap<>();

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        Lazy lazy = CommercialAdNavigateMethod.LIZ;
        return CommercialAdNavigateMethod.LIZJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1555170qSm(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
        String callerId;
        IContextProvider provider;
        WeakReference<AbstractC1506330pC0> weakReference;
        AbstractC1506330pC0 abstractC1506330pC0;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        super.handle(params, iReturn);
        try {
            NavigateModel navigateModel = (NavigateModel) GsonUtil.fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(params), NavigateModel.class);
            LogData logData = navigateModel.getLogData();
            if (logData != null) {
                callerId = logData.getCallerId();
            } else {
                callerId = null;
            }
            if (Intrinsics.areEqual(callerId, "openAdRouter") && (provider = getContextProviderFactory().getProvider(BulletContainerView.class)) != null && (weakReference = a.get(provider.provideInstance())) != null && (abstractC1506330pC0 = weakReference.get()) != null) {
                Intrinsics.checkNotNull(navigateModel);
                abstractC1506330pC0.handle(C1555160qSl.LIZ(navigateModel), iReturn);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.hy.im.bri.can10", "rudow2met", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
