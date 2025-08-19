package X;

import android.content.Context;
import android.util.LruCache;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OOo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public class C622910OOo {
    public final Context LIZ;
    public List<? extends InterfaceC623140OPl> LIZIZ;
    public final LruCache<String, InterfaceC622950OOs> LIZJ;

    public C622910OOo(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = CollectionsKt__CollectionsKt.emptyList();
        this.LIZJ = new LruCache<>(4);
    }
}
