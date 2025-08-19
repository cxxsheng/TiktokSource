package X;

import com.ss.ugc.aweme.InteractBarStruct;
import com.ss.ugc.aweme.InteractSubBar;
import com.ss.ugc.aweme.InteractSubBarBtn;
import java.util.List;

/* renamed from: X.0zvV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1918940zvV {
    public static final C1918920zvT LIZ(InteractBarStruct interactBarStruct, int i, int i2) {
        List<InteractSubBarBtn> list;
        C1918920zvT c1918920zvT = new C1918920zvT(null);
        C1918930zvU c1918930zvU = new C1918930zvU(null, null);
        c1918930zvU.LIZ(interactBarStruct.bizInfo);
        List<InteractSubBar> list2 = interactBarStruct.bars;
        if (list2 != null && list2.size() > i && (list = list2.get(i).btns) != null && list.size() > i2) {
            c1918930zvU.LIZIZ(list.get(i2).extra);
        }
        c1918920zvT.LIZ(c1918930zvU);
        return c1918920zvT;
    }
}
