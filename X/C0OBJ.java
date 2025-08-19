package X;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OBJ, reason: invalid class name */
/* loaded from: classes7.dex */
public abstract class C0OBJ extends QFragmentPresenter implements ByteXGenericLifecycleObserver {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0OBJ(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }
}
