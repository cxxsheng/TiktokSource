package X;

import Y.ARunnableS165S0200000_33;
import android.os.SystemClock;
import com.ss.android.ugc.aweme.ab.ViewPagerOnPageSelectedOpt;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import java.util.ArrayDeque;

/* renamed from: X.0ti9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public class C1680020ti9<T> extends QArchLiveData<T> {
    public final C1680030tiA g;

    public C1680020ti9(C1680030tiA c1680030tiA) {
        this.g = c1680030tiA;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData, androidx.lifecycle.MutableLiveData, androidx.lifecycle.LiveData
    public final void setValue(T t2) {
        this.g.getClass();
        ViewPagerOnPageSelectedOpt.LIZ.getClass();
        if (((Boolean) ViewPagerOnPageSelectedOpt.LJII.getValue()).booleanValue() && (!((ArrayDeque) r1.LIZIZ).isEmpty())) {
            C1680030tiA c1680030tiA = this.g;
            RunnableC1358590lLi runnableC1358590lLi = new RunnableC1358590lLi(new ARunnableS165S0200000_33(this, t2, 10), t2);
            c1680030tiA.getClass();
            runnableC1358590lLi.c = SystemClock.elapsedRealtime();
            if (!((ArrayDeque) c1680030tiA.LIZIZ).isEmpty()) {
            }
            ((ArrayDeque) c1680030tiA.LIZIZ).add(runnableC1358590lLi);
            return;
        }
        super.setValue(t2);
    }
}
