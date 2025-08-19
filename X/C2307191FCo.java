package X;

import Y.AObserverS276S0100000_50;
import android.text.TextUtils;
import android.util.SparseArray;
import android.widget.EditText;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.functions.Function1;

/* renamed from: X.1FCo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2307191FCo {
    public final SparseArray<C2307091FCe> LIZ;
    public final InterfaceC700130RRo LIZIZ;
    public C2307141FCj LIZJ;
    public C2307141FCj LIZLLL;
    public final Function1<Effect, Boolean> LJ;

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ(C2307141FCj c2307141FCj) {
        C1457905gU c1457905gU;
        boolean zLJIILIIL;
        C1457905gU c1457905gU2;
        EditText editText;
        C2307091FCe c2307091FCe = this.LIZ.get(c2307141FCj.LIZJ);
        int i = c2307141FCj.LIZ;
        if (i == 32) {
            Function1<Effect, Boolean> function1 = this.LJ;
            if (function1 != null) {
                zLJIILIIL = function1.invoke(this.LIZIZ.stickerChanges().LJIJJ().getValue()).booleanValue();
            } else {
                zLJIILIIL = C0RQX.LJIILIIL((Effect) this.LIZIZ.stickerChanges().LJIJJ().getValue());
            }
            if (!zLJIILIIL || c2307091FCe == null) {
                return;
            }
            c2307091FCe.LIZLLL = this.LIZJ;
            c2307091FCe.LIZLLL(c2307141FCj.LIZIZ, c2307141FCj.LIZLLL);
            c2307091FCe.LJI = true;
            C1457905gU c1457905gU3 = c2307091FCe.LIZ;
            if (c1457905gU3 != null && (editText = c1457905gU3.a) != null && c1457905gU3.e != null) {
                editText.requestFocus();
                c1457905gU3.e.showSoftInput(c1457905gU3.a, 0);
            }
            String str = c2307141FCj.LIZLLL;
            int i2 = c2307141FCj.LIZIZ;
            if (!TextUtils.isEmpty(str) && (c1457905gU2 = c2307091FCe.LIZ) != null) {
                if (i2 == 0) {
                    c1457905gU2.setText(str);
                    return;
                } else {
                    c1457905gU2.setHintText(str);
                    return;
                }
            }
            return;
        }
        if (i == 33 && (c1457905gU = c2307091FCe.LIZ) != null) {
            c1457905gU.LIZ();
        }
    }

    public C2307191FCo(InterfaceC700130RRo interfaceC700130RRo, ObjectContainer objectContainer, SparseArray sparseArray, FragmentActivity fragmentActivity, Function1 function1) {
        this.LIZIZ = interfaceC700130RRo;
        if (fragmentActivity == null) {
            return;
        }
        this.LIZ = sparseArray;
        this.LJ = function1;
        LifecycleOwner lifecycleOwnerLJ = C0R66.LJ(objectContainer, fragmentActivity, false);
        C699440ROx c699440ROx = (C699440ROx) C0R63.LIZJ(objectContainer, fragmentActivity).get(C699440ROx.class);
        if (c699440ROx.a == null) {
            c699440ROx.a = new MutableLiveData<>();
        }
        c699440ROx.a.observe(lifecycleOwnerLJ, new AObserverS276S0100000_50(this, 6));
        if (c699440ROx.b == null) {
            c699440ROx.b = new MutableLiveData<>();
        }
        c699440ROx.b.observe(lifecycleOwnerLJ, new AObserverS276S0100000_50(this, 7));
    }
}
