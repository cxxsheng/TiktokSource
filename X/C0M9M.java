package X;

import android.os.Build;
import com.bytedance.creativex.mediaimport.repository.api.MediaType;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M9M, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0M9M {
    public final MediaType LIZ;
    public final List<String> LIZIZ;
    public final AbstractC567930M9c LIZJ;
    public final List<AbstractC568190MAc> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0M9M)) {
            return false;
        }
        C0M9M c0m9m = (C0M9M) obj;
        return this.LIZ == c0m9m.LIZ && Intrinsics.areEqual(this.LIZIZ, c0m9m.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0m9m.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0m9m.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        AbstractC567930M9c abstractC567930M9c = this.LIZJ;
        int iHashCode2 = (iHashCode + (abstractC567930M9c == null ? 0 : abstractC567930M9c.hashCode())) * 31;
        List<AbstractC568190MAc> list = this.LIZLLL;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("QueryParam(mediaType=");
        sb.append(this.LIZ);
        sb.append(", columns=");
        sb.append(this.LIZIZ);
        sb.append(", selection=");
        sb.append(this.LIZJ);
        sb.append(", sortOrders=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZIZ(C567770M8m range) {
        String strJoinToString$default;
        Intrinsics.checkNotNullParameter(range, "range");
        List<AbstractC568190MAc> list = this.LIZLLL;
        if (list != null) {
            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list, null, null, null, 0, null, null, 63, null);
        } else {
            strJoinToString$default = null;
        }
        int i = range.LIZIZ;
        int i2 = range.LIZ;
        if (strJoinToString$default == null && i <= 0 && i2 <= 0) {
            return null;
        }
        if (Build.VERSION.SDK_INT >= 30) {
            return strJoinToString$default;
        }
        StringBuilder sb = new StringBuilder();
        String str = "";
        if (strJoinToString$default == null) {
            strJoinToString$default = "";
        }
        sb.append(strJoinToString$default);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(" LIMIT ");
        if (i < 0) {
            i = -1;
        }
        sb2.append(i);
        sb.append(StringBuilderCache.release(sb2));
        Integer numValueOf = Integer.valueOf(i2);
        if (numValueOf.intValue() > 0) {
            int iIntValue = numValueOf.intValue();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" OFFSET ");
            sb3.append(iIntValue);
            String strRelease = StringBuilderCache.release(sb3);
            if (strRelease != null) {
                str = strRelease;
            }
        }
        sb.append(str);
        return sb.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0M9M(MediaType mediaType, List<String> columns, AbstractC567930M9c abstractC567930M9c, List<? extends AbstractC568190MAc> list) {
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        Intrinsics.checkNotNullParameter(columns, "columns");
        this.LIZ = mediaType;
        this.LIZIZ = columns;
        this.LIZJ = abstractC567930M9c;
        this.LIZLLL = list;
    }

    public static C0M9M LIZ(C0M9M c0m9m, List columns, AbstractC567930M9c abstractC567930M9c, int i) {
        MediaType mediaType;
        List<AbstractC568190MAc> list = null;
        if ((i & 1) != 0) {
            mediaType = c0m9m.LIZ;
        } else {
            mediaType = null;
        }
        if ((i & 2) != 0) {
            columns = c0m9m.LIZIZ;
        }
        if ((i & 4) != 0) {
            abstractC567930M9c = c0m9m.LIZJ;
        }
        if ((i & 8) != 0) {
            list = c0m9m.LIZLLL;
        }
        c0m9m.getClass();
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        Intrinsics.checkNotNullParameter(columns, "columns");
        return new C0M9M(mediaType, columns, abstractC567930M9c, list);
    }
}
