package X;

import com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListDTO;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListItemDTO;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListSectionDTO;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N6c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C592630N6c {
    public final List<ECHybridListDTO> LIZ;
    public int LIZIZ;
    public int LIZJ;
    public String LIZLLL;

    public C592630N6c() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C592630N6c)) {
            return false;
        }
        C592630N6c c592630N6c = (C592630N6c) obj;
        return Intrinsics.areEqual(this.LIZ, c592630N6c.LIZ) && this.LIZIZ == c592630N6c.LIZIZ && this.LIZJ == c592630N6c.LIZJ && Intrinsics.areEqual(this.LIZLLL, c592630N6c.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31;
        String str = this.LIZLLL;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedDataWrapper(feedListDTOs=");
        sb.append(this.LIZ);
        sb.append(", pageNum=");
        sb.append(this.LIZIZ);
        sb.append(", cursor=");
        sb.append(this.LIZJ);
        sb.append(", postBack=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        Iterator<T> it = this.LIZ.iterator();
        while (it.hasNext()) {
            List<ECHybridListSectionDTO> sections = ((ECHybridListDTO) it.next()).getSections();
            if (sections != null) {
                Iterator<T> it2 = sections.iterator();
                while (it2.hasNext()) {
                    ArrayList<ECHybridListItemDTO> items = ((ECHybridListSectionDTO) it2.next()).getItems();
                    if (items != null && !items.isEmpty()) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public C592630N6c(int i) {
        this.LIZ = new ArrayList();
        this.LIZIZ = 1;
        this.LIZJ = 0;
        this.LIZLLL = null;
    }
}
