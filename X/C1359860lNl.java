package X;

import Y.ACListenerS66S0100000_29;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.EffectTextViewModel;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.ugc.tools.view.widget.CircleProgressView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lNl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1359860lNl extends RecyclerView.ViewHolder {
    public static final int g = (int) UIUtils.dip2Px(CukaieManifest.LIZ(), 2.0f);
    public static final int h = (int) UIUtils.dip2Px(CukaieManifest.LIZ(), 3.0f);
    public final InterfaceC1359850lNk a;
    public final EffectTextViewModel b;
    public final SimpleDraweeView c;
    public final View d;
    public final CircleProgressView e;
    public C1359920lNr f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1359860lNl(View itemView, InterfaceC1359850lNk interfaceC1359850lNk, EffectTextViewModel effectTextViewModel) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = interfaceC1359850lNk;
        this.b = effectTextViewModel;
        this.c = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.npc);
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3_b_res_0x7f0ac43e);
        CircleProgressView circleProgressView = (CircleProgressView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.kf__res_0x7f0a4712);
        this.e = circleProgressView;
        if (circleProgressView != null) {
            circleProgressView.setProgressColor(-1);
            circleProgressView.setMaxProgress(100);
            circleProgressView.setCircleWidth(g);
            circleProgressView.setBgCircleWidth(h);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS66S0100000_29(this, 46));
    }
}
