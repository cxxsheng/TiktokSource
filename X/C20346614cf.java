package X;

import com.ss.android.ugc.aweme.feed.adapter.BaseViewHolderContextAdapter;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS129S0201000_41;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14cf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20346614cf implements InterfaceC1270100j2z {
    public static final C20346614cf LIZ = new C20346614cf();

    @Override // X.InterfaceC1270100j2z
    public final void LIZ(List loadTasks, BaseViewHolderContextAdapter context) {
        Intrinsics.checkNotNullParameter(loadTasks, "loadTasks");
        Intrinsics.checkNotNullParameter(context, "context");
        LIZIZ(0, loadTasks, context);
    }

    public static final void LIZIZ(int i, List list, InterfaceC20346414cd interfaceC20346414cd) {
        C20346514ce c20346514ce = (C20346514ce) CollectionsKt___CollectionsKt.getOrNull(list, i);
        if (c20346514ce != null) {
            new C20345814cX(c20346514ce.LIZIZ.LIZ(c20346514ce.LIZ), new ALambdaS129S0201000_41(i, (int) list, (List<C20346514ce<Object>>) interfaceC20346414cd, (Object) 10)).LIZ(interfaceC20346414cd);
        }
    }
}
