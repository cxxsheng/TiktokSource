package X;

import android.content.Context;
import android.view.View;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NzT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C616200NzT extends AbstractC616210NzU<Unit, C616330Nzg, View> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C616200NzT(C616330Nzg config) {
        super(CollectionsKt__CollectionsKt.emptyList(), config);
        Intrinsics.checkNotNullParameter(config, "config");
    }

    @Override // X.AbstractC616210NzU
    public final View LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new View(context);
    }
}
