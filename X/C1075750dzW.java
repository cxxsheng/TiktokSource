package X;

import Y.AObjectS162S0100000_24;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dzW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1075750dzW extends C818380Vwn {

    /* renamed from: m, reason: collision with root package name */
    public TextView f2915m;
    public TextView n;
    public TextView o;
    public View p;
    public boolean q;

    public final void V(String str) {
        Aweme aweme = this.j;
        if (aweme == null) {
            return;
        }
        InterfaceC2238708j8<C21629419e5> interfaceC2238708j8 = this.videoItemParams.mOnInternalEventListener;
        C21629419e5 c21629419e5 = new C21629419e5(70, aweme);
        c21629419e5.LJIIL = str;
        interfaceC2238708j8.onInternalEvent(c21629419e5);
    }

    @Override // X.C818380Vwn, X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        QLiveData<Boolean> qLiveData;
        QLiveData<Boolean> qLiveData2;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        FeedItemFragmentVM feedItemFragmentVM = this.e;
        if (feedItemFragmentVM != null && (qLiveData2 = feedItemFragmentVM.b) != null) {
            qLiveData2.observe(fragment, new AObjectS162S0100000_24(this, 7));
        }
        C1655810t56 c1655810t56 = this.f;
        if (c1655810t56 != null && (qLiveData = c1655810t56.N) != null) {
            qLiveData.observe(fragment, new AObjectS162S0100000_24(this, 8));
        }
    }

    @Override // X.C818380Vwn
    public final void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.f2915m = (TextView) getQuery().find(R.id.vz6).viewNullable();
        this.n = (TextView) getQuery().find(R.id.fw7).viewNullable();
        this.o = (TextView) getQuery().find(R.id.j28).viewNullable();
        this.p = getQuery().find(R.id.fww).viewNullable();
    }

    /* JADX WARN: Code restructure failed: missing block: B:79:0x0142, code lost:
    
        if (r0.isShown() != false) goto L87;
     */
    @Override // X.C818380Vwn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void bind(com.ss.android.ugc.aweme.feed.model.VideoItemParams r10) {
        /*
            Method dump skipped, instructions count: 380
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1075750dzW.bind(com.ss.android.ugc.aweme.feed.model.VideoItemParams):void");
    }
}
