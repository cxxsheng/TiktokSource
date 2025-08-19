package X;

import android.graphics.Path;
import com.airbnb.lottie.model.content.Mask;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1Hd7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2366181Hd7 {
    public final List<AbstractC2367111Hec<C2219721BnT, Path>> LIZ;
    public final List<AbstractC2367111Hec<Integer, Integer>> LIZIZ;
    public final List<Mask> LIZJ;

    public C2366181Hd7(List<Mask> list) {
        this.LIZJ = list;
        this.LIZ = new ArrayList(list.size());
        this.LIZIZ = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            this.LIZ.add(list.get(i).LIZIZ.LIZ());
            this.LIZIZ.add(list.get(i).LIZJ.LIZ());
        }
    }
}
