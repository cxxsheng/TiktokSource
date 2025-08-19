package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.model.SearchStateViewModel;

/* renamed from: X.0Ya1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C880700Ya1 implements InterfaceC872300Y3t {
    public final /* synthetic */ Fragment a;
    public final /* synthetic */ C880680YZz b;

    @Override // X.InterfaceC872300Y3t
    public final /* synthetic */ Object getAdapter() {
        return null;
    }

    @Override // X.InterfaceC872300Y3t
    public final Fragment getContainerFragment() {
        return this.a;
    }

    @Override // X.InterfaceC872300Y3t
    public final Context getContext() {
        Fragment fragment = this.a;
        if (fragment != null) {
            return fragment.getActivity();
        }
        return null;
    }

    @Override // X.InterfaceC872300Y3t
    public final boolean M() {
        Fragment fragment = this.a;
        if (fragment != null && fragment.getLifecycle().getCurrentState().equals(Lifecycle.State.RESUMED) && this.a.getUserVisibleHint()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC872300Y3t
    public final String getIdentifier() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.b.a.LIZ);
        sb.append(hashCode());
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC872300Y3t
    public final boolean isActive() {
        Integer value;
        Fragment fragment = this.a;
        if (fragment == null || fragment.getActivity() == null || !this.a.getUserVisibleHint() || this.a.getActivity() == null || (value = SearchStateViewModel.Yk1(this.a.getActivity()).searchState.getValue()) == null || value.intValue() != 2) {
            return false;
        }
        return true;
    }

    public C880700Ya1(C880680YZz c880680YZz, Fragment fragment) {
        this.b = c880680YZz;
        this.a = fragment;
    }
}
