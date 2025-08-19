package X;

import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nsU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1455790nsU {
    public final MutableLiveData<Integer> LIZ;
    public final Observer<Integer> LIZIZ;

    public C1455790nsU(MutableLiveData<Integer> liveData, Observer<Integer> observer) {
        Intrinsics.checkNotNullParameter(liveData, "liveData");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.LIZ = liveData;
        this.LIZIZ = observer;
    }
}
