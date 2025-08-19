package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import java.util.HashMap;

/* renamed from: X.10VT, reason: invalid class name */
/* loaded from: classes33.dex */
public interface C10VT {
    String getEnterFrom();

    HashMap<String, String> getExtra();

    LifecycleOwner getLifeCycleOwner();

    FragmentActivity getWindowContext();

    Fragment getWindowPartentFragment();

    boolean isProfileCancelFollowDialogFragment();

    void onClickCallBack();
}
