package X;

import android.content.Context;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cbw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public abstract class AbstractC321330Cbw extends AbstractC321670CcU implements InterfaceC328310CnC {
    public final int c;

    public abstract List<Pair<C322460Cdl, String>> LJI();

    public abstract C321320Cbv LJII();

    @Override // X.InterfaceC328310CnC
    public final void LJIIJ(boolean z) {
    }

    @Override // X.InterfaceC328310CnC
    public final void LJJIJL(int i) {
    }

    @Override // X.InterfaceC328310CnC
    public final void LLLLILI(boolean z) {
    }

    @Override // X.InterfaceC328310CnC
    public void g1(boolean z) {
    }

    @Override // X.InterfaceC328310CnC
    public final void onOffset(float f) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC321330Cbw(Context context, int i) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = i;
    }
}
