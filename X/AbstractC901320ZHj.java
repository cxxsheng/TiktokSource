package X;

import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.base.proto.INetworkModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZHj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public abstract class AbstractC901320ZHj<DETAIL_MODEL> extends AbstractC1023460cdB<DETAIL_MODEL, Object> implements C0LMX, Observer<C0ZJ2> {
    public C901330ZHk a;
    public InterfaceC2264641Ddj b;
    public final CopyOnWriteArrayList<InterfaceC410620Fwf> c = new CopyOnWriteArrayList<>();
    public boolean d;

    public abstract boolean LJIIJJI();

    public abstract boolean LJIILIIL();

    @Override // X.C0G80
    public final boolean checkParams(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return true;
    }

    @Override // X.AbstractC1023460cdB
    public final boolean isDataEmpty() {
        return LJIIJJI();
    }

    @Override // X.AbstractC1023460cdB
    public final boolean isNewDataEmpty() {
        return LJIILIIL();
    }

    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        C776510URi c776510URi;
        C901330ZHk c901330ZHk = this.a;
        if (c901330ZHk != null && (c776510URi = c901330ZHk.LJIIJJI) != null) {
            return c776510URi.LIZ;
        }
        return false;
    }

    @Override // X.C0G80
    public final void clearNotifyListener(InterfaceC410620Fwf interfaceC410620Fwf) {
        this.c.clear();
    }

    @Override // X.C0G80
    public final void addNotifyListener(InterfaceC410620Fwf interfaceC410620Fwf) {
        if (interfaceC410620Fwf == null) {
            return;
        }
        this.c.add(interfaceC410620Fwf);
    }

    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... params) {
        C1183850gns<?> c1183850gns;
        C0ZIA c0zia;
        Intrinsics.checkNotNullParameter(params, "params");
        C901330ZHk c901330ZHk = this.a;
        if (c901330ZHk != null && (c1183850gns = c901330ZHk.LJI) != null && (c0zia = c901330ZHk.LIZLLL) != null) {
            c0zia.iP(c1183850gns);
        }
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... params) {
        C1183850gns<?> c1183850gns;
        C0ZIA c0zia;
        Intrinsics.checkNotNullParameter(params, "params");
        C901330ZHk c901330ZHk = this.a;
        if (c901330ZHk != null && (c1183850gns = c901330ZHk.LJI) != null && (c0zia = c901330ZHk.LIZLLL) != null) {
            c0zia.Rx(c1183850gns);
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        C776510URi c776510URi;
        C776510URi c776510URi2;
        C0ZJ2 c0zj2 = (C0ZJ2) obj;
        if (c0zj2 != null) {
            int i = C0ZIO.LIZ[c0zj2.LIZIZ.ordinal()];
            if (i != 1) {
                boolean z = false;
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i == 5) {
                                this.d = false;
                                return;
                            }
                            return;
                        } else {
                            InterfaceC2264641Ddj interfaceC2264641Ddj = this.b;
                            if (interfaceC2264641Ddj == null) {
                                return;
                            }
                            interfaceC2264641Ddj.showLoadEmpty();
                            return;
                        }
                    }
                    if (c0zj2.LIZ.LIZ == INetworkModule.RequestType.REFRESH) {
                        InterfaceC2264641Ddj interfaceC2264641Ddj2 = this.b;
                        if (interfaceC2264641Ddj2 != null) {
                            interfaceC2264641Ddj2.showLoadError(new Exception());
                        }
                    } else {
                        InterfaceC2264641Ddj interfaceC2264641Ddj3 = this.b;
                        if (interfaceC2264641Ddj3 != null) {
                            interfaceC2264641Ddj3.showLoadMoreError(new Exception());
                        }
                    }
                    Iterator<InterfaceC410620Fwf> it = this.c.iterator();
                    while (it.hasNext()) {
                        it.next().onFailed(new Exception());
                    }
                    return;
                }
                if (c0zj2.LIZ.LIZ == INetworkModule.RequestType.REFRESH) {
                    InterfaceC2264641Ddj interfaceC2264641Ddj4 = this.b;
                    if (interfaceC2264641Ddj4 != null) {
                        List<Aweme> awemeList = getAwemeList();
                        C901330ZHk c901330ZHk = this.a;
                        if (c901330ZHk != null && (c776510URi2 = c901330ZHk.LJIIJJI) != null) {
                            z = c776510URi2.LIZ;
                        }
                        interfaceC2264641Ddj4.onRefreshResult(awemeList, z);
                    }
                } else {
                    InterfaceC2264641Ddj interfaceC2264641Ddj5 = this.b;
                    if (interfaceC2264641Ddj5 != null) {
                        List<Aweme> awemeList2 = getAwemeList();
                        C901330ZHk c901330ZHk2 = this.a;
                        if (c901330ZHk2 != null && (c776510URi = c901330ZHk2.LJIIJJI) != null) {
                            z = c776510URi.LIZ;
                        }
                        interfaceC2264641Ddj5.onLoadMoreResult(awemeList2, z);
                    }
                }
                Iterator<InterfaceC410620Fwf> it2 = this.c.iterator();
                while (it2.hasNext()) {
                    it2.next().onSuccess();
                }
                return;
            }
            this.d = true;
            if (c0zj2.LIZ.LIZ == INetworkModule.RequestType.REFRESH) {
                InterfaceC2264641Ddj interfaceC2264641Ddj6 = this.b;
                if (interfaceC2264641Ddj6 == null) {
                    return;
                }
                interfaceC2264641Ddj6.showLoading();
                return;
            }
            InterfaceC2264641Ddj interfaceC2264641Ddj7 = this.b;
            if (interfaceC2264641Ddj7 == null) {
                return;
            }
            interfaceC2264641Ddj7.showLoadMoreLoading();
        }
    }
}
