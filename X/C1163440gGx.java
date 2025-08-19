package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.search.halfscreen.ViewStatus;

/* renamed from: X.0gGx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1163440gGx extends ViewModel {
    public final MutableLiveData<ViewStatus> a = new MutableLiveData<>(ViewStatus.COLLAPSED);

    public final ViewStatus Yk1() {
        return this.a.getValue();
    }
}
