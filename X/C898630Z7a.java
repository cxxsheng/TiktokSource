package X;

import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0Z7a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C898630Z7a {
    public int LIZ = -1;
    public final Set<Integer> LIZIZ = new LinkedHashSet();
    public final List<C898640Z7b> LIZJ = new ArrayList();

    public final String LIZIZ() {
        if (((ArrayList) this.LIZJ).isEmpty()) {
            return "";
        }
        return FormatExtensionKtKt.toJSONString(this.LIZJ);
    }

    public final float LIZ() {
        if (this.LIZ <= 0) {
            return 0.0f;
        }
        List<C898640Z7b> list = this.LIZJ;
        int i = 0;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<C898640Z7b> it = list.iterator();
            while (it.hasNext()) {
                if (it.next().LIZIZ && (i = i + 1) < 0) {
                    CollectionsKt__CollectionsKt.throwCountOverflow();
                }
            }
        }
        return i / this.LIZ;
    }
}
