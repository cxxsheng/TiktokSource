package X;

import androidx.lifecycle.MutableLiveData;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;

/* renamed from: X.15Xu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20579115Xu extends AbstractC623770ORw {
    public InterfaceC533050Koe b;
    public final List<C287040B6t> c;
    public final MutableLiveData<String> d;
    public final MutableLiveData e;
    public final MutableLiveData<List<C287040B6t>> f;
    public final MutableLiveData g;
    public final MutableLiveData<Boolean> h;
    public final MutableLiveData i;
    public final MutableLiveData<Boolean> j;
    public final MutableLiveData k;
    public Job l;

    public C20579115Xu() {
        super(0);
        this.c = new ArrayList();
        MutableLiveData<String> mutableLiveData = new MutableLiveData<>();
        this.d = mutableLiveData;
        this.e = mutableLiveData;
        MutableLiveData<List<C287040B6t>> mutableLiveData2 = new MutableLiveData<>();
        this.f = mutableLiveData2;
        this.g = mutableLiveData2;
        MutableLiveData<Boolean> mutableLiveData3 = new MutableLiveData<>();
        this.h = mutableLiveData3;
        this.i = mutableLiveData3;
        MutableLiveData<Boolean> mutableLiveData4 = new MutableLiveData<>();
        this.j = mutableLiveData4;
        this.k = mutableLiveData4;
    }

    public final void Yk1() {
        C287020B6r c287020B6r;
        Job job = this.l;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        for (C287040B6t c287040B6t : this.c) {
            if ((c287040B6t instanceof C287020B6r) && (c287020B6r = (C287020B6r) c287040B6t) != null) {
                c287020B6r.LIZJ = Intrinsics.areEqual(this.d.getValue(), c287040B6t.LIZ);
            }
        }
        this.f.setValue(this.c);
    }
}
