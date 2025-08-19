package X;

import android.graphics.Path;
import com.bytedance.lottie.model.content.Mask;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1Hds, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2366651Hds {
    public final List<AbstractC2367101Heb<C2219731BnU, Path>> LIZ;
    public final List<AbstractC2367101Heb<Integer, Integer>> LIZIZ;
    public final List<Mask> LIZJ;

    public C2366651Hds(List<Mask> list) {
        this.LIZJ = list;
        this.LIZ = new ArrayList(list.size());
        this.LIZIZ = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            this.LIZ.add(list.get(i).LIZIZ.LIZ());
            this.LIZIZ.add(list.get(i).LIZJ.LIZ());
        }
    }
}
