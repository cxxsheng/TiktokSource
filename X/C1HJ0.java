package X;

import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HJ0, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HJ0 extends C1HJ4<C0Z14> implements C1HJW {
    public final C0Z14 LIZIZ;

    @Override // X.C1HJW
    public final SearchResultParam LJJ() {
        return this.LIZIZ.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1HJ0(C0Z14 vm) {
        super(vm);
        Intrinsics.checkNotNullParameter(vm, "vm");
        this.LIZIZ = vm;
    }
}
