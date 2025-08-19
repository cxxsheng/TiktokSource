package X;

import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.shadow.ITopShadowManager;
import com.ss.android.ugc.aweme.shadow.TopShadowManager;
import com.ss.android.ugc.aweme.shadow.config.HpVideoTopShadowConfig;

/* renamed from: X.0aCa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C930090aCa extends AbstractC925730a5Y {
    public View o;

    @Override // X.AbstractC925730a5Y, com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void ti() {
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final int zh() {
        return R.id.o51;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Qh(Room room) {
        ITopShadowManager iTopShadowManagerLIZIZ;
        C920120ZwV c920120ZwV;
        VHPreviewContext vHPreviewContextEh = Eh();
        Aweme aweme = null;
        if ((vHPreviewContextEh instanceof C920120ZwV) && (c920120ZwV = (C920120ZwV) vHPreviewContextEh) != null) {
            aweme = c920120ZwV.x2;
        }
        this.o = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.containerView, R.id.o54);
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ITopShadowManager.class, false);
        if (serviceFromMap != null) {
            iTopShadowManagerLIZIZ = (ITopShadowManager) serviceFromMap;
        } else {
            iTopShadowManagerLIZIZ = TopShadowManager.LIZIZ();
        }
        if (iTopShadowManagerLIZIZ != null) {
            iTopShadowManagerLIZIZ.LIZ(this.o, new C930303da(aweme));
        }
    }

    @Override // X.InterfaceC925810a5g
    public final boolean r2(Room room, VHPreviewContext vHPreviewContext) {
        return HpVideoTopShadowConfig.LIZIZ();
    }
}
