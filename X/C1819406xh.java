package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.livesdkapi.replay.paid.ReplayUpdatePaidData;
import com.bytedance.ies.sdk.widgets.NextLiveData;

/* renamed from: X.06xh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1819406xh {
    public final MutableLiveData<Boolean> LIZ;
    public final NextLiveData<Boolean> LIZIZ;
    public final MutableLiveData<Boolean> LIZJ;
    public final MutableLiveData<Boolean> LIZLLL;
    public final MutableLiveData<Boolean> LJ;
    public final MutableLiveData<ReplayUpdatePaidData> LJFF;

    public C1819406xh() {
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
        Boolean bool = Boolean.FALSE;
        mutableLiveData.setValue(bool);
        this.LIZ = mutableLiveData;
        NextLiveData<Boolean> nextLiveData = new NextLiveData<>();
        nextLiveData.setValue(bool);
        this.LIZIZ = nextLiveData;
        MutableLiveData<Boolean> mutableLiveData2 = new MutableLiveData<>();
        mutableLiveData2.setValue(bool);
        this.LIZJ = mutableLiveData2;
        MutableLiveData<Boolean> mutableLiveData3 = new MutableLiveData<>();
        mutableLiveData3.setValue(bool);
        this.LIZLLL = mutableLiveData3;
        MutableLiveData<Boolean> mutableLiveData4 = new MutableLiveData<>();
        mutableLiveData4.setValue(Boolean.TRUE);
        this.LJ = mutableLiveData4;
        MutableLiveData<ReplayUpdatePaidData> mutableLiveData5 = new MutableLiveData<>();
        mutableLiveData5.setValue(null);
        this.LJFF = mutableLiveData5;
    }
}
