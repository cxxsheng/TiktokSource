package X;

import Y.ACListenerS50S0200000_38;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10BX, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10BX extends C10BY {
    public final View g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10BX(ViewGroup parent) {
        super(parent, R.layout.__res_0x7f0d206f);
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.svk);
    }

    @Override // X.C10BY
    public final void h2(C19246010Bb c19246010Bb) {
        Object objLIZJ;
        C19244810Ap c19244810Ap = c19246010Bb.LIZ;
        C19245910Ba c19245910Ba = null;
        if (c19244810Ap != null && (objLIZJ = c19244810Ap.LIZJ()) != null && !(objLIZJ instanceof C19245910Ba)) {
            return;
        }
        super.h2(c19246010Bb);
        C19244810Ap c19244810Ap2 = c19246010Bb.LIZ;
        if (c19244810Ap2 != null) {
            c19245910Ba = (C19245910Ba) c19244810Ap2.LIZJ();
        }
        View view = this.g;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS50S0200000_38(c19246010Bb, c19245910Ba, 28));
        }
    }
}
