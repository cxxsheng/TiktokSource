package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.crash.Ensure;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.core.model.context.IContextProvider;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0YE8, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YE8 extends AbstractC1506330pC0 {
    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return "openXiguaDialog";
    }

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0YE8(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
        Integer numValueOf;
        C892520Yt5 c892520Yt5;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        super.handle(params, iReturn);
        String string = JSONObjectProtectorUtils.getString(params, "item_id");
        IContextProvider provider = getContextProviderFactory().getProvider(C892520Yt5.class);
        if (provider != null && (c892520Yt5 = (C892520Yt5) provider.provideInstance()) != null) {
            numValueOf = Integer.valueOf(c892520Yt5.LIZIZ);
        } else {
            numValueOf = null;
        }
        int iIntValue = -1;
        if (numValueOf == null || numValueOf.intValue() == -1) {
            Exception exc = new Exception("open xigua panel failed , sessionId is null");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("search_bandage_exception_monitor, e: ");
            sb.append(exc);
            Ensure.ensureNotReachHereWithLogType("search_bandage_exception_monitor", exc, StringBuilderCache.release(sb));
        }
        Intrinsics.checkNotNull(string);
        if (numValueOf != null) {
            iIntValue = numValueOf.intValue();
        }
        EventBusWrapper.post(new C0YE9(string, iIntValue));
    }
}
