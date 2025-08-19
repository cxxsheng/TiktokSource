package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.detail.presenter.IBatchDetailView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;

/* renamed from: X.1Ddj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public interface InterfaceC2264641Ddj extends C0XH9<Aweme>, InterfaceC1023630cdS<Aweme>, InterfaceC2264711Ddq, IBatchDetailView, C0Z31 {
    boolean E71(C0LO6 c0lo6);

    boolean R8(int i, Aweme aweme);

    void back();

    boolean gA(int i, List list);

    Fragment getFragment();

    LifecycleOwner getLifecycleOwner();

    boolean hP(int i, List list);

    boolean lV0();
}
