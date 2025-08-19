package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController;

/* renamed from: X.0ZQG, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZQG implements ILivePlayerExtraRenderController.EventHub {
    public final MutableLiveData<Integer> LIZ;
    public final MutableLiveData<Boolean> LIZIZ;
    public final MutableLiveData<Boolean> LIZJ;
    public final MutableLiveData<Boolean> LIZLLL;
    public final C907040ZbP<C0ZQF> LJ;
    public final MutableLiveData<Integer> LJFF;

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController.EventHub
    public final MutableLiveData<Boolean> LIZ() {
        return this.LIZLLL;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController.EventHub
    public final MutableLiveData<Boolean> LIZIZ() {
        return this.LIZJ;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController.EventHub
    public final C907040ZbP LIZJ() {
        return this.LJ;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController.EventHub
    public final MutableLiveData<Integer> LIZLLL() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController.EventHub
    public final MutableLiveData<Boolean> LJ() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController.EventHub
    public final MutableLiveData<Integer> getExtraViewBottom() {
        return this.LJFF;
    }

    public C0ZQG() {
        MutableLiveData<Integer> mutableLiveData = new MutableLiveData<>();
        mutableLiveData.setValue(0);
        this.LIZ = mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2 = new MutableLiveData<>();
        Boolean bool = Boolean.FALSE;
        mutableLiveData2.setValue(bool);
        this.LIZIZ = mutableLiveData2;
        MutableLiveData<Boolean> mutableLiveData3 = new MutableLiveData<>();
        mutableLiveData3.setValue(bool);
        this.LIZJ = mutableLiveData3;
        MutableLiveData<Boolean> mutableLiveData4 = new MutableLiveData<>();
        mutableLiveData4.setValue(bool);
        this.LIZLLL = mutableLiveData4;
        C907040ZbP<C0ZQF> c907040ZbP = new C907040ZbP<>();
        c907040ZbP.setValue(new C0ZQF());
        this.LJ = c907040ZbP;
        MutableLiveData<Integer> mutableLiveData5 = new MutableLiveData<>();
        mutableLiveData5.setValue(0);
        this.LJFF = mutableLiveData5;
    }
}
