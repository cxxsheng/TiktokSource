package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionPanelParams;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jqL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1300700jqL extends ViewModel {
    public final MutableLiveData<Integer> a;
    public final CompositeDisposable b;

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        this.b.dispose();
    }

    public C1300700jqL(PermissionPanelParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.a = new MutableLiveData<>();
        this.b = new CompositeDisposable();
    }

    public final void Yk1(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("selectedPermission-");
        sb.append(i);
        C23568095f.LIZ("PanelVM", StringBuilderCache.release(sb));
        this.a.setValue(Integer.valueOf(i));
    }
}
