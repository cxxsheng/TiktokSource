package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.core.model.context.IContextProvider;
import com.ss.android.ugc.aweme.ad.base.settings.FeedComponentSchedulerExp;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0qwR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1573560qwR extends AbstractC1506330pC0 {
    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return "getVideoProgressTime";
    }

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1573560qwR(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, final InterfaceC537170KvI iReturn) {
        Fragment fragment;
        C1573600qwV c1573600qwVLIZ;
        C1673830tYA<InterfaceC21326018Rb> c1673830tYA;
        InterfaceC21326018Rb value;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        IContextProvider provider = getContextProviderFactory().getProvider(Fragment.class);
        if (provider != null) {
            fragment = (Fragment) provider.provideInstance();
        } else {
            fragment = null;
        }
        if (FeedComponentSchedulerExp.LIZ() && fragment != null && (c1573600qwVLIZ = C1573590qwU.LIZ(fragment)) != null && (c1673830tYA = c1573600qwVLIZ.a) != null && (value = c1673830tYA.getValue()) != null) {
            iReturn.onSuccess(new JSONObject(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("progress_time", Long.valueOf(value.getProgress())))));
        } else {
            EventBusWrapper.post(new C1971907hC(new InterfaceC1668740tPx() { // from class: X.0pDD
                @Override // X.InterfaceC1668740tPx
                public final void LIZ(long j) {
                    iReturn.onSuccess(new JSONObject(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("progress_time", Long.valueOf(j)))));
                }
            }));
        }
    }
}
