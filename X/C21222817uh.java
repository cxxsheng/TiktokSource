package X;

import android.content.Context;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17uh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21222817uh implements C07VH {
    public final Context a;
    public final InterfaceC21225117v4 b;
    public C17MJ c;
    public final List<Integer> d;
    public C1645130sns e;
    public C21224117uu f;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
        C17MJ c17mj = this.c;
        if (c17mj != null) {
            c17mj.dispose();
        }
        this.e = null;
        this.f = null;
        this.c = null;
    }

    public C21222817uh(Context context, InterfaceC21225117v4 giftDetailRepository) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(giftDetailRepository, "giftDetailRepository");
        this.a = context;
        this.b = giftDetailRepository;
        this.d = CollectionsKt__CollectionsKt.mutableListOf(2, 8, 4, 13, 15);
    }
}
