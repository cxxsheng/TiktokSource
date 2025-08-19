package com.bytedance.android.live.search.impl.search.viewmodel;

import X.C1606010rmm;
import X.C1606420rnR;
import X.C1637570sbg;
import X.C407690Frw;
import X.C407710Fry;
import X.C945080aal;
import X.C951570alE;
import X.InterfaceC1162204Zt;
import Y.AConsumerS117S0100000_30;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.livehostapi.platform.IHostUser;
import com.bytedance.android.livesdk.viewmodel.ListViewModel;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.ALambdaS155S1100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes25.dex */
public final class LiveSearchUserViewModel extends ListViewModel<User> {
    public static final /* synthetic */ KProperty<Object>[] k;
    public final Map<String, C407710Fry> h = new LinkedHashMap();
    public final C951570alE j = C1606420rnR.LIZ(this, "", AFLambdaS390S0000000_32.get$arr$(332));
    public final IHostUser i = C1606010rmm.LIZIZ.user();

    public final InterfaceC1162204Zt<String> hl1() {
        return (InterfaceC1162204Zt) this.j.LIZ(this, k[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(LiveSearchUserViewModel.class, "currentKeyword", "getCurrentKeyword()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl);
        k = new KProperty[]{propertyReference1Impl};
    }

    public final void loadMore() {
        long j;
        Observable<C407690Frw> observableSearchUserList;
        Disposable disposableSubscribe;
        bl1().LIZIZ(true);
        C407710Fry c407710Fry = (C407710Fry) ((LinkedHashMap) this.h).get(hl1().getValue());
        if (c407710Fry != null) {
            j = c407710Fry.LIZIZ;
        } else {
            j = 0;
        }
        IHostUser iHostUser = this.i;
        if (iHostUser != null && (observableSearchUserList = iHostUser.searchUserList(j, hl1().getValue(), 20, 1, 1, 0, "live_search_user")) != null) {
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Observable<R> observableCompose = observableSearchUserList.compose(new C945080aal());
            if (observableCompose != 0 && (disposableSubscribe = observableCompose.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 1011), 440), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 1012), 440))) != null) {
                Zk1(disposableSubscribe);
            }
        }
    }

    public final void tv() {
        Observable<C407690Frw> observableSearchUserList;
        Disposable disposableSubscribe;
        String value = hl1().getValue();
        cl1().LIZIZ(true);
        List mutableList = null;
        if (this.h.containsKey(value)) {
            C407710Fry c407710Fry = (C407710Fry) ((LinkedHashMap) this.h).get(value);
            if (c407710Fry != null) {
                List<User> list = c407710Fry.LIZ;
                if (list != null) {
                    mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
                }
                gl1(mutableList, c407710Fry.LIZJ);
                return;
            }
            return;
        }
        IHostUser iHostUser = this.i;
        if (iHostUser == null || (observableSearchUserList = iHostUser.searchUserList(0L, value, 20, 1, 1, 0, "live_search_user")) == null) {
            return;
        }
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Observable<R> observableCompose = observableSearchUserList.compose(new C945080aal());
        if (observableCompose == 0 || (disposableSubscribe = observableCompose.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS155S1100000_30(this, value, 19), 440), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 1013), 440))) == null) {
            return;
        }
        Zk1(disposableSubscribe);
    }
}
