package X;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LUF, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LUF<DataType> extends C0LUA<DataType> {
    public /* synthetic */ C0LUF(String str, List list, boolean z, long j) {
        this(str, list, z, j, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0LUF(String keyword, List<? extends DataType> dataList, boolean z, long j, Throwable th) {
        super(dataList, z, j, th);
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(dataList, "dataList");
    }
}
