package X;

import Y.ACListenerS26S0200000_13;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.bottombar.components.BaseDetailBottomOperation;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LZR, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LZR extends BaseDetailBottomOperation {
    public final C0LZT LJI;

    @Override // X.C0LUY
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d0b1f;
    }

    @Override // X.C0LUY
    public final String getTag() {
        return "WelfareSunlight";
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.components.BaseDetailBottomOperation
    public final AbstractC550300LbN LIZLLL() {
        View view = this.LIZIZ;
        DuxImageView duxImageView = null;
        if (view == null) {
            return null;
        }
        C1106510en8 c1106510en8 = new C1106510en8(view, this.LIZ);
        DuxImageView duxImageView2 = c1106510en8.x;
        if (duxImageView2 != null) {
            duxImageView = duxImageView2;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("mSunlightCloseBtn");
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView, new ACListenerS26S0200000_13(c1106510en8, this, 19));
        return c1106510en8;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0LZR(C0LZT creatorCallback, InterfaceC550250LbI managerContext) {
        super(managerContext);
        Intrinsics.checkNotNullParameter(creatorCallback, "creatorCallback");
        Intrinsics.checkNotNullParameter(managerContext, "managerContext");
        this.LJI = creatorCallback;
    }
}
