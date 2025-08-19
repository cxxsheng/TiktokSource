package X;

import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;

/* renamed from: X.174x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC210136174x {
    void dismiss();

    IRoom getCurrentRoom();

    int getFragmentStackCount();

    LifecycleOwner getLifecycleOwner();

    void goToFragment(AnonymousClass1754 anonymousClass1754);

    void popTopFragment();

    void setOutsideCancelable(boolean z);

    void updateTitleContainerHeight();
}
