package X;

import androidx.room.migration.Migration;
import androidx.sqlite.db.SupportSQLiteDatabase;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wW3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1787840wW3 extends Migration {
    public final Function1<SupportSQLiteDatabase, Unit> LIZJ;

    @Override // androidx.room.migration.Migration
    public final void migrate(SupportSQLiteDatabase database) {
        Intrinsics.checkNotNullParameter(database, "database");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("db migration, ");
        sb.append(this.LIZ);
        sb.append(" -> ");
        sb.append(this.LIZIZ);
        C379350EnK.LIZIZ(StringBuilderCache.release(sb));
        this.LIZJ.invoke(database);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C1787840wW3(int i, int i2, Function1<? super SupportSQLiteDatabase, Unit> block) {
        super(i, i2);
        Intrinsics.checkNotNullParameter(block, "block");
        this.LIZJ = block;
    }
}
