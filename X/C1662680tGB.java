package X;

import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.photos.horizon.holder.video.normal.EventHandlePresenter;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonStruct;
import com.ss.android.ugc.aweme.horizon.model.HorizonModelHelper;

/* renamed from: X.0tGB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1662680tGB implements InterfaceC20120813hL {
    public final String LIZ;
    public final /* synthetic */ EventHandlePresenter LIZIZ;
    public final /* synthetic */ boolean LIZJ;

    @Override // X.InterfaceC20120813hL
    public final String LIZ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC20120813hL
    public final InterfaceC20076613aD LIZIZ() {
        CommonHorizonStruct commonHorizonStruct = this.LIZIZ.l;
        if (commonHorizonStruct != null) {
            return HorizonModelHelper.LJ(commonHorizonStruct);
        }
        return null;
    }

    @Override // X.InterfaceC20120813hL
    public final String trigger() {
        if (this.LIZJ) {
            return "horizon_select";
        }
        return "vertical_first_clip";
    }

    @Override // X.InterfaceC20120813hL
    public final FrameLayout getVideoContainer() {
        EventHandlePresenter eventHandlePresenter = this.LIZIZ;
        return (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(eventHandlePresenter.a, eventHandlePresenter.p.LJIIJJI());
    }

    public C1662680tGB(String str, EventHandlePresenter eventHandlePresenter, boolean z) {
        this.LIZIZ = eventHandlePresenter;
        this.LIZJ = z;
        this.LIZ = str;
    }
}
