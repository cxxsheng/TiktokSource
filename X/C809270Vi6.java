package X;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0Vi6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C809270Vi6 extends AbstractC1506330pC0 {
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
    public C809270Vi6(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "openLiveRoom";
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) throws Exception {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        try {
            Context context = getContext();
            if (context != null) {
                JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(params, "room_id_list");
                ArrayList arrayList = new ArrayList();
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    arrayList.add(Long.valueOf(Long.parseLong(jSONArray.get(i).toString())));
                }
                String string = JSONObjectProtectorUtils.getString(params, "current_room_id");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                long j = Long.parseLong(string);
                String string2 = JSONObjectProtectorUtils.getString(params, "enter_from");
                LiveOuterService.LLLLLLIL().LJJLIL();
                C937470aOU c937470aOU = C620150ODy.LIZ;
                C923160a1P c923160a1P = new C923160a1P(context, j);
                c923160a1P.LIZIZ.LJ = string2;
                c923160a1P.LIZIZ.LJIIJJI = CollectionsKt___CollectionsKt.toLongArray(arrayList);
                c937470aOU.LIZJ(c923160a1P);
                iReturn.onSuccess(null);
                return;
            }
            throw new Exception("context is null");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.br.fra1.LiveMethod", "h", "java/lang/Exception", ProfileManager.VERSION);
            iReturn.onFailed(-1, e.getMessage());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
