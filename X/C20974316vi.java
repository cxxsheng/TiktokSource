package X;

import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.CompositeDisposable;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16vi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20974316vi implements InterfaceC210062172b {
    public final Function1<Integer, Unit> a;
    public final Set<String> b;
    public final CompositeDisposable c;

    @Override // X.InterfaceC210062172b
    public final boolean LIZLLL(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        return this.b.contains(tag);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C20974316vi(Function1<? super Integer, Unit> notifyDynamicConfigRefresh) {
        Intrinsics.checkNotNullParameter(notifyDynamicConfigRefresh, "notifyDynamicConfigRefresh");
        this.a = notifyDynamicConfigRefresh;
        this.b = new LinkedHashSet();
        this.c = new CompositeDisposable();
    }

    @Override // X.InterfaceC210062172b
    public final void LIZ(int i, List list) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateLocalComponent with tag: ");
        sb.append(list);
        C21223317um.LIZJ(4, "MultiLocalComponentManager", StringBuilderCache.release(sb), null);
        this.b.clear();
        Set<String> set = this.b;
        if (list == null) {
            list = CollectionsKt__CollectionsKt.emptyList();
        }
        set.addAll(list);
        this.a.invoke(Integer.valueOf(i));
    }
}
