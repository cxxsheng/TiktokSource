package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.ISendGiftResult;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sj4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1642150sj4 implements InterfaceC1642410sjU {
    public final Context LIZ;
    public final DataCenter LIZIZ;
    public final ViewGroup LIZJ;
    public final C1642380sjR LIZLLL;
    public IGift LJ;
    public C0AYD LJFF;

    @Override // X.InterfaceC1642410sjU
    public void LIZ() {
    }

    @Override // X.InterfaceC1642410sjU
    public void LIZIZ() {
    }

    public abstract void LIZLLL();

    public void LJ(long j) {
    }

    public void LJFF(ISendGiftResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
    }

    public abstract void LJI(C0AYD c0ayd);

    public AbstractC1642150sj4(int i, Context context, DataCenter dataCenter) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.LIZ = context;
        this.LIZIZ = dataCenter;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), i, new FrameLayout(context), false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.LIZJ = viewGroup;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new ACListenerS40S0100000_2(this, 703));
        this.LIZLLL = new C1642380sjR(viewGroup, LayoutParamExtensionsKt.LIZIZ(viewGroup.getLayoutParams(), null, null, null, null, null, null, null), this);
    }
}
