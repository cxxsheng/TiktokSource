package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.layer.core.tetris.LiveTetris;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.utils.VSMediaUIConfigHelper;
import com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService;
import com.bytedance.android.livesdk.chatroom.vsplayer.model.PlayerViewControl;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06Gw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1622706Gw extends LiveTetris implements InterfaceC1668106Yi {
    public ViewGroup o;
    public ViewGroup p;
    public ViewGroup q;

    @Override // X.InterfaceC1668106Yi
    public final boolean canControlByPlayer(PlayerViewControl.KEY key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return true;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.LiveTetris, com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final void LJJIJLIJ() {
        ViewGroup viewGroup = this.o;
        if (viewGroup != null) {
            LJJIL(viewGroup, C1451750nly.class, false, false, null);
        }
        ViewGroup viewGroup2 = this.p;
        if (viewGroup2 != null) {
            LJJIL(viewGroup2, C067G.class, false, false, null);
        }
        ViewGroup viewGroup3 = this.q;
        if (viewGroup3 != null) {
            LJJIL(viewGroup3, C908400Zdb.class, false, false, null);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final View LJJIIZ(C1699506eM inflater) {
        IVSPlayerService iVSPlayerService;
        C06XK c06xkProvideVSPlayerViewControlService;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewLIZJ = inflater.LIZJ(R.layout.__res_0x7f0d3e5d);
        this.o = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id._4___res_0x7f0acab3);
        this.p = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id._0i2_res_0x7f0aacd2);
        this.q = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id.bq2);
        if (VSMediaUIConfigHelper.LIZ((MiddlewareBaseLayerContext) LJJIJIIJI()) && (iVSPlayerService = (IVSPlayerService) ServiceManager.getService(IVSPlayerService.class)) != null && (c06xkProvideVSPlayerViewControlService = iVSPlayerService.provideVSPlayerViewControlService(((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter())) != null) {
            c06xkProvideVSPlayerViewControlService.LIZLLL(0.0f, viewLIZJ, this, PlayerViewControl.KEY.LandscapePhoneInfo, PlayerViewControl.Style.HIDE, PlayerViewControl.Type.TOP, true, false, false);
        }
        return viewLIZJ;
    }
}
