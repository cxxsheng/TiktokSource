package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DaG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2262491DaG implements InterfaceC1023640cdT<Aweme> {
    public final Function0<Boolean> a;
    public C2262441DaB b;
    public InterfaceC2262781Daj c;

    @Override // X.InterfaceC1023640cdT
    public final /* synthetic */ void onItemDeletedNew(int i, String str) {
    }

    @Override // X.InterfaceC1023640cdT
    public final /* synthetic */ boolean onItemInsertedNew(C21012084x c21012084x) {
        return false;
    }

    public final boolean isLoading() {
        C2262441DaB c2262441DaB = this.b;
        if (c2262441DaB != null) {
            return c2262441DaB.isLoading();
        }
        return false;
    }

    @Override // X.InterfaceC410620Fwf
    public final void onSuccess() {
        Integer numValueOf;
        InterfaceC2262781Daj interfaceC2262781Daj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("profile aweme list presenter 2 onsuccess type:");
        C2262441DaB c2262441DaB = this.b;
        FeedItemList data = null;
        List<Aweme> items = null;
        if (c2262441DaB != null) {
            numValueOf = Integer.valueOf(c2262441DaB.getListQueryType());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        PandaLog.LIZLLL("PostTabFragment2TAG", StringBuilderCache.release(sb));
        C2262441DaB c2262441DaB2 = this.b;
        if (c2262441DaB2 != null) {
            Integer numValueOf2 = Integer.valueOf(c2262441DaB2.getListQueryType());
            int i = 0;
            boolean zIsHasMore = false;
            if (numValueOf2 != null) {
                if (numValueOf2.intValue() == 1) {
                    C2262441DaB c2262441DaB3 = this.b;
                    if (c2262441DaB3 != null && c2262441DaB3.isDataEmpty()) {
                        InterfaceC2262781Daj interfaceC2262781Daj2 = this.c;
                        if (interfaceC2262781Daj2 != null) {
                            interfaceC2262781Daj2.showLoadEmpty();
                            return;
                        }
                        return;
                    }
                    InterfaceC2262781Daj interfaceC2262781Daj3 = this.c;
                    if (interfaceC2262781Daj3 == null) {
                        return;
                    }
                    C2262441DaB c2262441DaB4 = this.b;
                    if (c2262441DaB4 != null) {
                        items = c2262441DaB4.getItems();
                    }
                    C2262441DaB c2262441DaB5 = this.b;
                    if (c2262441DaB5 != null) {
                        zIsHasMore = c2262441DaB5.isHasMore();
                    }
                    interfaceC2262781Daj3.onRefreshResult(items, zIsHasMore);
                    return;
                }
                if (numValueOf2.intValue() != 4 || (interfaceC2262781Daj = this.c) == null) {
                    return;
                }
                C2262441DaB c2262441DaB6 = this.b;
                if (c2262441DaB6 != null) {
                    data = c2262441DaB6.getData();
                }
                C2262441DaB c2262441DaB7 = this.b;
                if (c2262441DaB7 != null) {
                    i = c2262441DaB7.g;
                }
                interfaceC2262781Daj.Zb(data, i);
            }
        }
    }

    @Override // X.InterfaceC1023640cdT
    public final void onDelete(C083W c083w) {
        InterfaceC2262781Daj interfaceC2262781Daj = this.c;
        if (interfaceC2262781Daj != null) {
            interfaceC2262781Daj.onDelete(c083w);
        }
    }

    @Override // X.InterfaceC1023640cdT
    public final void onItemChanged(int i) {
        InterfaceC2262781Daj interfaceC2262781Daj = this.c;
        if (interfaceC2262781Daj != null) {
            interfaceC2262781Daj.onItemChanged(i);
        }
    }

    @Override // X.InterfaceC1023640cdT
    public final void onItemDeleted(int i) {
        InterfaceC2262781Daj interfaceC2262781Daj = this.c;
        if (interfaceC2262781Daj != null) {
            interfaceC2262781Daj.onItemDeleted(i);
        }
    }

    public C2262491DaG(Function0<Boolean> isMyselfLambda) {
        Intrinsics.checkNotNullParameter(isMyselfLambda, "isMyselfLambda");
        this.a = isMyselfLambda;
    }

    public final void LIZ(int i) {
        Integer numValueOf;
        InterfaceC2262781Daj interfaceC2262781Daj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendRequest() queryType: ");
        sb.append(i);
        PandaLog.LIZLLL("PostTabFragment2TAG", StringBuilderCache.release(sb));
        if (!isLoading()) {
            C2262441DaB c2262441DaB = this.b;
            if (c2262441DaB != null) {
                c2262441DaB.sendRequest(Integer.valueOf(i));
            }
            C2262441DaB c2262441DaB2 = this.b;
            if (c2262441DaB2 != null && (numValueOf = Integer.valueOf(c2262441DaB2.getListQueryType())) != null) {
                if (numValueOf.intValue() == 1) {
                    InterfaceC2262781Daj interfaceC2262781Daj2 = this.c;
                    if (interfaceC2262781Daj2 != null) {
                        interfaceC2262781Daj2.showLoading();
                        return;
                    }
                    return;
                }
                if (numValueOf.intValue() != 4 || (interfaceC2262781Daj = this.c) == null) {
                    return;
                }
                interfaceC2262781Daj.showLoadMoreLoading();
            }
        }
    }

    @Override // X.InterfaceC410620Fwf
    public final void onFailed(Exception exc) {
        Integer numValueOf;
        InterfaceC2262781Daj interfaceC2262781Daj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("profile aweme list presenter 2 onFailed type:");
        C2262441DaB c2262441DaB = this.b;
        Integer numValueOf2 = null;
        if (c2262441DaB != null) {
            numValueOf2 = Integer.valueOf(c2262441DaB.getListQueryType());
        }
        sb.append(numValueOf2);
        PandaLog.LIZLLL("PostTabFragment2TAG", StringBuilderCache.release(sb));
        C2262441DaB c2262441DaB2 = this.b;
        if (c2262441DaB2 != null && (numValueOf = Integer.valueOf(c2262441DaB2.getListQueryType())) != null) {
            if (numValueOf.intValue() == 1) {
                InterfaceC2262781Daj interfaceC2262781Daj2 = this.c;
                if (interfaceC2262781Daj2 != null) {
                    interfaceC2262781Daj2.showLoadError(exc);
                    return;
                }
                return;
            }
            if (numValueOf.intValue() != 4 || (interfaceC2262781Daj = this.c) == null) {
                return;
            }
            interfaceC2262781Daj.showLoadMoreError(exc);
        }
    }

    @Override // X.InterfaceC1023640cdT
    public final void onItemInserted(List<Aweme> list, int i) {
        InterfaceC2262781Daj interfaceC2262781Daj = this.c;
        if (interfaceC2262781Daj != null) {
            interfaceC2262781Daj.onItemInserted(list, i);
        }
    }
}
