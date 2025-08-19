package X;

import Y.AConsumerS129S0100000_42;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.school.select.biz.SelectSchoolModel;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16NG, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16NG implements C16ND, ByteXGenericLifecycleObserver {
    public final SelectSchoolModel a;
    public final CompositeDisposable b;
    public C16NM c;
    public PublishSubject<String> d;
    public boolean e;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @Override // X.C16ND
    public final void LIZLLL() {
        C16NM c16nm = this.c;
        if (c16nm != null) {
            c16nm.onError();
        }
    }

    public C16NG() {
        SelectSchoolModel selectSchoolModel = new SelectSchoolModel();
        this.a = selectSchoolModel;
        this.b = new CompositeDisposable();
        Double dValueOf = Double.valueOf(0.0d);
        new Pair(dValueOf, dValueOf);
        selectSchoolModel.LJFF = this;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        this.b.dispose();
        SelectSchoolModel selectSchoolModel = this.a;
        selectSchoolModel.getClass();
        EventBusWrapper.unregister(selectSchoolModel);
        selectSchoolModel.LIZ.dispose();
    }

    @Override // X.C16ND
    public final void LIZ(List<C1016000cR9> list, boolean z) {
        C16NM c16nm = this.c;
        if (c16nm != null) {
            c16nm.LIZIZ(list, z);
        }
    }

    public final void LJ(double d, double d2) {
        new Pair(Double.valueOf(d), Double.valueOf(d2));
        SelectSchoolModel selectSchoolModel = this.a;
        Pair<Double, Double> pair = new Pair<>(Double.valueOf(d), Double.valueOf(d2));
        selectSchoolModel.getClass();
        selectSchoolModel.LJ = pair;
    }

    public static boolean LIZJ(C16NG c16ng, String str) {
        Observable<String> observableThrottleLast;
        Disposable disposableSubscribe;
        c16ng.getClass();
        if (!NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
            C16NM c16nm = c16ng.c;
            if (c16nm != null) {
                c16nm.onError();
                return false;
            }
            return false;
        }
        if (c16ng.d == null) {
            PublishSubject<String> publishSubjectCreate = PublishSubject.create();
            c16ng.d = publishSubjectCreate;
            if (publishSubjectCreate != null && (observableThrottleLast = publishSubjectCreate.throttleLast(500L, TimeUnit.MILLISECONDS)) != null && (disposableSubscribe = observableThrottleLast.subscribe(new AConsumerS129S0100000_42((Function1) new ALambdaS926S0100000_42(c16ng, 476), 89))) != null) {
                c16ng.b.add(disposableSubscribe);
            }
        }
        PublishSubject<String> publishSubject = c16ng.d;
        if (publishSubject != null) {
            publishSubject.onNext(str);
            return true;
        }
        return true;
    }

    @Override // X.C16ND
    public final void LIZIZ(List<C1016000cR9> list, boolean z) {
        List arrayList;
        if (list == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) list)) == null) {
            arrayList = new ArrayList();
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            InterfaceC1381205Lz interfaceC1381205Lz = (InterfaceC1381205Lz) next;
            if ((interfaceC1381205Lz instanceof C1016000cR9) && Intrinsics.areEqual(((C1016000cR9) interfaceC1381205Lz).LIZIZ(), "nearby_school_holder")) {
                if (next != null) {
                    int iIndexOf = arrayList.indexOf(next);
                    arrayList.remove(next);
                    arrayList.add(iIndexOf, new InterfaceC1381205Lz() { // from class: X.16NO
                        @Override // X.InterfaceC1381205Lz
                        public final int getType() {
                            return 4;
                        }
                    });
                }
            }
        }
        if (this.e && !SimpleLocationHelper.Companion.isLocationEnabled() && !z) {
            arrayList.add(new InterfaceC1381205Lz() { // from class: X.16NN
                @Override // X.InterfaceC1381205Lz
                public final int getType() {
                    return 2;
                }
            });
        }
        if (this.e) {
            arrayList.add(0, new InterfaceC1381205Lz() { // from class: X.16NP
                @Override // X.InterfaceC1381205Lz
                public final int getType() {
                    return 3;
                }
            });
        }
        C16NM c16nm = this.c;
        if (c16nm != null) {
            c16nm.LIZLLL(CollectionsKt___CollectionsKt.toList(arrayList), z);
        }
    }
}
