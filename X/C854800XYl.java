package X;

import com.ss.android.ugc.aweme.profile.dot.ProfileDotBusiness;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XYl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C854800XYl {
    public final Map<ProfileDotBusiness, C854790XYk> LIZ;
    public final List<C854790XYk> LIZIZ;

    public C854800XYl(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.LIZ = new LinkedHashMap();
        this.LIZIZ = new ArrayList();
    }

    public final void LIZ(List<C854790XYk> list, C853780XUn c853780XUn) {
        if (c853780XUn == null) {
            for (C854790XYk c854790XYk : list) {
                if (c854790XYk != null) {
                    c854790XYk.LJFF(c854790XYk.LJ);
                }
            }
        } else {
            for (C854790XYk c854790XYk2 : list) {
                if (c854790XYk2 != null) {
                    c854790XYk2.LJFF(c853780XUn);
                }
            }
        }
        ((ArrayList) this.LIZIZ).clear();
        if (!list.isEmpty()) {
            ((ArrayList) this.LIZIZ).addAll(list);
        }
    }
}
