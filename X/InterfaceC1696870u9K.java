package X;

import X.C554370Lhw;
import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel;

/* renamed from: X.0u9K, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public interface InterfaceC1696870u9K<T, K extends C554370Lhw<T>, VM extends BaseDataFlowViewModel<T, K>> {
    Aweme getCurrentAwemePlaying();

    FragmentActivity getPocketActivity();

    InterfaceC1696780u9B<T, K, VM> getPocketComponent();

    Context getPocketContext();

    Fragment getPocketFragment();

    String getPocketLabel();

    VM getViewModel();
}
