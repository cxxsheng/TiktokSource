package X;

import android.view.View;
import com.ss.android.ugc.aweme.preload.ILoaderType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14cN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20344814cN extends AbstractC20345214cR {
    public static final ThreadLocal<InterfaceC925910a5q> LIZIZ = new ThreadLocal<>();

    @Override // X.AbstractC20345214cR, X.InterfaceC20345914cY
    public final boolean LIZJ() {
        return false;
    }

    @Override // X.AbstractC20345214cR, X.InterfaceC20345914cY
    public final ILoaderType LIZLLL() {
        return ILoaderType.VIEW_HOLDER;
    }

    public C20344814cN(int i) {
        super(i);
    }

    @Override // X.InterfaceC20345914cY
    public final void LIZ(final C20345814cX chain, InterfaceC20346414cd interfaceC20346414cd) {
        final InterfaceC20344614cL context = (InterfaceC20344614cL) interfaceC20346414cd;
        Intrinsics.checkNotNullParameter(chain, "chain");
        Intrinsics.checkNotNullParameter(context, "context");
        final View viewLIZJ = context.LIZJ(this.LIZ);
        if (viewLIZJ == null) {
            chain.LIZ(context);
            return;
        }
        try {
            LIZIZ.set(new InterfaceC925910a5q() { // from class: X.14cO
                @Override // X.InterfaceC925910a5q
                public final void LIZ() {
                    context.LIZ(this.LIZ, viewLIZJ);
                    chain.LIZ(context);
                }
            });
            context.LJ(this.LIZ, viewLIZJ);
        } finally {
            try {
            } finally {
            }
        }
    }
}
