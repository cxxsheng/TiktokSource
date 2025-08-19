package X;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.ss.android.ugc.aweme.effect.EffectModel;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0Svn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC741320Svn<VH extends RecyclerView.ViewHolder> extends RecyclerView.Adapter<VH> {
    public final InterfaceC741310Svm a;
    public final List<EffectModel> b = new ArrayList();
    public final List<Integer> c = new ArrayList();

    public final int LLLLIL(int i) {
        return ((Number) ((ArrayList) this.c).get(i)).intValue();
    }

    public AbstractC741320Svn(InterfaceC741310Svm interfaceC741310Svm) {
        this.a = interfaceC741310Svm;
    }

    public final void LLLLL(List<? extends EffectModel> list) {
        InterfaceC741310Svm interfaceC741310Svm;
        int i;
        if (list == null) {
            return;
        }
        ((ArrayList) this.b).clear();
        ((ArrayList) this.b).addAll(list);
        ((ArrayList) this.c).clear();
        Iterator it = ((ArrayList) this.b).iterator();
        while (it.hasNext()) {
            EffectModel effectModel = (EffectModel) it.next();
            if (FileUtils.LIZJ(effectModel.resDir)) {
                i = 16;
            } else {
                InterfaceC741310Svm interfaceC741310Svm2 = this.a;
                if ((interfaceC741310Svm2 != null && interfaceC741310Svm2.LJFF(effectModel)) || ((interfaceC741310Svm = this.a) != null && interfaceC741310Svm.LIZLLL(effectModel))) {
                    i = 8;
                } else {
                    i = 2;
                }
            }
            ((ArrayList) this.c).add(Integer.valueOf(i));
        }
        notifyDataSetChanged();
    }

    public final void LLLLJI(int i, int i2) {
        if (((ArrayList) this.c).size() <= i || ((Number) ((ArrayList) this.c).get(i)).intValue() == i2) {
            return;
        }
        ((ArrayList) this.c).set(i, Integer.valueOf(i2));
        notifyItemChanged(i);
    }
}
