package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.196j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C215270196j extends AbstractC215261196a {
    public FeedItemFragmentVM f;

    @Override // X.AbstractC215261196a
    public final void LJFF() {
        QLiveData<Boolean> qLiveData;
        FeedItemFragmentVM feedItemFragmentVM = this.f;
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.b7) != null) {
            qLiveData.setValue(Boolean.TRUE);
        }
    }

    @Override // X.AbstractC215261196a
    public final void LIZJ() {
        Fragment fragment = this.a.getFragment();
        if (fragment == null) {
            return;
        }
        FeedItemFragmentVM feedItemFragmentVM = null;
        ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true);
        if (viewModelProviderLIZ != null) {
            feedItemFragmentVM = (FeedItemFragmentVM) viewModelProviderLIZ.get(FeedItemFragmentVM.class);
        }
        this.f = feedItemFragmentVM;
    }

    @Override // X.AbstractC215261196a
    public final void LJIIIIZZ(InterfaceC951730alU interfaceC951730alU) {
        this.a.LJIIIIZZ(0, null).postDelayed(new Runnable() { // from class: X.196q
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                QLiveData<Boolean> qLiveData;
                FeedItemFragmentVM feedItemFragmentVM = this.a.f;
                if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.b7) != null) {
                    qLiveData.setValue(Boolean.FALSE);
                }
            }
        }, 300L);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C215270196j(C146D provider, C196U buttonData, InterfaceC215275196o nativeButtonComponentView) {
        super(provider, buttonData, nativeButtonComponentView);
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(buttonData, "buttonData");
        Intrinsics.checkNotNullParameter(nativeButtonComponentView, "nativeButtonComponentView");
    }
}
