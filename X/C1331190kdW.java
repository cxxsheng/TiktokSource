package X;

import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.challenge.model.ChallengeEpisodeVisitedStatus;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kdW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1331190kdW extends C1331170kdU {

    /* renamed from: m, reason: collision with root package name */
    public final ChallengeEpisodeVisitedStatus f3206m;
    public TextView n;
    public TextView o;
    public View p;
    public View q;

    @Override // X.C1331170kdU, X.AbstractC1330370kcC
    public final int LJIILLIIL() {
        return R.layout.__res_0x7f0d0650;
    }

    @Override // X.C1331170kdU, com.ss.android.ugc.aweme.challenge.ui.header.widget.CommonWidget, X.AbstractC1330370kcC, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1331190kdW(MutableLiveData<Unit> listener) {
        super(listener);
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f3206m = new ChallengeEpisodeVisitedStatus();
    }

    @Override // X.C1331170kdU, com.ss.android.ugc.aweme.challenge.ui.header.widget.CommonWidget
    public final void LJIJJ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.n = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.j3r);
        this.o = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qou);
        this.p = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.divide_line);
        this.q = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qm__res_0x7f0a6e6e);
        super.LJIJJ(view);
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x0160  */
    @Override // X.C1331170kdU
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJJLI(final com.ss.android.ugc.aweme.discover.model.Challenge r23) {
        /*
            Method dump skipped, instructions count: 398
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1331190kdW.LJIJJLI(com.ss.android.ugc.aweme.discover.model.Challenge):void");
    }

    public final void LJJII(String str, Integer num, String str2, Challenge challenge) {
        if (str2 != null && str2.length() != 0) {
            if (str != null) {
                this.f3206m.LIZIZ(num, str, str2);
            }
            LJJ(challenge, str2);
        }
    }
}
