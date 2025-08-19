package X;

import androidx.fragment.app.Fragment;
import com.bytedance.android.livesdk.drawer.history.LiveHistoryFragment;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0B6d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C286880B6d {
    public final NextLiveData<Boolean> LIZ;
    public final Fragment LIZIZ;

    public C286880B6d(NextLiveData isLoading, LiveHistoryFragment fragment) {
        Intrinsics.checkNotNullParameter(isLoading, "isLoading");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ = isLoading;
        this.LIZIZ = fragment;
    }
}
