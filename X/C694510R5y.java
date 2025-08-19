package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.ThreadUtility;

/* renamed from: X.0R5y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public class C694510R5y<T> extends C705340Rer<T> {
    public void LJFF(T t2) {
        MutableLiveData<T> mutableLiveData = this.LIZ;
        if (mutableLiveData != null) {
            mutableLiveData.postValue(t2);
        }
    }

    public void LJI(T t2) {
        ThreadUtility.LIZ();
        MutableLiveData<T> mutableLiveData = this.LIZ;
        if (mutableLiveData != null) {
            mutableLiveData.setValue(t2);
        }
    }
}
