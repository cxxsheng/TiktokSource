package X;

import android.app.Activity;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.feed.param.FeedParam;

/* renamed from: X.03kL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public interface InterfaceC972203kL {
    InterfaceC973003kT LIZ();

    InterfaceC986203mb LIZIZ();

    <T extends ViewModel> T LIZJ(Class<T> cls);

    FeedParam LJJIL();

    InterfaceC986403md LJLLLL();

    Activity getActivity();

    void getDataCenter();

    String getEnterFrom();

    String getEventType();

    Fragment getFragment();

    LifecycleOwner getLifecycleOwner();

    Integer getPageType();
}
