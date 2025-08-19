package X;

import android.content.Context;
import android.net.Uri;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16uy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20969716uy implements InterfaceC20969616ux, C07VH {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC20969616ux
    public final <PARAMS extends C20969516uw> C17MI Pm0(Context context, AbstractC20969316uu<PARAMS> type, Uri uri, Function1<? super InterfaceC1641530si4, Unit> function1) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(type, "type");
        return ((C17AI) C1486800ogV.LIZ(C17AI.class)).IC0(context, uri, function1);
    }
}
