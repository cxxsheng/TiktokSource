package X;

import Y.AObjectS75S0200000_19;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.challenge.ui.header.widget.CommonWidget;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VvV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public class C817580VvV extends CommonWidget {
    public final MutableLiveData<Unit> l;

    /* renamed from: m, reason: collision with root package name */
    public Challenge f2354m;

    @Override // X.AbstractC1330370kcC
    public int LJIILLIIL() {
        return R.layout.__res_0x7f0d0656;
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.header.widget.CommonWidget, X.AbstractC1330370kcC, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C817580VvV(MutableLiveData<Unit> listener) {
        super(0);
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.l = listener;
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.header.widget.CommonWidget
    public void LJIJJ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        LJIJI().j.observe(getLifecycleOwner(), new AObjectS75S0200000_19(this, view, 0));
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x014e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LJIJJLI(com.ss.android.ugc.aweme.discover.model.Challenge r12) {
        /*
            Method dump skipped, instructions count: 372
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C817580VvV.LJIJJLI(com.ss.android.ugc.aweme.discover.model.Challenge):void");
    }
}
