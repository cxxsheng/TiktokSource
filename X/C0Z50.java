package X;

import X.AbstractC888670Yms;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0Z50, reason: invalid class name */
/* loaded from: classes15.dex */
public class C0Z50<T extends AbstractC888670Yms> extends C2244551CmQ<T, C0Z51> implements InterfaceC2387481IRj {
    public Function1<? super Boolean, Unit> a;

    @Override // X.C2244551CmQ
    public final void unBindView() {
        super.unBindView();
    }

    @Override // X.InterfaceC2387481IRj
    public final boolean isLoadingMore() {
        return isLoading();
    }

    @Override // X.InterfaceC2387481IRj
    public final boolean isRefreshing() {
        return isLoading();
    }

    @Override // X.C0LMX
    public final List<Aweme> getAwemeList() {
        T t2 = this.mModel;
        if (t2 instanceof C0LMX) {
            return ((C0LMX) t2).getAwemeList();
        }
        return null;
    }

    @Override // X.InterfaceC2387481IRj
    public final boolean hasMore() {
        T t2 = this.mModel;
        if (t2 == 0) {
            return false;
        }
        return ((AbstractC888670Yms) t2).isHasMore();
    }

    @Override // X.C2244551CmQ
    public final void showLoading() {
        K k;
        T t2 = this.mModel;
        if (t2 != 0 && (k = this.mView) != 0) {
            int i = ((AbstractC888670Yms) t2).a;
            if (i != 1) {
                if (i != 2) {
                    if (i == 4) {
                        ((C0Z51) k).showLoadMoreLoading();
                        return;
                    }
                    return;
                }
                ((C0Z51) k).showLoadLatestLoading();
                return;
            }
            ((C0Z51) k).showLoading();
        }
    }

    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
    public void onSuccess() {
        T t2 = this.mModel;
        if (t2 != 0 && this.mView != 0) {
            if (t2.getData() == null && ((AbstractC888670Yms) this.mModel).LJIIJJI() == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("mModel 或者 mModel数据为空, model = ");
                sb.append(this.mModel);
                onFailed(new Exception(StringBuilderCache.release(sb)));
                return;
            }
            T t3 = this.mModel;
            if (t3 instanceof C0LMX) {
                ((C0LMX) t3).getAwemeList();
            }
            AbstractC888670Yms abstractC888670Yms = (AbstractC888670Yms) this.mModel;
            int i = abstractC888670Yms.a;
            boolean z = true;
            if (i != 1) {
                if (i != 2) {
                    if ((i == 4 || i == 6) && abstractC888670Yms.LJIIJJI() != null) {
                        C0Z51 c0z51 = (C0Z51) this.mView;
                        C898510Z6o c898510Z6oLJIIJJI = ((AbstractC888670Yms) this.mModel).LJIIJJI();
                        if (!((AbstractC888670Yms) this.mModel).isHasMore() || ((AbstractC888670Yms) this.mModel).b) {
                            z = false;
                        }
                        c0z51.ED(z, c898510Z6oLJIIJJI);
                    }
                } else {
                    ((C0Z51) this.mView).Vf0(true ^ ((AbstractC888670Yms) this.mModel).b, abstractC888670Yms.LJIIJJI());
                }
            } else {
                ((C0Z51) this.mView).NV0(((AbstractC888670Yms) this.mModel).isHasMore(), abstractC888670Yms.getData());
            }
            Function1<? super Boolean, Unit> function1 = this.a;
            if (function1 != null) {
                function1.invoke(Boolean.TRUE);
                this.a = null;
                return;
            }
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("mModel 或者 mModel数据为空, model = ");
        sb2.append(this.mModel);
        onFailed(new Exception(StringBuilderCache.release(sb2)));
    }

    @Override // X.InterfaceC2387481IRj
    public final void LJJIL(Function1<? super Boolean, Unit> function1) {
        this.a = function1;
        sendRequest(1);
    }

    @Override // X.InterfaceC2387481IRj
    public final void LJIJJLI(Function1<? super Boolean, Unit> function1) {
        this.a = function1;
        sendRequest(4);
    }

    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
    public void onFailed(Exception exc) {
        String strO2;
        K k;
        K k2 = this.mView;
        if (k2 != 0 && (k2 instanceof InterfaceC1176160gbT)) {
            strO2 = ((InterfaceC1176160gbT) k2).o2();
        } else {
            strO2 = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strO2);
        sb.append(" loadData: onFailed");
        C1181120gjT.LIZJ("SearchLog", StringBuilderCache.release(sb), exc);
        T t2 = this.mModel;
        if (t2 != 0 && (k = this.mView) != 0) {
            int i = ((AbstractC888670Yms) t2).a;
            if (i != 1) {
                if (i != 2) {
                    if (i == 4) {
                        ((C0Z51) k).showLoadMoreError(exc);
                    }
                } else {
                    ((C0Z51) k).showLoadLatestError(exc);
                }
            } else {
                ((C0Z51) k).showLoadError(exc);
            }
            Function1<? super Boolean, Unit> function1 = this.a;
            if (function1 != null) {
                function1.invoke(Boolean.FALSE);
                this.a = null;
            }
        }
    }
}
