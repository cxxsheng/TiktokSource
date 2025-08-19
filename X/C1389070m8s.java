package X;

import android.content.Context;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.IconInfo;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m8s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1389070m8s {
    public final IconInfo LIZ;
    public final Context LIZIZ;
    public final String LIZJ;
    public final Map<String, String> LIZLLL;
    public final View LJ;
    public final Integer LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1389070m8s)) {
            return false;
        }
        C1389070m8s c1389070m8s = (C1389070m8s) obj;
        return Intrinsics.areEqual(this.LIZ, c1389070m8s.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1389070m8s.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1389070m8s.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1389070m8s.LIZLLL) && Intrinsics.areEqual(this.LJ, c1389070m8s.LJ) && Intrinsics.areEqual(this.LJFF, c1389070m8s.LJFF);
    }

    public final int hashCode() {
        IconInfo iconInfo = this.LIZ;
        int iHashCode = (((((iconInfo == null ? 0 : iconInfo.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        Map<String, String> map = this.LIZLLL;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        View view = this.LJ;
        int iHashCode3 = (iHashCode2 + (view == null ? 0 : view.hashCode())) * 31;
        Integer num = this.LJFF;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ClickActionParams(iconInfo=");
        sb.append(this.LIZ);
        sb.append(", context=");
        sb.append(this.LIZIZ);
        sb.append(", schema=");
        sb.append(this.LIZJ);
        sb.append(", extra=");
        sb.append(this.LIZLLL);
        sb.append(", view=");
        sb.append(this.LJ);
        sb.append(", version=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1389070m8s(IconInfo iconInfo, Context context, String schema, Map<String, String> map, View view, Integer num) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
        this.LIZ = iconInfo;
        this.LIZIZ = context;
        this.LIZJ = schema;
        this.LIZLLL = map;
        this.LJ = view;
        this.LJFF = num;
    }
}
