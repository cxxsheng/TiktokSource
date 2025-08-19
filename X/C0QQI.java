package X;

import Y.ACListenerS53S0100000_16;
import android.view.View;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QQI, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QQI extends C1FXB {
    @Override // X.C1FXB
    public final View LIZLLL() {
        LinearLayout linearLayoutLIZJ = LIZJ();
        if (this.LJII) {
            LinearLayout linearLayoutLIZ = LIZ(R.drawable.__res_0x7f083328, R.string.__res_0x7f11230c);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayoutLIZ, new ACListenerS53S0100000_16(this, 42));
            linearLayoutLIZJ.addView(linearLayoutLIZ);
        }
        return linearLayoutLIZJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0QQI(View contentView, C742950SyQ c742950SyQ) {
        super(contentView, c742950SyQ);
        Intrinsics.checkNotNullParameter(contentView, "contentView");
    }
}
