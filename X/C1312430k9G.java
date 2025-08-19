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

/* renamed from: X.0k9G, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1312430k9G extends AbstractC1312530k9Q {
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
        this.f.post(new Runnable() { // from class: X.0k9M
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                long commentCount;
                String string;
                AwemeStatistics statistics;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.a, R.id.comment_container);
                TransmitHandler transmitHandler = Utils.LIZ;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, Utils.LIZIZ(this.a.c));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.a, R.id.d_j), Utils.LIZIZ(this.a.c));
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.a, R.id.comment_container), ViewOnTouchListenerC1006003pn.a);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.a, R.id.comment_container).setVisibility(0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.a, R.id.d_j).setVisibility(0);
                C1312430k9G c1312430k9G = this.a;
                Aweme awemeLJ = c1312430k9G.LJ();
                if (awemeLJ != null && (statistics = awemeLJ.getStatistics()) != null) {
                    commentCount = statistics.getCommentCount();
                } else {
                    commentCount = 0;
                }
                Aweme awemeLJ2 = c1312430k9G.LJ();
                FragmentActivity fragmentActivity = c1312430k9G.c;
                if (fragmentActivity != null && fragmentActivity.getString(R.string.__res_0x7f111617) != null) {
                    string = c1312430k9G.c.getString(R.string.__res_0x7f111617);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                } else {
                    string = "评论";
                }
                c1312430k9G.i = Utils.LIZ(awemeLJ2, commentCount, string);
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1312430k9G.a, R.id.d_j)).setText(c1312430k9G.i);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1312430k9G(Fragment fragment, View view) {
        super(fragment, view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.i = "";
    }
}
