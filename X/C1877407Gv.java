package X;

import Y.AConsumerS91S0100000_3;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.tetris.layer.core.tetris.LiveTetris;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.live.room.api.messagewindow.service.IMsgWindowService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.AutoFallbackHybridComponentContainer;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Gv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1877407Gv extends LiveTetris implements Observer<KVData> {
    public AutoFallbackHybridComponentContainer o;
    public final String p = "webcast_payroom_live_boost_ticket_close";
    public AbstractC1625090sHY q;

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.LiveTetris, com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final void onDestroy() {
        super.onDestroy();
        AutoFallbackHybridComponentContainer autoFallbackHybridComponentContainer = this.o;
        if (autoFallbackHybridComponentContainer != null) {
            autoFallbackHybridComponentContainer.e = null;
            HybridCard hybridCard = autoFallbackHybridComponentContainer.c;
            if (hybridCard != null) {
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(hybridCard, null);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(autoFallbackHybridComponentContainer, autoFallbackHybridComponentContainer.c);
                autoFallbackHybridComponentContainer.c.release();
                autoFallbackHybridComponentContainer.c = null;
            }
        }
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final void LJJIJLIJ() {
        C1624910sHG c1624910sHGLIZIZ;
        C06NX c06nxCardBuilder;
        C1624930sHI c1624930sHILIZ;
        if (C07YC.LIZJ()) {
            IMsgWindowService iMsgWindowService = (IMsgWindowService) ServiceManager.getService(IMsgWindowService.class);
            if (iMsgWindowService != null && (c06nxCardBuilder = iMsgWindowService.cardBuilder()) != null && (c1624930sHILIZ = c06nxCardBuilder.LIZ(new ALambdaS916S0100000_32(this, 975))) != null) {
                c1624910sHGLIZIZ = c1624930sHILIZ.LIZIZ();
            } else {
                c1624910sHGLIZIZ = null;
            }
            this.q = c1624910sHGLIZIZ;
        }
        AutoFallbackHybridComponentContainer autoFallbackHybridComponentContainer = this.o;
        if (autoFallbackHybridComponentContainer != null) {
            autoFallbackHybridComponentContainer.setVisibility(8);
        }
        LJJJIL();
        DataCenter dataCenter = ((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter();
        if (dataCenter != null) {
            dataCenter.observe("paid_live_show_share_ticket_panel", this);
        }
        ((InterfaceC918970Zue) ((IBaseBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).registerJsEventSubscriber(this.p).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJFF(this))).LIZ(new AConsumerS91S0100000_3(this, 607));
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00ed  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJIL() {
        /*
            Method dump skipped, instructions count: 313
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1877407Gv.LJJJIL():void");
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final View LJJIIZ(C1699506eM inflater) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewLIZJ = inflater.LIZJ(R.layout.__res_0x7f0d4398);
        this.o = (AutoFallbackHybridComponentContainer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id.qcw);
        return viewLIZJ;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        KVData kVData = (KVData) obj;
        if (kVData != null && kVData.getKey() != null) {
            String key = kVData.getKey();
            if (key.hashCode() == -1385258445 && key.equals("paid_live_show_share_ticket_panel")) {
                LJJJIL();
            }
        }
    }
}
