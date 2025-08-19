package X;

import X.InterfaceC377530EkO;
import android.os.SystemClock;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EkY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C377630EkY<E extends InterfaceC377530EkO> implements InterfaceC376930EjQ<E> {
    public final InterfaceC377640EkZ<E> LIZ;
    public InterfaceC377540EkP<E> LIZIZ;

    @Override // X.InterfaceC377640EkZ
    public final String LJII() {
        return this.LIZ.LJII();
    }

    @Override // X.InterfaceC377640EkZ
    public final String LJIIIIZZ() {
        return this.LIZ.LJIIIIZZ();
    }

    @Override // X.InterfaceC377640EkZ
    public final String tableName() {
        return this.LIZ.tableName();
    }

    public C377630EkY(InterfaceC377640EkZ<E> src) {
        Intrinsics.checkNotNullParameter(src, "src");
        this.LIZ = src;
    }

    @Override // X.InterfaceC377640EkZ
    public final C377670Ekc<Unit> LIZ(C377810Ekq filter) {
        Intrinsics.checkNotNullParameter(filter, "filter");
        return this.LIZ.LIZ(filter);
    }

    @Override // X.InterfaceC377640EkZ
    public final C377670Ekc<Integer> LIZLLL(C377810Ekq whereExpression) {
        Intrinsics.checkNotNullParameter(whereExpression, "whereExpression");
        return this.LIZ.LIZLLL(whereExpression);
    }

    @Override // X.InterfaceC377640EkZ
    public final C377670Ekc<Unit> LIZIZ(List<? extends E> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        Iterator<T> it = items.iterator();
        while (it.hasNext()) {
            ((InterfaceC377530EkO) it.next()).serialize();
        }
        InterfaceC377540EkP<E> interfaceC377540EkP = this.LIZIZ;
        if (interfaceC377540EkP != null) {
            interfaceC377540EkP.LIZ(items);
        }
        return this.LIZ.LIZIZ(items);
    }

    @Override // X.InterfaceC377640EkZ
    public final C377670Ekc LIZJ(C377810Ekq whereExpression) {
        Intrinsics.checkNotNullParameter(whereExpression, "whereExpression");
        C377670Ekc c377670EkcLIZJ = this.LIZ.LIZJ(whereExpression);
        if (c377670EkcLIZJ.LIZJ()) {
            long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
            List list = (List) c377670EkcLIZJ.LIZ;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((InterfaceC377530EkO) it.next()).deserialize();
                }
            }
            c377670EkcLIZJ.LIZLLL = (SystemClock.elapsedRealtimeNanos() - jElapsedRealtimeNanos) / 1000;
        }
        return c377670EkcLIZJ;
    }

    @Override // X.InterfaceC377640EkZ
    public final C377670Ekc LJ(List columns, C377810Ekq whereExpression) {
        Intrinsics.checkNotNullParameter(columns, "columns");
        Intrinsics.checkNotNullParameter(whereExpression, "whereExpression");
        return this.LIZ.LJ(columns, whereExpression);
    }

    @Override // X.InterfaceC377640EkZ
    public final C377670Ekc<Unit> LJFF(C377910El0 columnValue, C377810Ekq whereExpression) {
        Intrinsics.checkNotNullParameter(columnValue, "columnValue");
        Intrinsics.checkNotNullParameter(whereExpression, "whereExpression");
        return this.LIZ.LJFF(columnValue, whereExpression);
    }

    @Override // X.InterfaceC377640EkZ
    public final C377670Ekc<Unit> LJI(List<C378200ElT> values, List<String> columns, C377810Ekq whereExpression) {
        Intrinsics.checkNotNullParameter(values, "values");
        Intrinsics.checkNotNullParameter(columns, "columns");
        Intrinsics.checkNotNullParameter(whereExpression, "whereExpression");
        return this.LIZ.LJI(values, columns, whereExpression);
    }
}
