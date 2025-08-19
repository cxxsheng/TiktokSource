package com.bytedance.android.live.videocapture.ve;

import X.AbstractC629150OfG;
import X.AbstractC629520Ofr;
import X.C1767280vyt;
import X.C628860Oen;
import X.C629440Ofj;
import X.C629460Ofl;
import X.C629480Ofn;
import X.InterfaceC629540Oft;
import android.os.Handler;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS30S0001000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class CameraAlgorithmChain implements InterfaceC629540Oft {
    public final C1767280vyt LIZ;
    public final Handler LIZIZ;
    public final InterfaceC629540Oft LIZJ;
    public final List<AbstractC629520Ofr> LIZLLL;
    public int LJ;

    @Override // X.InterfaceC629540Oft
    public final void onStarted(int i) {
        this.LJ |= i;
        InterfaceC629540Oft interfaceC629540Oft = this.LIZJ;
        if (interfaceC629540Oft != null) {
            interfaceC629540Oft.onStarted(i);
        }
    }

    @Override // X.InterfaceC629540Oft
    public final void onStopped(int i) {
        this.LJ &= ~i;
        InterfaceC629540Oft interfaceC629540Oft = this.LIZJ;
        if (interfaceC629540Oft != null) {
            interfaceC629540Oft.onStopped(i);
        }
    }

    public final void LIZIZ(int i) {
        for (AbstractC629520Ofr abstractC629520Ofr : this.LIZLLL) {
            if (abstractC629520Ofr.LIZ == i) {
                abstractC629520Ofr.LIZLLL();
            }
        }
        CollectionsKt__MutableCollectionsKt.removeAll((List) this.LIZLLL, (Function1) new ALambdaS30S0001000_15(i, 5));
    }

    public final void LIZ(AbstractC629150OfG param) {
        Intrinsics.checkNotNullParameter(param, "param");
        if (param instanceof C628860Oen) {
            List<AbstractC629520Ofr> list = this.LIZLLL;
            if ((list instanceof Collection) && list.isEmpty()) {
                ((ArrayList) this.LIZLLL).add(new C629480Ofn(this.LIZ, this.LIZIZ, this));
            } else {
                Iterator<AbstractC629520Ofr> it = list.iterator();
                while (it.hasNext()) {
                    if (it.next() instanceof C629480Ofn) {
                        break;
                    }
                }
                ((ArrayList) this.LIZLLL).add(new C629480Ofn(this.LIZ, this.LIZIZ, this));
            }
        } else if (param instanceof C629440Ofj) {
            List<AbstractC629520Ofr> list2 = this.LIZLLL;
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                ((ArrayList) this.LIZLLL).add(new C629460Ofl(this.LIZ, this.LIZIZ, this));
            } else {
                Iterator<AbstractC629520Ofr> it2 = list2.iterator();
                while (it2.hasNext()) {
                    if (it2.next() instanceof C629460Ofl) {
                        break;
                    }
                }
                ((ArrayList) this.LIZLLL).add(new C629460Ofl(this.LIZ, this.LIZIZ, this));
            }
        } else {
            throw new NoWhenBranchMatchedException();
        }
        for (AbstractC629520Ofr abstractC629520Ofr : this.LIZLLL) {
            if (abstractC629520Ofr.LIZ(param)) {
                abstractC629520Ofr.LIZJ(param);
            }
        }
    }

    public CameraAlgorithmChain(C1767280vyt capture, Handler handler) {
        Intrinsics.checkNotNullParameter(capture, "capture");
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.LIZ = capture;
        this.LIZIZ = handler;
        this.LIZJ = null;
        this.LIZLLL = new ArrayList();
    }
}
