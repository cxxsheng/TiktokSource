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

/* renamed from: X.0k9O, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1312510k9O extends AbstractC1312530k9Q {
    public long i;
    public String j;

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
        String string;
        this.f.post(new Runnable() { // from class: X.0k9N
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.a, R.id.f6f);
                TransmitHandler transmitHandler = Utils.LIZ;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, Utils.LIZIZ(this.a.c));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.a, R.id.f6g), Utils.LIZIZ(this.a.c));
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.a, R.id.f6f), ViewOnTouchListenerC1006003pn.a);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.a, R.id.f6f).setVisibility(0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.a, R.id.f6g).setVisibility(0);
            }
        });
        long diggCount = 0;
        if (LJ().getStatistics() == null) {
            this.i = 0L;
        } else {
            AwemeStatistics statistics = LJ().getStatistics();
            if (statistics != null) {
                diggCount = statistics.getDiggCount();
            }
            this.i = diggCount;
        }
        TransmitHandler transmitHandler = Utils.LIZ;
        long j = this.i;
        Aweme awemeLJ = LJ();
        FragmentActivity fragmentActivity = this.c;
        if (fragmentActivity != null && fragmentActivity.getString(R.string.__res_0x7f112493) != null) {
            string = this.c.getString(R.string.__res_0x7f112493);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        } else {
            string = "点赞";
        }
        this.j = Utils.LIZ(awemeLJ, j, string);
        this.f.post(new Runnable() { // from class: X.0k9P
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.a, R.id.f6g)).setText(this.a.j);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1312510k9O(Fragment fragment, View view) {
        super(fragment, view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.j = "";
    }
}
