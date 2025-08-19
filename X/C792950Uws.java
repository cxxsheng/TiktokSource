package X;

import android.os.Build;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Uws, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C792950Uws {
    public static final <K, V> V LIZ(Map<K, V> map, K k, V v) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        if (Build.VERSION.SDK_INT >= 24) {
            return map.getOrDefault(k, v);
        }
        V v2 = map.get(k);
        if (v2 == null) {
            return v;
        }
        return v2;
    }

    public static final <T> void LIZIZ(QLiveData<T> qLiveData, LifecycleOwner lifecycleOwner, InterfaceC818090VwK interfaceC818090VwK, Observer<T> observer) {
        boolean z;
        Intrinsics.checkNotNullParameter(qLiveData, "<this>");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (qLiveData.getValue() != null && interfaceC818090VwK != null) {
            z = true;
        } else {
            z = false;
        }
        qLiveData.observe(lifecycleOwner, observer, z);
    }
}
