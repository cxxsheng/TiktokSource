package X;

import android.util.SparseArray;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import java.util.PriorityQueue;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nsT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public class C1455780nsT extends ViewModel {
    public int a = -1;
    public final PriorityQueue<Integer> b = new PriorityQueue<>();
    public final SparseArray<C1455790nsU> c = new SparseArray<>();
    public C1455790nsU d;
    public boolean e;

    public final void Zk1() {
        if (this.a != -1) {
            this.a = -1;
            bl1();
        }
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        this.b.clear();
        this.c.clear();
        this.e = false;
        this.a = -1;
    }

    public final void bl1() {
        int iIntValue;
        Integer numPoll = this.b.poll();
        if (numPoll != null) {
            iIntValue = numPoll.intValue();
        } else {
            iIntValue = -1;
        }
        C1455790nsU c1455790nsU = this.d;
        if (c1455790nsU != null) {
            c1455790nsU.LIZ.removeObserver(c1455790nsU.LIZIZ);
        }
        if (iIntValue != -1) {
            C1455790nsU c1455790nsU2 = this.c.get(iIntValue);
            this.d = c1455790nsU2;
            if (c1455790nsU2 == null) {
                this.a = -1;
                bl1();
                return;
            } else if (c1455790nsU2.LIZ.hasObservers()) {
                this.c.remove(iIntValue);
                this.a = iIntValue;
                c1455790nsU2.LIZ.setValue(Integer.valueOf(iIntValue));
                return;
            } else {
                this.c.remove(iIntValue);
                this.a = -1;
                bl1();
                return;
            }
        }
        this.e = false;
    }

    public final void al1(int i) {
        if (i != -1) {
            this.b.remove(Integer.valueOf(i));
            this.c.remove(i);
            if (i == this.a) {
                bl1();
            }
        }
    }

    public final void Yk1(int i, LifecycleOwner lifecycleOwner, Observer<Integer> task) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(task, "task");
        if (i == -1 || this.b.contains(Integer.valueOf(i))) {
            return;
        }
        MutableLiveData mutableLiveData = new MutableLiveData();
        mutableLiveData.observe(lifecycleOwner, task);
        this.c.append(i, new C1455790nsU(mutableLiveData, task));
        this.b.add(Integer.valueOf(i));
        if (!this.e) {
            this.e = true;
            bl1();
        }
    }
}
