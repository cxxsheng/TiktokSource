package X;

import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.DialogAfterSendService;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.FePageAfterSendService;
import com.bytedance.android.scope.ScopeManager;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0su2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1648950su2 extends LiveRecyclableWidget {
    public final ViewOnTouchListenerC1648960su3 a = ViewOnTouchListenerC1648960su3.a;
    public final ViewOnTouchListenerC1648940su1 b = ViewOnTouchListenerC1648940su1.a;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3c37;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        Object objLJFF;
        Object objLJFF2;
        GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
        if (giftScopeLIZIZ != null) {
            ScopeManager.LIZ.getClass();
            objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, DialogAfterSendService.class);
        } else {
            objLJFF = null;
        }
        DialogAfterSendService dialogAfterSendService = (DialogAfterSendService) objLJFF;
        if (dialogAfterSendService != null) {
            dialogAfterSendService.c = null;
        }
        GiftScope giftScopeLIZIZ2 = C1650630swk.LIZIZ();
        if (giftScopeLIZIZ2 != null) {
            ScopeManager.LIZ.getClass();
            objLJFF2 = ScopeManager.LJFF(giftScopeLIZIZ2, FePageAfterSendService.class);
        } else {
            objLJFF2 = null;
        }
        FePageAfterSendService fePageAfterSendService = (FePageAfterSendService) objLJFF2;
        if (fePageAfterSendService != null) {
            fePageAfterSendService.e = null;
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        Object objLJFF;
        GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
        Object objLJFF2 = null;
        if (giftScopeLIZIZ != null) {
            ScopeManager.LIZ.getClass();
            objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, DialogAfterSendService.class);
        } else {
            objLJFF = null;
        }
        DialogAfterSendService dialogAfterSendService = (DialogAfterSendService) objLJFF;
        if (dialogAfterSendService != null) {
            dialogAfterSendService.c = new InterfaceC1649080suF() { // from class: X.0su4
                @Override // X.InterfaceC1649080suF
                public final void onEnd() {
                    ViewGroup viewGroup = this.LIZ.containerView;
                    if (viewGroup != null) {
                        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewGroup, null);
                    }
                }

                @Override // X.InterfaceC1649080suF
                public final void onStart() {
                    C1648950su2 c1648950su2 = this.LIZ;
                    ViewGroup viewGroup = c1648950su2.containerView;
                    if (viewGroup != null) {
                        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewGroup, c1648950su2.a);
                    }
                }
            };
        }
        GiftScope giftScopeLIZIZ2 = C1650630swk.LIZIZ();
        if (giftScopeLIZIZ2 != null) {
            ScopeManager.LIZ.getClass();
            objLJFF2 = ScopeManager.LJFF(giftScopeLIZIZ2, FePageAfterSendService.class);
        }
        FePageAfterSendService fePageAfterSendService = (FePageAfterSendService) objLJFF2;
        if (fePageAfterSendService != null) {
            fePageAfterSendService.e = new InterfaceC1649080suF() { // from class: X.0su5
                @Override // X.InterfaceC1649080suF
                public final void onEnd() {
                    ViewGroup viewGroup = this.LIZ.containerView;
                    if (viewGroup != null) {
                        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewGroup, null);
                    }
                }

                @Override // X.InterfaceC1649080suF
                public final void onStart() {
                    C1648950su2 c1648950su2 = this.LIZ;
                    ViewGroup viewGroup = c1648950su2.containerView;
                    if (viewGroup != null) {
                        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewGroup, c1648950su2.b);
                    }
                }
            };
        }
    }
}
