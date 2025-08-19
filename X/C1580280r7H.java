package X;

import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import java.util.LinkedList;
import java.util.ListIterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r7H, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1580280r7H extends C1580330r7M {
    public InterfaceC1580270r7G<T> LIZ;
    public final /* synthetic */ C1580250r7E<T> LIZIZ;

    @Override // X.C1580330r7M, X.InterfaceC21212917t6
    public final void LIZ(long j) {
    }

    @Override // X.C1580330r7M
    public final String LIZIZ() {
        return "AssetFetcher";
    }

    @Override // X.C1580330r7M, X.InterfaceC21212917t6
    public final void LIZJ(boolean z) {
    }

    @Override // X.C1580330r7M, X.InterfaceC21212917t6
    public final void onFailed(Throwable t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
    }

    public C1580280r7H(C1580250r7E<T> c1580250r7E) {
        this.LIZIZ = c1580250r7E;
    }

    @Override // X.C1580330r7M, X.InterfaceC21212917t6
    public final void LIZLLL(long j, String path) {
        Object objPrevious;
        Intrinsics.checkNotNullParameter(path, "path");
        super.LIZLLL(j, path);
        C1580250r7E<T> c1580250r7E = this.LIZIZ;
        LinkedList<C1580260r7F<T>> linkedList = c1580250r7E.LIZJ;
        ListIterator listIterator = linkedList.listIterator(linkedList.size());
        while (true) {
            if (listIterator.hasPrevious()) {
                objPrevious = listIterator.previous();
                if (((C1580260r7F) objPrevious).LIZ == j) {
                    break;
                }
            } else {
                objPrevious = null;
                break;
            }
        }
        C1580260r7F c1580260r7F = (C1580260r7F) objPrevious;
        if (c1580260r7F == null) {
            return;
        }
        while ((!c1580250r7E.LIZJ.isEmpty()) && !Intrinsics.areEqual(c1580250r7E.LIZJ.removeFirst(), c1580260r7F)) {
        }
        if (System.currentTimeMillis() - c1580260r7F.LIZJ < PageSessionHandleDelay.DEFAULT) {
            c1580260r7F.LIZIZ = path;
            InterfaceC1580270r7G<T> interfaceC1580270r7G = this.LIZ;
            if (interfaceC1580270r7G != 0) {
                interfaceC1580270r7G.LIZ(c1580260r7F);
            }
        }
    }
}
