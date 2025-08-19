package X;

import Y.AObjectS336S0100000_49;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.1EOx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2284921EOx {
    public final HSImageView LIZ;
    public final TextView LIZIZ;
    public final TextView LIZJ;
    public final Context LIZLLL;
    public C264250AHc LJ;
    public final String LJFF;
    public final InterfaceC2284941EOz LJI;
    public int LJII;

    public C2284921EOx(View view, Context context, String str, InterfaceC2284941EOz interfaceC2284941EOz) {
        HSImageView hSImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.image);
        this.LIZ = hSImageView;
        this.LIZIZ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.text);
        this.LIZJ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0_9_res_0x7f0ab1a1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(hSImageView, new ViewOnClickListenerC1274604s1(new AObjectS336S0100000_49(this, 4), 500L));
        LiveAccessibilityHelper.LIZ(hSImageView, C1621630sBy.LJJIII(R.string.__res_0x7f1196a9));
        this.LIZLLL = context;
        this.LJFF = str;
        this.LJI = interfaceC2284941EOz;
    }
}
