package X;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LUA, reason: invalid class name */
/* loaded from: classes6.dex */
public class C0LUA<DataType> {
    public final List<DataType> LIZ;
    public final boolean LIZIZ;
    public final long LIZJ;
    public final Throwable LIZLLL;

    public /* synthetic */ C0LUA(List list, boolean z, long j) {
        this(list, z, j, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0LUA(List<? extends DataType> dataList, boolean z, long j, Throwable th) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        this.LIZ = dataList;
        this.LIZIZ = z;
        this.LIZJ = j;
        this.LIZLLL = th;
    }
}
