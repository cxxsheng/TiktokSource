package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0Ya6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C880750Ya6 implements InterfaceC872300Y3t {
    public final /* synthetic */ Fragment a;
    public final /* synthetic */ C880740Ya5 b;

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
    public final boolean isActive() {
        return this.b.LJIIIZ(this.a).booleanValue();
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

    public C880750Ya6(C880740Ya5 c880740Ya5, Fragment fragment) {
        this.b = c880740Ya5;
        this.a = fragment;
    }
}
