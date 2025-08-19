package X;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.tc21.ShareTC21ServiceImpl;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0fBp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1121820fBp extends AbstractC1506330pC0 {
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
    public C1121820fBp(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "shareActivity";
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, final InterfaceC537170KvI iReturn) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        super.handle(params, iReturn);
        Context context = (Context) new WeakReference(getContext()).get();
        if (context != null) {
            try {
                Object objFromJson = GsonUtil.fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(params), (Class<Object>) new HashMap().getClass());
                Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                HashMap map = (HashMap) objFromJson;
                if (map.get("shareType") instanceof Double) {
                    Object obj = map.get("shareType");
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Double");
                    map.put("shareType", Integer.valueOf((int) ((Double) obj).doubleValue()));
                }
                ShareTC21ServiceImpl.LJFF().LIZJ(context, map, new InterfaceC20693515rW() { // from class: X.0emk
                    @Override // X.InterfaceC20693515rW
                    public final void onSuccess() {
                        iReturn.onSuccess(null);
                    }

                    @Override // X.InterfaceC20693515rW
                    public final void onCancel() {
                        iReturn.onFailed(-7, "cancel");
                    }

                    @Override // X.InterfaceC20693515rW
                    public final void LIZ(Map<String, ? extends Object> map2) {
                        Intrinsics.checkNotNullParameter(map2, "map");
                        iReturn.onSuccess(new JSONObject(map2));
                    }

                    @Override // X.InterfaceC20693515rW
                    public final void onFail(String msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        iReturn.onFailed(0, msg);
                    }
                });
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.js.bul.ShareActivityMethod", "directlyShare", "java/lang/Exception", ProfileManager.VERSION);
                iReturn.onFailed(-3, "");
            }
        }
    }
}
