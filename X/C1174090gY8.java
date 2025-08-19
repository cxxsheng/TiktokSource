package X;

import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gY8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1174090gY8 {
    public static final <T> void LIZ(MutableLiveData<T> mutableLiveData, T t2) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<this>");
        if (SearchTool.LJIIJ()) {
            mutableLiveData.setValue(t2);
        } else {
            mutableLiveData.postValue(t2);
        }
    }
}
