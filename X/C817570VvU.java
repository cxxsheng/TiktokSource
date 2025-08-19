package X;

import Y.ACListenerS32S0200000_19;
import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.ugc.aweme.SeriesStructV2;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VvU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C817570VvU extends C817580VvV {
    public TextView n;
    public View o;
    public boolean p;

    @Override // X.C817580VvV, X.AbstractC1330370kcC
    public final int LJIILLIIL() {
        return R.layout.__res_0x7f0d0657;
    }

    @Override // X.C817580VvV, com.ss.android.ugc.aweme.challenge.ui.header.widget.CommonWidget, X.AbstractC1330370kcC, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C817570VvU(MutableLiveData<Unit> listener) {
        super(listener);
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.p = true;
    }

    @Override // X.C817580VvV, com.ss.android.ugc.aweme.challenge.ui.header.widget.CommonWidget
    public final void LJIJJ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.n = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.j3r);
        this.o = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.th5);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.r2f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qou);
        super.LJIJJ(view);
    }

    @Override // X.C817580VvV
    public final void LJIJJLI(Challenge challenge) throws Resources.NotFoundException {
        String string;
        Intrinsics.checkNotNullParameter(challenge, "challenge");
        super.LJIJJLI(challenge);
        this.f2354m = challenge;
        SeriesStructV2 seriesStructV2 = challenge.relatedSeriesSource;
        if (seriesStructV2 != null) {
            TextView textView = this.n;
            if (textView != null) {
                Long l = seriesStructV2.watchedEpisode;
                if (l != null && l.longValue() > 0) {
                    this.p = false;
                    string = this.a.getResources().getString(R.string.__res_0x7f1110a5);
                } else {
                    string = this.a.getResources().getString(R.string.__res_0x7f1110a2);
                }
                textView.setText(string);
            }
            View view = this.o;
            if (view != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS32S0200000_19(this, seriesStructV2, 21));
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id.c_n_res_0x7f0a19c9).setVisibility(8);
        }
    }
}
