package Y;

import X.C085R;
import X.C1079690e5s;
import X.C1170750gSk;
import X.C1181130gjU;
import X.C1181640gkJ;
import X.C1181820gkb;
import X.C1181850gke;
import X.C1182980gmT;
import X.C1183940go1;
import X.C1184670gpC;
import X.C1184690gpE;
import X.C1184720gpH;
import X.C1196770h8i;
import X.C2065307wG;
import X.C901790ZJe;
import X.InterfaceC1170000gRX;
import X.InterfaceC1181730gkS;
import X.InterfaceC1181780gkX;
import X.InterfaceC1181790gkY;
import android.net.Uri;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.mime.TypedInput;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.discover.absettings.SearchCommonCoreOptExp;
import com.ss.android.ugc.aweme.discover.metrics.SearchResultShowEvent;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.LoadState;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType;
import com.ss.android.ugc.aweme.search.common.result.request.ECSearchRequestViewModel;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.synthesis.SearchSynthesisFragment;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import java.io.InputStream;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import okio.Okio;

/* loaded from: classes20.dex */
public class AContinuationS189S0300000_26 implements Continuation {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // bolts.Continuation
    public final Object then(Task task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            case 2:
                return then$2(this, task);
            case 3:
                return then$3(this, task);
            case 4:
                return then$4(this, task);
            case 5:
                return then$5(this, task);
            case 6:
                return then$6(this, task);
            case 7:
                return then$7(this, task);
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object then$5(AContinuationS189S0300000_26 aContinuationS189S0300000_26, Task task) {
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        ((BulletContainerView) aContinuationS189S0300000_26.l0).bind("search_synthesis");
        C2065307wG.LIZIZ(System.currentTimeMillis(), "start_search");
        Uri uri = (Uri) ((Ref.ObjectRef) aContinuationS189S0300000_26.l1).element;
        if (uri == null) {
            return null;
        }
        BulletContainerView bulletContainerView = (BulletContainerView) aContinuationS189S0300000_26.l0;
        SearchSynthesisFragment searchSynthesisFragment = (SearchSynthesisFragment) aContinuationS189S0300000_26.l2;
        ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
        contextProviderFactory.registerHolder(InterfaceC1170000gRX.class, new InterfaceC1170000gRX() { // from class: X.0gRm
            @Override // X.InterfaceC1170000gRX
            public final Map<String, String> LIZ() {
                return linkedHashMap;
            }
        });
        bulletContainerView.loadUri(uri, null, contextProviderFactory, searchSynthesisFragment);
        return uri;
    }

    public static final Object then$0(AContinuationS189S0300000_26 aContinuationS189S0300000_26, Task task) {
        if (task != null) {
            if (task.isFaulted()) {
                C1183940go1 c1183940go1 = (C1183940go1) aContinuationS189S0300000_26.l0;
                Exception error = task.getError();
                if (error == null) {
                    error = new Exception("task.isFaulted");
                }
                c1183940go1.LIZIZ(error);
            } else if (task.isCancelled()) {
                C1183940go1 c1183940go12 = (C1183940go1) aContinuationS189S0300000_26.l0;
                Exception error2 = task.getError();
                if (error2 == null) {
                    error2 = new Exception("task.isCancelled");
                }
                c1183940go12.LIZIZ(error2);
            } else {
                TypedInput typedInput = (TypedInput) ((Task) aContinuationS189S0300000_26.l1).getResult();
                if (typedInput == null) {
                    ((C1183940go1) aContinuationS189S0300000_26.l0).LIZIZ(new Exception("response is null"));
                } else {
                    InputStream inputStreamIn = typedInput.in();
                    Intrinsics.checkNotNullExpressionValue(inputStreamIn, "in(...)");
                    ((Function1) aContinuationS189S0300000_26.l2).invoke(Okio.buffer(Okio.source(inputStreamIn)));
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object then$1(AContinuationS189S0300000_26 aContinuationS189S0300000_26, Task task) {
        if (task.isCancelled()) {
            SearchResultShowEvent searchResultShowEvent = (SearchResultShowEvent) aContinuationS189S0300000_26.l0;
            searchResultShowEvent.LJIJ();
            searchResultShowEvent.LJIILIIL("task.isCancelled");
            searchResultShowEvent.LJI();
            InterfaceC1181780gkX interfaceC1181780gkX = (InterfaceC1181780gkX) aContinuationS189S0300000_26.l1;
            interfaceC1181780gkX.LIZJ();
            interfaceC1181780gkX.LIZ();
        } else if (task.isFaulted()) {
            SearchResultShowEvent searchResultShowEvent2 = (SearchResultShowEvent) aContinuationS189S0300000_26.l0;
            searchResultShowEvent2.LJIJ();
            searchResultShowEvent2.LJIILLIIL(task.getError());
            searchResultShowEvent2.LJI();
            InterfaceC1181780gkX interfaceC1181780gkX2 = (InterfaceC1181780gkX) aContinuationS189S0300000_26.l1;
            interfaceC1181780gkX2.LIZJ();
            interfaceC1181780gkX2.LIZIZ(1);
        } else {
            SearchResultShowEvent searchResultShowEvent3 = (SearchResultShowEvent) aContinuationS189S0300000_26.l0;
            searchResultShowEvent3.LJJJ();
            searchResultShowEvent3.LJIJ();
            InterfaceC1181780gkX interfaceC1181780gkX3 = (InterfaceC1181780gkX) aContinuationS189S0300000_26.l1;
            interfaceC1181780gkX3.LIZJ();
            interfaceC1181780gkX3.LIZIZ(0);
        }
        if (((C1181640gkJ) aContinuationS189S0300000_26.l2).a) {
            return null;
        }
        return task;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object then$3(AContinuationS189S0300000_26 aContinuationS189S0300000_26, Task task) {
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aContinuationS189S0300000_26.l0;
        T t2 = objectRef.element;
        ECSearchRequestViewModel eCSearchRequestViewModel = (ECSearchRequestViewModel) aContinuationS189S0300000_26.l1;
        C1181820gkb c1181820gkb = (C1181820gkb) aContinuationS189S0300000_26.l2;
        Task task2 = (Task) t2;
        if (task2.isCancelled()) {
            InterfaceC1181790gkY interfaceC1181790gkYBl1 = eCSearchRequestViewModel.bl1();
            if (interfaceC1181790gkYBl1 != null) {
                interfaceC1181790gkYBl1.onRefreshEnd();
            }
            C1181130gjU.LIZIZ("ECSearchRequest", "chunk request task is Cancelled", null);
        } else if (task2.isFaulted()) {
            InterfaceC1181790gkY interfaceC1181790gkYBl12 = eCSearchRequestViewModel.bl1();
            if (interfaceC1181790gkYBl12 != null) {
                interfaceC1181790gkYBl12.onRefreshEnd();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("chunk request task is Faulted, errorMsg = ");
            sb.append(C1079690e5s.LIZIZ(((Task) objectRef.element).getError()));
            C1181130gjU.LIZIZ("ECSearchRequest", StringBuilderCache.release(sb), null);
            c1181820gkb.onFailed(((Task) objectRef.element).getError());
        } else if (task2.isCompleted()) {
            InterfaceC1181790gkY interfaceC1181790gkYBl13 = eCSearchRequestViewModel.bl1();
            if (interfaceC1181790gkYBl13 != null) {
                interfaceC1181790gkYBl13.onRefreshEnd();
            }
            C1181130gjU.LIZ("ECSearchRequest", "chunk request task is Completed");
        }
        eCSearchRequestViewModel.f.set(false);
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object then$4(AContinuationS189S0300000_26 aContinuationS189S0300000_26, Task task) {
        InterfaceC1181790gkY interfaceC1181790gkYBl1;
        String strLIZIZ;
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aContinuationS189S0300000_26.l0;
        T t2 = objectRef.element;
        ECSearchRequestViewModel eCSearchRequestViewModel = (ECSearchRequestViewModel) aContinuationS189S0300000_26.l1;
        SearchResultParam searchResultParam = (SearchResultParam) aContinuationS189S0300000_26.l2;
        Task task2 = (Task) t2;
        if (task2.isCancelled()) {
            InterfaceC1181790gkY interfaceC1181790gkYBl12 = eCSearchRequestViewModel.bl1();
            if (interfaceC1181790gkYBl12 != null) {
                interfaceC1181790gkYBl12.onRefreshEnd();
            }
        } else if (task2.isFaulted()) {
            InterfaceC1181790gkY interfaceC1181790gkYBl13 = eCSearchRequestViewModel.bl1();
            if (interfaceC1181790gkYBl13 != null) {
                interfaceC1181790gkYBl13.onRefreshEnd();
            }
            InterfaceC1181730gkS interfaceC1181730gkS = eCSearchRequestViewModel.j;
            if (interfaceC1181730gkS != null) {
                Exception error = ((Task) objectRef.element).getError();
                if (error != null) {
                    strLIZIZ = C1079690e5s.LIZIZ(error);
                } else {
                    strLIZIZ = null;
                }
                interfaceC1181730gkS.LJI(1, -10086, strLIZIZ, null, searchResultParam, ((Task) objectRef.element).getError());
            }
        } else if (task2.isCompleted() && (interfaceC1181790gkYBl1 = eCSearchRequestViewModel.bl1()) != null) {
            interfaceC1181790gkYBl1.onRefreshEnd();
        }
        eCSearchRequestViewModel.f.set(false);
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object then$6(AContinuationS189S0300000_26 aContinuationS189S0300000_26, Task task) {
        WeakHandler weakHandler = ((C901790ZJe) aContinuationS189S0300000_26.l0).mHandler;
        if (((Task) ((Ref.ObjectRef) aContinuationS189S0300000_26.l1).element).isCancelled()) {
            C1182980gmT c1182980gmT = C1182980gmT.LIZ;
            SearchResultShowEvent searchResultShowEventLJIIIIZZ = C1182980gmT.LJIIIIZZ(((C901790ZJe) aContinuationS189S0300000_26.l0).b);
            searchResultShowEventLJIIIIZZ.LJIJ();
            searchResultShowEventLJIIIIZZ.LJIILIIL("task.isCancelled");
            searchResultShowEventLJIIIIZZ.LJI();
            C1170750gSk c1170750gSk = ((C1181850gke) aContinuationS189S0300000_26.l2).LJ;
            c1170750gSk.LJI = true;
            c1170750gSk.LIZ();
            return null;
        }
        if (!((Task) ((Ref.ObjectRef) aContinuationS189S0300000_26.l1).element).isFaulted()) {
            return null;
        }
        ((C1181850gke) aContinuationS189S0300000_26.l2).onFailed(((Task) ((Ref.ObjectRef) aContinuationS189S0300000_26.l1).element).getError());
        return null;
    }

    public static final Object then$2(AContinuationS189S0300000_26 aContinuationS189S0300000_26, Task task) {
        int iIntValue;
        FeedModel feedModel;
        Integer statusCode;
        C1184720gpH c1184720gpH = new C1184720gpH((RequestType) aContinuationS189S0300000_26.l0, task.getResult(), (C1184690gpE) aContinuationS189S0300000_26.l1);
        try {
            if (task.isFaulted()) {
                ((C1184670gpC) aContinuationS189S0300000_26.l2).LJI((RequestType) aContinuationS189S0300000_26.l0, LoadState.ERROR, (C1184690gpE) aContinuationS189S0300000_26.l1, null, task.getError());
            } else {
                Object result = task.getResult();
                if ((result instanceof FeedModel) && (feedModel = (FeedModel) result) != null && (statusCode = feedModel.getStatusCode()) != null) {
                    iIntValue = statusCode.intValue();
                } else {
                    iIntValue = 0;
                }
                C1184670gpC c1184670gpC = (C1184670gpC) aContinuationS189S0300000_26.l2;
                if (c1184670gpC.LJFF && iIntValue != 0) {
                    c1184670gpC.LJI((RequestType) aContinuationS189S0300000_26.l0, LoadState.ERROR, (C1184690gpE) aContinuationS189S0300000_26.l1, null, new ApiServerException(iIntValue));
                } else {
                    Iterator it = c1184670gpC.LJII.iterator();
                    while (it.hasNext()) {
                        ((C085R) it.next()).onChanged(c1184720gpH);
                    }
                    Lazy lazy = SearchCommonCoreOptExp.LIZ;
                    if (((Boolean) lazy.getValue()).booleanValue()) {
                        C1196770h8i.LJ(((C1184670gpC) aContinuationS189S0300000_26.l2).LJI, c1184720gpH);
                    }
                    ((C1184670gpC) aContinuationS189S0300000_26.l2).LJI((RequestType) aContinuationS189S0300000_26.l0, LoadState.SUCCESS, (C1184690gpE) aContinuationS189S0300000_26.l1, c1184720gpH, null);
                    if (!((Boolean) lazy.getValue()).booleanValue()) {
                        C1196770h8i.LJ(((C1184670gpC) aContinuationS189S0300000_26.l2).LJI, c1184720gpH);
                    }
                }
            }
            ((C1184670gpC) aContinuationS189S0300000_26.l2).LIZJ = null;
            return Unit.INSTANCE;
        } catch (Throwable th) {
            ((C1184670gpC) aContinuationS189S0300000_26.l2).LIZJ = null;
            throw th;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0183  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object then$7(Y.AContinuationS189S0300000_26 r7, bolts.Task r8) {
        /*
            Method dump skipped, instructions count: 578
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AContinuationS189S0300000_26.then$7(Y.AContinuationS189S0300000_26, bolts.Task):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AContinuationS189S0300000_26(Object obj, BulletContainerView bulletContainerView, Ref.ObjectRef<Uri> objectRef, SearchSynthesisFragment searchSynthesisFragment) {
        this.$t = searchSynthesisFragment;
        this.l0 = obj;
        this.l1 = bulletContainerView;
        this.l2 = objectRef;
    }
}
