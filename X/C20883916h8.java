package X;

import Y.AObjectS180S0100000_43;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16h8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20883916h8 implements C07VH {
    public final InterfaceC1413680mmZ a;
    public final InterfaceC20901816k1 b;
    public InterfaceC20912116lg c;
    public InterfaceC20905916kg d;
    public InterfaceC20908616l7 e;
    public final AObjectS180S0100000_43 f;
    public final C20884416hD g;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
        LiveData<List<InterfaceC20899116ja>> liveDataEi;
        MutableLiveData mutableLiveDataRy0;
        InterfaceC20912116lg interfaceC20912116lg = this.c;
        if (interfaceC20912116lg != null && (mutableLiveDataRy0 = interfaceC20912116lg.ry0()) != null) {
            mutableLiveDataRy0.removeObserver(this.g);
        }
        InterfaceC20908616l7 interfaceC20908616l7 = this.e;
        if (interfaceC20908616l7 != null && (liveDataEi = interfaceC20908616l7.ei()) != null) {
            liveDataEi.removeObserver(this.f);
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.16hD] */
    public C20883916h8(InterfaceC1413680mmZ profitCheckService, InterfaceC20901816k1 linkFakeGlobalService) {
        Intrinsics.checkNotNullParameter(profitCheckService, "profitCheckService");
        Intrinsics.checkNotNullParameter(linkFakeGlobalService, "linkFakeGlobalService");
        this.a = profitCheckService;
        this.b = linkFakeGlobalService;
        this.f = new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 93);
        this.g = new Observer() { // from class: X.16hD
            /* JADX WARN: Removed duplicated region for block: B:36:0x00ab  */
            /* JADX WARN: Removed duplicated region for block: B:53:0x00fd  */
            @Override // androidx.lifecycle.Observer
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onChanged(java.lang.Object r14) {
                /*
                    Method dump skipped, instructions count: 298
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C20884416hD.onChanged(java.lang.Object):void");
            }
        };
    }
}
