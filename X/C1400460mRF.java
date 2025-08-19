package X;

import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.im.service.model.IMUser;

/* renamed from: X.0mRF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1400460mRF extends MutableLiveData<IMUser> {
    public IMUser a;

    public C1400460mRF() {
        super(null);
    }

    @Override // androidx.lifecycle.LiveData
    public final Object getValue() {
        IMUser iMUser = this.a;
        if (iMUser == null) {
            return super.getValue();
        }
        return iMUser;
    }

    @Override // androidx.lifecycle.MutableLiveData, androidx.lifecycle.LiveData
    public final void postValue(Object obj) {
        IMUser iMUser = (IMUser) obj;
        this.a = iMUser;
        super.postValue(iMUser);
    }
}
