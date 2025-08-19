package X;

import Y.ACListenerS40S0100000_2;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.poi.player.api.PlayState;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15XG, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15XG implements C15XH {
    @Override // X.C15XH
    public final void LIZ(C0G00 c0g00) {
    }

    @Override // X.C15XH
    public final void LIZIZ(C15X9 c15x9) {
    }

    @Override // X.C15XH
    public final void LIZLLL(JsonObject jsonObject) {
    }

    @Override // X.C15XH
    public final void LJFF() {
    }

    @Override // X.C15XH
    public final void LJI() {
    }

    @Override // X.C15XH
    public final void LJII(JsonObject jsonObject) {
    }

    @Override // X.C15XH
    public final void LJIIIIZZ(String str) {
    }

    @Override // X.InterfaceC20575915Wo
    public final void onPlayCompleted() {
    }

    @Override // X.InterfaceC20575915Wo
    public final void onProgressUpdate(int i, int i2) {
    }

    @Override // X.InterfaceC20575915Wo
    public final void onRenderStart() {
    }

    @Override // X.InterfaceC20575915Wo
    public final void onVideoSizeChanged(int i, int i2) {
    }

    @Override // X.C15XH
    public final void release() {
    }

    @Override // X.InterfaceC20575915Wo
    public final void LIZJ(PlayState state) {
        Intrinsics.checkNotNullParameter(state, "state");
    }

    @Override // X.InterfaceC20575915Wo
    public final void onError(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
    }

    @Override // X.C15XH
    public final View createView(ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d299e, parent, false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new RelativeLayout.LayoutParams(-1, -2));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.t_2_res_0x7f0a84e5), new ACListenerS40S0100000_2(parent, 3395));
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "apply(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
