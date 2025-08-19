package X;

import com.tencent.wcdb.base.Value;
import com.tencent.wcdb.chaincall.Select;
import com.tencent.wcdb.winq.Column;
import com.tencent.wcdb.winq.Order;
import com.tencent.wcdb.winq.OrderingTerm;
import com.tencent.wcdb.winq.StatementSelect;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ErI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C381810ErI {
    public static final /* synthetic */ int LIZ = 0;

    public static OrderingTerm[] LIZJ(C378260ElZ c378260ElZ) {
        List<C378320Elf> list;
        Order order;
        if (c378260ElZ != null) {
            list = c378260ElZ.LIZJ;
        } else {
            list = null;
        }
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (C378320Elf c378320Elf : list) {
                Column column = new Column(c378320Elf.LIZ);
                if (c378320Elf.LIZIZ) {
                    order = Order.Asc;
                } else {
                    order = Order.Desc;
                }
                arrayList.add(column.order(order));
            }
            return (OrderingTerm[]) arrayList.toArray(new OrderingTerm[0]);
        }
        return new OrderingTerm[0];
    }

    public static Value LIZLLL(C378200ElT from) {
        Intrinsics.checkNotNullParameter(from, "from");
        int i = C381800ErH.LIZ[from.LIZIZ.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            Object obj = from.LIZ;
                            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.ByteArray");
                            return new Value((byte[]) obj);
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    Object obj2 = from.LIZ;
                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
                    return new Value((String) obj2);
                }
                Object obj3 = from.LIZ;
                Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Float");
                return new Value(((Float) obj3).floatValue());
            }
            if (from.LIZ instanceof Long) {
                Object obj4 = from.LIZ;
                Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.Long");
                return new Value(((Long) obj4).longValue());
            }
            Object obj5 = from.LIZ;
            Intrinsics.checkNotNull(obj5, "null cannot be cast to non-null type kotlin.Int");
            return new Value(((Integer) obj5).intValue());
        }
        return new Value((Object) null);
    }

    public static Select LIZ(Select select, C378260ElZ c378260ElZ) {
        Intrinsics.checkNotNullParameter(select, "select");
        if (c378260ElZ == null) {
            return select;
        }
        OrderingTerm[] orderingTermArrLIZJ = LIZJ(c378260ElZ);
        if (orderingTermArrLIZJ.length != 0) {
            select.orderBy((OrderingTerm[]) Arrays.copyOf(orderingTermArrLIZJ, orderingTermArrLIZJ.length));
            Intrinsics.checkNotNull(select);
        }
        int i = c378260ElZ.LIZ;
        if (i > 0) {
            select.limit(i);
            Intrinsics.checkNotNull(select);
        }
        int i2 = c378260ElZ.LIZIZ;
        if (i2 > 0) {
            select.offset(i2);
        }
        return select;
    }

    public static StatementSelect LIZIZ(StatementSelect select, C378260ElZ c378260ElZ) {
        Intrinsics.checkNotNullParameter(select, "select");
        if (c378260ElZ == null) {
            return select;
        }
        OrderingTerm[] orderingTermArrLIZJ = LIZJ(c378260ElZ);
        if (orderingTermArrLIZJ.length != 0) {
            select.orderBy((OrderingTerm[]) Arrays.copyOf(orderingTermArrLIZJ, orderingTermArrLIZJ.length));
            Intrinsics.checkNotNull(select);
        }
        int i = c378260ElZ.LIZ;
        if (i > 0) {
            select.limit(i);
        }
        int i2 = c378260ElZ.LIZIZ;
        if (i2 > 0) {
            select.offset(i2);
        }
        return select;
    }
}
