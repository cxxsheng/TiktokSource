package X;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;

/* renamed from: X.0Asl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C280800Asl {
    public static void LIZ(MutableLiveData mutableLiveData, boolean z, LifecycleOwner lifecycleOwner, Observer observer) {
        if (z) {
            if (mutableLiveData instanceof NextLiveData) {
                ((NextLiveData) mutableLiveData).observe(lifecycleOwner, observer, true);
                return;
            } else {
                mutableLiveData.observe(lifecycleOwner, observer);
                return;
            }
        }
        mutableLiveData.observe(lifecycleOwner, observer);
    }
}
