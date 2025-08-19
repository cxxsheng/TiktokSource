package X;

import com.ss.android.ugc.aweme.beauty.ComposerBeauty;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mGz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1394100mGz {
    public final List<String> LIZ = new ArrayList();
    public final List<String> LIZIZ = new ArrayList();
    public final List<String> LIZJ = new ArrayList();
    public final List<String> LIZLLL = new ArrayList();
    public final List<String> LJ = new ArrayList();
    public final Map<String, String> LJFF = new LinkedHashMap();

    public final void LIZ(int i) {
        ((ArrayList) this.LIZ).remove(i);
        ((ArrayList) this.LIZIZ).remove(i);
        ((ArrayList) this.LIZJ).remove(i);
        ((ArrayList) this.LIZLLL).remove(i);
        ((ArrayList) this.LJ).remove(i);
    }

    public final void LIZIZ(ComposerBeauty beauty) {
        Intrinsics.checkNotNullParameter(beauty, "beauty");
        String effectId = beauty.getEffect().getEffectId();
        if (((ArrayList) this.LIZLLL).contains(effectId)) {
            LIZ(((ArrayList) this.LIZLLL).indexOf(effectId));
        }
        if (C1393170mFU.LJFF(beauty)) {
            String parentId = beauty.getParentId();
            if (((ArrayList) this.LIZIZ).contains(parentId)) {
                LIZ(((ArrayList) this.LIZIZ).indexOf(parentId));
                return;
            }
            return;
        }
        if (!C1393170mFU.LJII(beauty)) {
            return;
        }
        Object obj = ((LinkedHashMap) this.LJFF).get(beauty.getCategoryId());
        if (!((ArrayList) this.LIZLLL).contains(obj)) {
            return;
        }
        LIZ(((ArrayList) this.LIZLLL).indexOf(obj));
    }
}
