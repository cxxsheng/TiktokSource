package X;

import androidx.collection.RenamedArrayMap;
import com.bytedance.android.ec.host.api.log.IECHostLogService;
import com.bytedance.android.ec.sdk.helper.ECEventService;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0E2o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public abstract class AbstractC362390E2o extends QViewModel implements InterfaceC362410E2q {
    public final InterfaceC362410E2q a;

    public AbstractC362390E2o() {
        this(0);
    }

    @Override // X.InterfaceC362410E2q
    public final void LJLLILLLL() {
        this.a.LJLLILLLL();
    }

    @Override // X.InterfaceC362410E2q
    public final Disposable add(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        return this.a.add(disposable);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        LJLLILLLL();
    }

    public AbstractC362390E2o(int i) {
        final C0DV5 c0dv5 = new C0DV5();
        new Object(c0dv5) { // from class: X.0E2r
            public final IECHostLogService LIZ;
            public final InterfaceC362410E2q LIZIZ;

            {
                ECEventService hostLogService = ECEventService.INSTANCE;
                Intrinsics.checkNotNullParameter(hostLogService, "hostLogService");
                Intrinsics.checkNotNullParameter(c0dv5, "disposableContext");
                this.LIZ = hostLogService;
                this.LIZIZ = c0dv5;
                RenamedArrayMap renamedArrayMap = new RenamedArrayMap();
                renamedArrayMap.put("data_type", Intrinsics.areEqual("commerce_data", "null") ? "" : "commerce_data");
                renamedArrayMap.put("EVENT_ORIGIN_FEATURE", Intrinsics.areEqual("TEMAI", "null") ? "" : "TEMAI");
            }
        };
        this.a = c0dv5;
    }
}
