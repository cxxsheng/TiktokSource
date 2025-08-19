package X;

import Y.AObjectS159S0100000_21;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import com.ss.android.ugc.aweme.commercialize.egg.impl.quick.search.SearchEggUIModule;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z0Q, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z0Q implements C0YXN {
    public QUIManager LIZ;
    public SearchEggUIModule LIZIZ;
    public C1570610qrg LIZJ;
    public C21547619Eh LIZLLL;
    public C0YYQ LJ;
    public final AObjectS159S0100000_21 LJFF = new AObjectS159S0100000_21(this, 390);

    @Override // X.C0YXN
    public final void show() {
        QLiveData<Boolean> qLiveData;
        C21547619Eh c21547619Eh = this.LIZLLL;
        if (c21547619Eh != null && (qLiveData = c21547619Eh.a) != null) {
            qLiveData.setValue(Boolean.TRUE);
        }
    }

    @Override // X.C0YXN
    public final boolean isShowing() {
        QLiveData<Boolean> qLiveData;
        Boolean value;
        C21547619Eh c21547619Eh = this.LIZLLL;
        if (c21547619Eh != null && (qLiveData = c21547619Eh.a) != null && (value = qLiveData.getValue()) != null) {
            return value.booleanValue();
        }
        return false;
    }

    @Override // X.C0YXN
    public final void close() {
        QLiveData<Boolean> qLiveData;
        C21547619Eh c21547619Eh = this.LIZLLL;
        if (c21547619Eh != null && (qLiveData = c21547619Eh.a) != null) {
            qLiveData.setValue(Boolean.FALSE);
        }
        C1570610qrg c1570610qrg = this.LIZJ;
        if (c1570610qrg != null) {
            AdLogService.LJI().LIZ("result_ad", "close", c1570610qrg.LIZ(), c1570610qrg.f, "", null).LJIIIZ();
        }
    }

    @Override // X.C0YXR
    public final void initialize(Function0<C1570610qrg> modelFactory) {
        QLiveData<Boolean> qLiveData;
        QLiveData<Boolean> qLiveData2;
        QUIManager qUIManager;
        QUIManager qUIManager2;
        Intrinsics.checkNotNullParameter(modelFactory, "modelFactory");
        C1570610qrg c1570610qrgInvoke = modelFactory.invoke();
        if (c1570610qrgInvoke == null) {
            return;
        }
        if (this.LIZ == null) {
            SearchEggUIModule searchEggUIModule = new SearchEggUIModule(c1570610qrgInvoke.c);
            this.LIZIZ = searchEggUIModule;
            this.LIZ = new QUIManager();
            FragmentActivity activity = c1570610qrgInvoke.d.getActivity();
            if (activity != null && (qUIManager2 = this.LIZ) != null) {
                qUIManager2.init(searchEggUIModule, activity);
            }
        }
        this.LIZJ = c1570610qrgInvoke;
        String str = null;
        C1572940qvR.LIZ(new C1572920qvP("result_ad", "data_received", c1570610qrgInvoke.e, c1570610qrgInvoke.f, str, str, "search_ad_egg", 48)).LIZIZ();
        if (this.LIZIZ != null && (qUIManager = this.LIZ) != null) {
            qUIManager.bind(SearchEggUIModule.class, c1570610qrgInvoke);
        }
        C21547619Eh c21547619Eh = null;
        ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(c1570610qrgInvoke.d, null, true);
        if (viewModelProviderLIZ != null) {
            c21547619Eh = (C21547619Eh) viewModelProviderLIZ.get(C21547619Eh.class);
        }
        this.LIZLLL = c21547619Eh;
        if (c21547619Eh != null && (qLiveData2 = c21547619Eh.a) != null) {
            qLiveData2.observe(c1570610qrgInvoke.d, this.LJFF);
        }
        C21547619Eh c21547619Eh2 = this.LIZLLL;
        if (c21547619Eh2 != null && (qLiveData = c21547619Eh2.d) != null) {
            qLiveData.setValue(Boolean.FALSE);
        }
    }
}
