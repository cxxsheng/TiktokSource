package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.localize.debug.TableDataLoadVM;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BJs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C290410BJs extends C290400BJr {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final List<String> LIZLLL;
    public final TableDataLoadVM LJ;

    public C290410BJs() {
        this("", "", 0, new ArrayList(), null);
    }

    public final String toString() {
        if (this.LIZJ == 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("表名：");
            sb.append(this.LIZ);
            sb.append("，操作：");
            sb.append(this.LIZIZ);
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("表名：");
        sb2.append(this.LIZ);
        sb2.append("，操作：");
        sb2.append(this.LIZIZ);
        sb2.append("，错误码：");
        sb2.append(this.LIZJ);
        return StringBuilderCache.release(sb2);
    }

    public C290410BJs(String tableName, String action, int i, List<String> primaryKeys, TableDataLoadVM tableDataLoadVM) {
        Intrinsics.checkNotNullParameter(tableName, "tableName");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(primaryKeys, "primaryKeys");
        this.LIZ = tableName;
        this.LIZIZ = action;
        this.LIZJ = i;
        this.LIZLLL = primaryKeys;
        this.LJ = tableDataLoadVM;
    }
}
