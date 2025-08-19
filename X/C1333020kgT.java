package X;

import Y.ACallableS12S1000000_28;
import Y.AObjectS112S0000000_18;
import Y.AObjectS300S0100000_9;
import android.text.TextUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ability.IAVEffectService;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerListBean;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import kotlinx.coroutines.Job;

/* renamed from: X.0kgT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1333020kgT extends C2244551CmQ<C0G80<NewFaceStickerListBean>, InterfaceC433050Grk> {
    public String a = "";
    public Long b = 0L;
    public String c = "";
    public Job d = null;
    public final IAVEffectService.EffectPlatformLoader e;

    @Override // X.C2244551CmQ
    public final void unBindModel() {
        super.unBindModel();
        Job job = this.d;
        if (job != null) {
            job.cancel((CancellationException) null);
        }
    }

    public final void LJJJJL() {
        if (C10W6.LJIIIZ()) {
            return;
        }
        IExternalService.Companion.asyncSpi().execute(new AObjectS300S0100000_9(this, 2)).onFailure(new AObjectS112S0000000_18(5));
    }

    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onSuccess() {
        T t2;
        K k = this.mView;
        if (k != 0 && (t2 = this.mModel) != 0) {
            ((InterfaceC433050Grk) k).onLoadStickPropDetailSuccess((NewFaceStickerListBean) t2.getData());
            C1338580kpR.LJ().step("prop_page", "sticker_onSuccess");
            C1339010kq8.LJIILIIL(0, System.currentTimeMillis() - this.b.longValue(), "prop_detail_request", this.c, null);
        }
    }

    public C1333020kgT(IAVEffectService.EffectPlatformLoader effectPlatformLoader) {
        this.e = effectPlatformLoader;
        bindModel(new C0G80<NewFaceStickerListBean>() { // from class: X.0kfM
            public final /* synthetic */ boolean a = false;

            @Override // X.C0G80
            public final boolean checkParams(Object... objArr) {
                if (objArr != null && objArr.length == 2) {
                    return true;
                }
                return false;
            }

            @Override // X.C0G80
            public final boolean sendRequest(Object... objArr) {
                if (!super.sendRequest(objArr)) {
                    return false;
                }
                this.b.b = Long.valueOf(System.currentTimeMillis());
                C1333020kgT c1333020kgT = this.b;
                WeakHandler weakHandler = this.mHandler;
                final String str = (String) objArr[0];
                boolean z = this.a;
                c1333020kgT.getClass();
                if (!C10W6.LJIIIZ()) {
                    if (z) {
                        C1008460cEz.LIZIZ().LIZ(weakHandler, new ACallableS12S1000000_28(str, 3), 0);
                        return true;
                    }
                    String str2 = c1333020kgT.a;
                    final String str3 = "general_search";
                    if (!TextUtils.equals(str2, "general_search")) {
                        str3 = "";
                    }
                    C1008460cEz.LIZIZ().LIZ(weakHandler, new Callable() { // from class: X.0kfL
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            return C1338580kpR.LJFF().getStickerDetail(str, str3).get();
                        }
                    }, 0);
                    return true;
                }
                return true;
            }
        });
    }

    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onFailed(Exception exc) {
        K k = this.mView;
        if (k != 0) {
            ((InterfaceC433050Grk) k).onLoadStickPropDetailFail(exc);
            C1339010kq8.LJIILIIL(1, System.currentTimeMillis() - this.b.longValue(), "prop_detail_request", this.c, exc.getMessage());
        }
    }
}
