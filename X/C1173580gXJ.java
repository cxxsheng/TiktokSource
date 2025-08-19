package X;

import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gXJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1173580gXJ {
    public static final void LIZ(NextLiveData nextLiveData, Object obj) {
        Intrinsics.checkNotNullParameter(nextLiveData, "<this>");
        if (SearchTool.LJIIJ()) {
            nextLiveData.setValue(obj);
        } else {
            nextLiveData.postValue(obj);
        }
    }

    public static final void LIZIZ(NextLiveData nextLiveData, LifecycleOwner lifecycleOwner, Observer observer) {
        Intrinsics.checkNotNullParameter(nextLiveData, "<this>");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        nextLiveData.observe(lifecycleOwner, observer, true);
    }
}
