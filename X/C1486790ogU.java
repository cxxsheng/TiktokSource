package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.service.IHostCommerceServiceLive;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0ogU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1486790ogU implements C07VH, InterfaceC1486780ogT {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1486780ogT
    public final Fragment showLivePromotionListFragment(Context context, JSONObject livePromotionListParams) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(livePromotionListParams, "livePromotionListParams");
        IHostCommerceServiceLive iHostCommerceServiceLive = (IHostCommerceServiceLive) ServiceManager.getService(IHostCommerceServiceLive.class);
        if (iHostCommerceServiceLive != null) {
            return iHostCommerceServiceLive.showLivePromotionListFragment(context, livePromotionListParams);
        }
        return null;
    }
}
