package com.bytedance.android.live.soloktv.tuningpanel.manager;

import X.C1627510sLS;
import X.C183P;
import X.InterfaceC650530PWu;
import X.InterfaceC651310PZu;
import Y.AActionS579S0100000_15;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.JvmStatic;

/* loaded from: classes8.dex */
public final class SoloKtvTuningDataContext extends C1627510sLS {
    public static final /* synthetic */ int e = 0;
    public InterfaceC650530PWu b;
    public InterfaceC651310PZu c;
    public final CompositeDisposable d;

    public static final class Companion {
        @JvmStatic
        public static SoloKtvTuningDataContext LIZ() {
            C1627510sLS c1627510sLSLJFF = C183P.LJFF(SoloKtvTuningDataContext$Companion$getDataContext$1.INSTANCE);
            if (c1627510sLSLJFF instanceof SoloKtvTuningDataContext) {
                return (SoloKtvTuningDataContext) c1627510sLSLJFF;
            }
            return null;
        }
    }

    public SoloKtvTuningDataContext() throws Throwable {
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.d = compositeDisposable;
        Disposable disposableSubscribe = Yk1().subscribe(new AActionS579S0100000_15(this, 4));
        if (disposableSubscribe != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, compositeDisposable);
        }
    }
}
