package X;

import android.content.Context;
import android.view.View;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NtF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C612340NtF extends AbstractC615260Nxx<Unit, C615120Nxj, View> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C612340NtF(C615120Nxj config) {
        super(CollectionsKt__CollectionsKt.emptyList(), config);
        Intrinsics.checkNotNullParameter(config, "config");
    }

    @Override // X.AbstractC615260Nxx
    public final View LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new View(context);
    }
}
