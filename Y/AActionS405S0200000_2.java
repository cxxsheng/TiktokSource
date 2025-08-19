package Y;

import android.app.Activity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.functions.Action;
import kotlin.jvm.internal.Ref;

/* loaded from: classes23.dex */
public class AActionS405S0200000_2 implements Action {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // io.reactivex.functions.Action
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
        }
    }

    public static final void run$0(AActionS405S0200000_2 aActionS405S0200000_2) {
        MutableLiveData mutableLiveData = (MutableLiveData) aActionS405S0200000_2.l0;
        if (mutableLiveData != null) {
            mutableLiveData.removeObserver((Observer) aActionS405S0200000_2.l1);
        }
    }

    public static final void run$1(AActionS405S0200000_2 aActionS405S0200000_2) {
        MutableLiveData mutableLiveData = (MutableLiveData) aActionS405S0200000_2.l0;
        if (mutableLiveData != null) {
            mutableLiveData.removeObserver((Observer) aActionS405S0200000_2.l1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void run$2(AActionS405S0200000_2 aActionS405S0200000_2) {
        Fragment fragment = (Fragment) ((Ref.ObjectRef) aActionS405S0200000_2.l0).element;
        if (fragment != null) {
            FragmentTransaction fragmentTransactionBeginTransaction = ((FragmentActivity) ((Activity) aActionS405S0200000_2.l1)).getSupportFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.remove(fragment);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
    }

    public AActionS405S0200000_2(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
