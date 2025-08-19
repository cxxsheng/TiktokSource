package X;

import com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dsk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C357230Dsk {
    public final List<Pair<String, IECJsEventSubscriber>> LIZ;

    public C357230Dsk(C353010Dlw callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = CollectionsKt__CollectionsJVMKt.listOf(TuplesKt.to("productsCleanUp", new C357300Dsr(callback).LIZIZ));
    }
}
