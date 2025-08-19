package X;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.CKBeautyContextImpl;
import com.ss.android.ugc.aweme.DefaultBeautyDataApiImpl;
import com.ss.android.ugc.aweme.DefaultBeautyDataApiImpl$fetchData$fetchCallback$1;
import com.ss.android.ugc.aweme.business.CKBeautyBusinessManagerImpl;
import com.ss.android.ugc.aweme.util.CKBeautyLog;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RKk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C698270RKk extends DefaultBeautyDataApiImpl {
    public final InterfaceC698290RKm LJIIJJI;
    public final MutableLiveData<C0QNS> LJIIL;
    public final MutableLiveData LJIILIIL;

    @Override // com.ss.android.ugc.aweme.DefaultBeautyDataApiImpl, X.C0RF7
    public final LiveData<C0QNS> Fg() {
        return this.LJIILIIL;
    }

    @Override // com.ss.android.ugc.aweme.DefaultBeautyDataApiImpl
    public final void LIZIZ(final DefaultBeautyDataApiImpl$fetchData$fetchCallback$1 fetchCallback) {
        Intrinsics.checkNotNullParameter(fetchCallback, "fetchCallback");
        CKBeautyLog.LIZ("PreFetchBeautyData# realFetchData trigger");
        InterfaceC698290RKm interfaceC698290RKm = this.LJIIJJI;
        if (interfaceC698290RKm != null) {
            interfaceC698290RKm.LIZIZ(new InterfaceC698250RKi() { // from class: X.0RKj
                @Override // X.InterfaceC698250RKi
                public final void LIZIZ(Map<String, String> map) {
                    Intrinsics.checkNotNullParameter(map, "map");
                    C698270RKk c698270RKk = this.LIZ;
                    c698270RKk.getClass();
                    c698270RKk.LJIIIIZZ.postValue(map);
                }

                @Override // X.InterfaceC698250RKi
                public final void LIZ(C698360RKt data) {
                    Intrinsics.checkNotNullParameter(data, "data");
                    this.LIZ.LJIIL.setValue(new C0QNS(System.currentTimeMillis(), true, "FETCH_SUCCESS"));
                    InterfaceC1392410mEG interfaceC1392410mEG = CKBeautyLog.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("PreFetchBeautyData# realFetchData onSuccess: size=");
                    sb.append(data.LIZ.size());
                    CKBeautyLog.LIZ(StringBuilderCache.release(sb));
                    fetchCallback.LIZ(data);
                }

                @Override // X.InterfaceC698250RKi
                public final void onError(String msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    InterfaceC1392410mEG interfaceC1392410mEG = CKBeautyLog.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("PreFetchBeautyData# realFetchData onError: msg:");
                    sb.append(msg);
                    CKBeautyLog.LIZIZ(StringBuilderCache.release(sb));
                    this.LIZ.LJIIL.setValue(new C0QNS(System.currentTimeMillis(), false, msg));
                    this.LIZ.LIZJ.LIZIZ(fetchCallback);
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C698270RKk(CKBeautyContextImpl beautyContext, CKBeautyBusinessManagerImpl businessManager, InterfaceC698290RKm fetcher, InterfaceC698290RKm interfaceC698290RKm, C0RFG lifeCycleOwner, boolean z) {
        super(beautyContext, businessManager, fetcher, lifeCycleOwner, z, 32);
        Intrinsics.checkNotNullParameter(beautyContext, "beautyContext");
        Intrinsics.checkNotNullParameter(businessManager, "businessManager");
        Intrinsics.checkNotNullParameter(fetcher, "fetcher");
        Intrinsics.checkNotNullParameter(lifeCycleOwner, "lifeCycleOwner");
        this.LJIIJJI = interfaceC698290RKm;
        MutableLiveData<C0QNS> mutableLiveData = new MutableLiveData<>();
        this.LJIIL = mutableLiveData;
        this.LJIILIIL = mutableLiveData;
    }
}
