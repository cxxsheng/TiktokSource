package X;

import Y.ACListenerS48S0100000_11;
import android.util.ArrayMap;
import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback;
import com.bytedance.minigame.merge.appbase.base.utils.NativeDimenUtil;
import com.minigame.merge.miniapp.component.game.GameBannerManager;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import org.json.JSONObject;

/* renamed from: X.0JP0, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JP0 implements BdpBitmapLoadCallback {
    public final /* synthetic */ GameBannerManager LIZ;
    public final /* synthetic */ int LIZIZ;
    public final /* synthetic */ ImageView LIZJ;
    public final /* synthetic */ JSONObject LIZLLL;
    public final /* synthetic */ C0JP3 LJ;
    public final /* synthetic */ BdpAppContext LJFF;
    public final /* synthetic */ IApiRuntimeBase LJI;
    public final /* synthetic */ IApiRuntimeBase LJII;

    @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback
    public final void onSuccess() {
        if (this.LIZ.add(this.LIZIZ, this.LIZJ, this.LIZLLL, new C0JP4() { // from class: X.0JP2
            @Override // X.C0JP4
            public final void onMeasured(int i, View view) {
                C0JP3 c0jp3 = this.LIZ.LJ;
                if (c0jp3 == null) {
                    return;
                }
                C477550IhK c477550IhK = new C477550IhK();
                ((ArrayMap) c477550IhK.LIZIZ).put("width", Integer.valueOf(NativeDimenUtil.convertPxToRx(view.getMeasuredWidth())));
                ((ArrayMap) c477550IhK.LIZIZ).put("height", Integer.valueOf(NativeDimenUtil.convertPxToRx(view.getMeasuredHeight())));
                c0jp3.onStateChange(i, "loaded", c477550IhK.LIZ());
                C0JP3 c0jp32 = this.LIZ.LJ;
                C477550IhK c477550IhK2 = new C477550IhK();
                ((ArrayMap) c477550IhK2.LIZIZ).put("width", Integer.valueOf(NativeDimenUtil.convertPxToRx(view.getMeasuredWidth())));
                ((ArrayMap) c477550IhK2.LIZIZ).put("height", Integer.valueOf(NativeDimenUtil.convertPxToRx(view.getMeasuredHeight())));
                c0jp32.onStateChange(i, "resize", c477550IhK2.LIZ());
            }
        })) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZJ, new ACListenerS48S0100000_11(this, 32));
            return;
        }
        C0JP3 c0jp3 = this.LJ;
        if (c0jp3 == null) {
            return;
        }
        int i = this.LIZIZ;
        C477550IhK c477550IhK = new C477550IhK();
        ((ArrayMap) c477550IhK.LIZIZ).put(BgAudioManagerClient.API_CALLBACK_ERRMSG, "too much banner");
        c0jp3.onStateChange(i, "error", c477550IhK.LIZ());
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback
    public final void onFail(Exception exc) {
        C0JP3 c0jp3 = this.LJ;
        if (c0jp3 != null) {
            int i = this.LIZIZ;
            C477550IhK c477550IhK = new C477550IhK();
            ((ArrayMap) c477550IhK.LIZIZ).put(BgAudioManagerClient.API_CALLBACK_ERRMSG, "banner image loaded failed");
            c0jp3.onStateChange(i, "error", c477550IhK.LIZ());
        }
    }

    public C0JP0(GameBannerManager gameBannerManager, int i, ImageView imageView, JSONObject jSONObject, C0JP3 c0jp3, BdpAppContext bdpAppContext, IApiRuntimeBase iApiRuntimeBase, IApiRuntimeBase iApiRuntimeBase2) {
        this.LIZ = gameBannerManager;
        this.LIZIZ = i;
        this.LIZJ = imageView;
        this.LIZLLL = jSONObject;
        this.LJ = c0jp3;
        this.LJFF = bdpAppContext;
        this.LJI = iApiRuntimeBase;
        this.LJII = iApiRuntimeBase2;
    }
}
