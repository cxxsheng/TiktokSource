package X;

import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.livesdkapi.depend.model.live.Room;

/* renamed from: X.0BAT, reason: invalid class name */
/* loaded from: classes52.dex */
public interface C0BAT {
    void dismiss();

    Room getCurrentRoom();

    int getFragmentStackCount();

    LifecycleOwner getLifecycleOwner();

    void goToFragment(C17K3 c17k3);

    void popTopFragment();

    void setOutsideCancelable(boolean z);
}
