package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Epm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C380870Epm {
    public C380970Epw LIZIZ;
    public Integer LJFF;
    public Integer LJI;
    public String LIZ = "";
    public final List<Pair<C380970Epw, String>> LIZJ = new ArrayList();
    public String LIZLLL = "";
    public final List<String> LJ = new ArrayList();

    public final String LIZ() {
        C380970Epw c380970Epw = this.LIZIZ;
        if (c380970Epw == null) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("select ");
        sb.append(this.LIZ);
        StringBuilder sb2 = new StringBuilder(StringBuilderCache.release(sb));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(" from ");
        sb3.append(c380970Epw.LIZ());
        sb2.append(StringBuilderCache.release(sb3));
        for (Pair<C380970Epw, String> pair : this.LIZJ) {
            C380970Epw first = pair.getFirst();
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(" join ");
            sb4.append(first.LIZ());
            sb4.append(" on ");
            sb4.append(pair.getSecond());
            sb2.append(StringBuilderCache.release(sb4));
        }
        ArrayList arrayList = new ArrayList();
        C380970Epw c380970Epw2 = this.LIZIZ;
        if (c380970Epw2 != null) {
            arrayList.add(c380970Epw2);
        }
        Iterator it = ((ArrayList) this.LIZJ).iterator();
        while (it.hasNext()) {
            arrayList.add(((Pair) it.next()).getFirst());
        }
        String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, " and ", null, null, 0, null, AFLambdaS360S0000000_8.get$arr$(256), 30, null);
        boolean z = true;
        if (this.LIZLLL.length() > 0) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append('(');
            sb5.append(this.LIZLLL);
            sb5.append(") and ");
            sb5.append(strJoinToString$default);
            strJoinToString$default = StringBuilderCache.release(sb5);
        }
        if (strJoinToString$default.length() > 0) {
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append(" where ");
            sb6.append(strJoinToString$default);
            sb2.append(StringBuilderCache.release(sb6));
        }
        if (!this.LJ.isEmpty()) {
            sb2.append(" order by");
            for (String str : this.LJ) {
                if (!z) {
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append(", ");
                    sb7.append(str);
                    sb7.append(' ');
                    sb2.append(StringBuilderCache.release(sb7));
                } else {
                    StringBuilder sb8 = StringBuilderCache.get();
                    sb8.append(' ');
                    sb8.append(str);
                    sb2.append(StringBuilderCache.release(sb8));
                }
                z = false;
            }
        }
        Integer num = this.LJFF;
        if (num != null) {
            int iIntValue = num.intValue();
            StringBuilder sb9 = StringBuilderCache.get();
            sb9.append(" limit ");
            sb9.append(iIntValue);
            sb2.append(StringBuilderCache.release(sb9));
        }
        Integer num2 = this.LJI;
        if (num2 != null) {
            int iIntValue2 = num2.intValue();
            StringBuilder sb10 = StringBuilderCache.get();
            sb10.append(" offset ");
            sb10.append(iIntValue2);
            sb2.append(StringBuilderCache.release(sb10));
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final void LIZIZ(String table, String tableAlias, String condition) {
        Intrinsics.checkNotNullParameter(table, "table");
        Intrinsics.checkNotNullParameter(tableAlias, "tableAlias");
        Intrinsics.checkNotNullParameter(condition, "condition");
        ((ArrayList) this.LIZJ).add(TuplesKt.to(new C380970Epw(table, tableAlias), condition));
    }
}
