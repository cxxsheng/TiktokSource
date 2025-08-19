package X;

import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.business.guestmode.uiwidget.widget.Utils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k9I, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1312450k9I extends AbstractC1312530k9Q {
    public String i;

    @Override // X.AbstractC1312530k9Q
    public final void LIZJ() {
    }

    @Override // X.AbstractC1312530k9Q
    public final void LJI(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // X.AbstractC1312530k9Q
    public final void LJII() {
    }

    @Override // X.AbstractC1312530k9Q
    public final void LJIIJ() {
    }

    @Override // X.AbstractC1312530k9Q
    public final void LIZIZ() {
        this.f.post(new Runnable() { // from class: X.0k9K
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                long collectCount;
                String string;
                AwemeStatistics statistics;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.a, R.id.d5v);
                TransmitHandler transmitHandler = Utils.LIZ;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, Utils.LIZIZ(this.a.c));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.a, R.id.d5x), Utils.LIZIZ(this.a.c));
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.a, R.id.d5v), ViewOnTouchListenerC1006003pn.a);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.a, R.id.d5v).setVisibility(0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.a, R.id.d5x).setVisibility(0);
                final C1312450k9I c1312450k9I = this.a;
                Aweme awemeLJ = c1312450k9I.LJ();
                if (awemeLJ != null && (statistics = awemeLJ.getStatistics()) != null) {
                    collectCount = statistics.getCollectCount();
                } else {
                    collectCount = 0;
                }
                Aweme awemeLJ2 = c1312450k9I.LJ();
                FragmentActivity fragmentActivity = c1312450k9I.c;
                if (fragmentActivity != null && fragmentActivity.getString(R.string.__res_0x7f111577) != null) {
                    string = c1312450k9I.c.getString(R.string.__res_0x7f111577);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                } else {
                    string = "收藏";
                }
                c1312450k9I.i = Utils.LIZ(awemeLJ2, collectCount, string);
                c1312450k9I.f.post(new Runnable() { // from class: X.0k9J
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1312450k9I.a, R.id.d5x)).setText(c1312450k9I.i);
                    }
                });
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1312450k9I(Fragment fragment, View view) {
        super(fragment, view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.i = "";
    }
}
