package X;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentCameraActivityViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mXY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1404370mXY extends ViewModel implements IMomentCameraActivityViewModel {
    public static final /* synthetic */ int b = 0;
    public final MutableLiveData<Boolean> a = new MutableLiveData<>();

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentCameraActivityViewModel
    public final LiveData getCameraDisableLiveData() {
        return this.a;
    }

    public final boolean Yk1() {
        return Intrinsics.areEqual(this.a.getValue(), Boolean.TRUE);
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentCameraActivityViewModel
    public final void disableCamera(boolean z, boolean z2) {
        if (z2) {
            this.a.postValue(Boolean.valueOf(z));
        } else {
            this.a.setValue(Boolean.valueOf(z));
        }
    }
}
