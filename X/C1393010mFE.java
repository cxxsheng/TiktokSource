package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.dependence.beauty.utils.SafeMutableLiveData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mFE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1393010mFE {
    public static final void LIZ(SafeMutableLiveData safeMutableLiveData, Object obj) {
        Intrinsics.checkNotNullParameter(safeMutableLiveData, "<this>");
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            safeMutableLiveData.setValue(obj);
        } else {
            safeMutableLiveData.postValue(obj);
        }
    }
}
