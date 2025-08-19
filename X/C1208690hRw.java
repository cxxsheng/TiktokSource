package X;

import com.ss.android.ugc.aweme.search.ai.commonbiz.component.operation.ShareType;
import com.ss.android.ugc.aweme.search.module.OperationType;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hRw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1208690hRw extends C791730Uuu {
    public final int a;
    public final List<OperationType> b;
    public final ShareType c;
    public final boolean d;

    public C1208690hRw(int i, List<OperationType> operationTypeList, ShareType shareType, boolean z) {
        Intrinsics.checkNotNullParameter(operationTypeList, "operationTypeList");
        Intrinsics.checkNotNullParameter(shareType, "shareType");
        this.a = i;
        this.b = operationTypeList;
        this.c = shareType;
        this.d = z;
    }
}
