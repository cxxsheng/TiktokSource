package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.localize.service.tabledefine.SyncMode;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ej8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C376750Ej8 {
    public final String LIZ;
    public final SyncMode LIZIZ;
    public final List<InterfaceC377530EkO> LIZJ;
    public final List<String> LIZLLL;
    public final String LJ;
    public final boolean LJFF;
    public boolean LJI;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("(table:");
        sb.append(this.LIZ);
        sb.append(", mode:");
        sb.append(this.LIZIZ);
        sb.append("), isFullSync:");
        sb.append(this.LJFF);
        sb.append(", shouldClear:");
        sb.append(this.LJI);
        sb.append(", updateRows:");
        sb.append(this.LIZJ.size());
        sb.append(", deleteRows:");
        sb.append(this.LIZLLL.size());
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C376750Ej8(String tableName, SyncMode syncMode, List<? extends InterfaceC377530EkO> updateRows, List<String> deleteRows, String str, boolean z) {
        Intrinsics.checkNotNullParameter(tableName, "tableName");
        Intrinsics.checkNotNullParameter(syncMode, "syncMode");
        Intrinsics.checkNotNullParameter(updateRows, "updateRows");
        Intrinsics.checkNotNullParameter(deleteRows, "deleteRows");
        this.LIZ = tableName;
        this.LIZIZ = syncMode;
        this.LIZJ = updateRows;
        this.LIZLLL = deleteRows;
        this.LJ = str;
        this.LJFF = z;
    }
}
