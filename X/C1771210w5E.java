package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.services.camera.MomentShootContext;
import com.ss.android.ugc.closefriends.camera.shoot.CloseFriendsCameraController;
import com.ss.android.ugc.closefriends.camera.shoot.MomentShootEventCenter;
import io.reactivex.disposables.CompositeDisposable;

/* renamed from: X.0w5E, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1771210w5E extends ViewModel {
    public static final /* synthetic */ int f = 0;
    public CloseFriendsCameraController c;
    public final MomentShootContext a = new MomentShootContext();
    public final MomentShootEventCenter b = new MomentShootEventCenter();
    public final CompositeDisposable d = new CompositeDisposable();
    public final MutableLiveData<Boolean> e = new MutableLiveData<>();

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.b.LIZIZ.clear();
        this.d.clear();
    }
}
