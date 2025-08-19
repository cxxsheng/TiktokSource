package Y;

import X.AbstractC1428660nAj;
import X.C1431860nFt;
import X.C1485720oel;
import X.C1931207ad;
import X.InterfaceC1421980mzx;
import android.view.View;
import com.bytedance.android.annie.AnnieEnv;
import com.bytedance.android.annie.api.bridge.BaseJSBridgeMethodFactory;
import com.bytedance.android.live.broadcastgame.AudienceInteractPlayBehavior;
import com.bytedance.android.live.browser.jsbridge.JsBridgeAssistService;
import com.bytedance.android.live.browser.jsbridge.state.BaseObservableState;
import com.bytedance.android.live.browser.jsbridge.state.StateObservingService;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.effect.api.ILiveEffectComposerManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.ToolbarComponentCheckManager;
import com.bytedance.android.livesdk.message.model.WishFinishMessage;
import com.bytedance.android.livesdk.widget.WishFinishGestureWidget;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.functions.Action;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public class AActionS414S0200000_30 implements Action {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // io.reactivex.functions.Action
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
        }
    }

    public static final void run$3(AActionS414S0200000_30 aActionS414S0200000_30) {
        ((C1485720oel) aActionS414S0200000_30.l0).a.remove((RoomContext) aActionS414S0200000_30.l1);
    }

    public static final void run$0(AActionS414S0200000_30 aActionS414S0200000_30) {
        Lazy lazy = ToolbarComponentCheckManager.LIZ;
        ToolbarComponentCheckManager.LJI(((AudienceInteractPlayBehavior) aActionS414S0200000_30.l0).b, C1931207ad.LJ);
        ((AudienceInteractPlayBehavior) aActionS414S0200000_30.l0).b.removeObserver("cmd_specific_behavior_un_loaded", (Observer) aActionS414S0200000_30.l1);
    }

    public static final void run$1(AActionS414S0200000_30 aActionS414S0200000_30) {
        ((InterfaceC1421980mzx) AnnieEnv.LIZIZ(InterfaceC1421980mzx.class)).LJZI((BaseJSBridgeMethodFactory) aActionS414S0200000_30.l0);
        ((JsBridgeAssistService) aActionS414S0200000_30.l1).mAnnieFactoryCollection.remove((BaseJSBridgeMethodFactory) aActionS414S0200000_30.l0);
    }

    public static final void run$2(AActionS414S0200000_30 aActionS414S0200000_30) {
        BaseObservableState baseObservableState;
        AbstractC1428660nAj abstractC1428660nAj = (AbstractC1428660nAj) aActionS414S0200000_30.l0;
        if ((abstractC1428660nAj instanceof BaseObservableState) && (baseObservableState = (BaseObservableState) abstractC1428660nAj) != null) {
            baseObservableState.LJIIIZ();
        }
        ((StateObservingService) aActionS414S0200000_30.l1).LIZJ((AbstractC1428660nAj) aActionS414S0200000_30.l0);
    }

    public static final void run$4(AActionS414S0200000_30 aActionS414S0200000_30) {
        View contentView = ((WishFinishGestureWidget) aActionS414S0200000_30.l0).contentView;
        Intrinsics.checkNotNullExpressionValue(contentView, "contentView");
        UtilityKotlinExtentionsKt.LJIJI(contentView);
        WishFinishGestureWidget wishFinishGestureWidget = (WishFinishGestureWidget) aActionS414S0200000_30.l0;
        long j = ((WishFinishMessage) aActionS414S0200000_30.l1).e;
        ILiveEffectComposerManager iLiveEffectComposerManager = wishFinishGestureWidget.c;
        if (iLiveEffectComposerManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("composerManager");
            iLiveEffectComposerManager = null;
        }
        iLiveEffectComposerManager.LLLLZLLLI(C1431860nFt.LIZIZ, String.valueOf(j));
    }

    public AActionS414S0200000_30(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
