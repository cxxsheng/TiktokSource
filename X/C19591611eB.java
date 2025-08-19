package X;

import Y.ACListenerS40S0100000_2;
import Y.ACListenerS76S0100000_39;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11eB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19591611eB extends AbstractC19591711eC {

    /* renamed from: m, reason: collision with root package name */
    public int f3979m = UserPublishActiveness.INVALID_VALUE;
    public String n = "";

    @Override // X.AbstractC19591711eC
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d1423;
    }

    @Override // X.AbstractC19591711eC, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/gamecp/business/download/custommade/fragment/CustomInstallFailFragment";
    }

    @Override // X.AbstractC19591711eC, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "CustomInstallFailFragment";
    }

    @Override // X.AbstractC19591711eC
    public final String zV() {
        return "install_fail";
    }

    @Override // X.AbstractC19591711eC
    public final String wV() {
        return this.n;
    }

    @Override // X.AbstractC19591711eC
    public final int xV() {
        return this.f3979m;
    }

    @Override // X.AbstractC19591711eC
    public final void initView(View contentView) {
        View viewInflate;
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        super.initView(contentView);
        AV();
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.bottom_layout);
        if (C455180HmL.LIZLLL()) {
            viewInflate = LayoutInflater.from(contentView.getContext()).inflate(R.layout.__res_0x7f0d1421, viewGroup);
        } else {
            viewInflate = LayoutInflater.from(contentView.getContext()).inflate(R.layout.__res_0x7f0d1428, viewGroup);
        }
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.View");
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._2ni_res_0x7f0aba2d);
        textView.setText("重新安装");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS76S0100000_39(this, 1));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._3by_res_0x7f0abea6), new ACListenerS40S0100000_2(this, 80));
    }
}
