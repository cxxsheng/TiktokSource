package X;

import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.arch.viewmodel.QStateViewModel;
import com.bytedance.android.ec.core.async.DisposableScope;
import com.bytedance.android.ec.core.async.IDisposableScope;
import com.bytedance.android.ec.core.event.IEventAction;
import com.bytedance.android.ec.store.product.EventActionImplOpt;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.Arrays;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nvd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public class C613820Nvd extends QStateViewModel<C613830Nve> implements IDisposableScope, IEventAction {
    public final DisposableScope d;
    public final IEventAction e;

    public C613820Nvd() {
        this(0);
    }

    @Override // com.bytedance.android.ec.core.async.IDisposableScope, X.InterfaceC325100Ci1
    public final Disposable add(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        this.d.add(disposable);
        return disposable;
    }

    @Override // com.bytedance.android.ec.core.event.IEventAction
    public final void appendEventParams(Map<String, String> paramsMap) {
        Intrinsics.checkNotNullParameter(paramsMap, "paramsMap");
        this.e.appendEventParams(paramsMap);
    }

    @Override // com.bytedance.android.ec.core.event.IEventAction
    public final void appendEventParams(Pair<String, String>... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.e.appendEventParams(params);
    }

    @Override // com.bytedance.android.ec.core.event.IEventAction
    public final void bindMonitorId(Long l) {
        this.e.bindMonitorId(l);
    }

    @Override // com.bytedance.android.ec.core.async.IDisposableScope
    public final void clearDisposable() {
        this.d.clearDisposable();
    }

    @Override // com.bytedance.android.ec.core.event.IEventAction
    public final void clearEventParams() {
        this.e.clearEventParams();
    }

    @Override // com.bytedance.android.ec.core.async.IDisposableScope
    public final CompositeDisposable compositeDisposable() {
        return this.d.compositeDisposable();
    }

    @Override // com.bytedance.android.ec.core.event.IEventAction
    public final void doAnyEventAction(String actionName, Map<String, ? extends Object> map, Pair<String, ? extends Object>... params) {
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        Intrinsics.checkNotNullParameter(params, "params");
        this.e.doAnyEventAction(actionName, map, params);
    }

    @Override // com.bytedance.android.ec.core.event.IEventAction
    public final void doAnyEventActionWithBtm(String btm, PageFinder pageFinder, String actionName, Map<String, ? extends Object> map, Pair<String, ? extends Object>... params) {
        Intrinsics.checkNotNullParameter(btm, "btm");
        Intrinsics.checkNotNullParameter(pageFinder, "pageFinder");
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        Intrinsics.checkNotNullParameter(params, "params");
        this.e.doAnyEventActionWithBtm(btm, pageFinder, actionName, map, params);
    }

    @Override // com.bytedance.android.ec.core.event.IEventAction
    public final void doEventAction(String actionName, String str, PageFinder pageFinder, Map<String, String> paramMap) {
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        Intrinsics.checkNotNullParameter(paramMap, "paramMap");
        this.e.doEventAction(actionName, str, pageFinder, paramMap);
    }

    @Override // com.bytedance.android.ec.core.event.IEventAction
    public final void doEventAction(String actionName, String str, PageFinder pageFinder, Pair<String, String>... params) {
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        Intrinsics.checkNotNullParameter(params, "params");
        this.e.doEventAction(actionName, str, pageFinder, params);
    }

    @Override // com.bytedance.android.ec.core.event.IEventAction
    public final void doEventAction(String actionName, Map<String, String> map, Pair<String, String>... params) {
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        Intrinsics.checkNotNullParameter(params, "params");
        this.e.doEventAction(actionName, map, params);
    }

    @Override // com.bytedance.android.ec.core.event.IEventAction
    public final void doEventAction(String actionName, Pair<String, String>... params) {
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        Intrinsics.checkNotNullParameter(params, "params");
        this.e.doEventAction(actionName, params);
    }

    @Override // com.bytedance.android.ec.core.event.IEventAction
    public final Map<String, String> getBaseParams() {
        return this.e.getBaseParams();
    }

    @Override // com.bytedance.android.ec.core.event.IEventAction
    public final String getBaseParamsJson() {
        return this.e.getBaseParamsJson();
    }

    @Override // com.bytedance.android.ec.core.event.IEventAction
    public final void initEventContext(Map<String, String> paramsMap) {
        Intrinsics.checkNotNullParameter(paramsMap, "paramsMap");
        this.e.initEventContext(paramsMap);
    }

    @Override // com.bytedance.android.ec.core.event.IEventAction
    public final void initEventContext(Pair<String, String>... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.e.initEventContext(params);
    }

    @Override // com.bytedance.android.ec.core.async.IDisposableScope
    public final void remove(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        this.d.remove(disposable);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel, androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        clearDisposable();
    }

    public C613820Nvd(int i) {
        DisposableScope disposableScope = new DisposableScope();
        EventActionImplOpt eventActionImplOpt = new EventActionImplOpt() { // from class: X.0DcL
            public Long c;

            @Override // com.bytedance.android.ec.store.product.EventActionImplOpt, com.bytedance.android.ec.core.event.IEventAction
            public final void bindMonitorId(Long l) {
                this.c = l;
            }

            @Override // com.bytedance.android.ec.store.product.EventActionImplOpt, com.bytedance.android.ec.core.event.IEventAction
            public final void doEventAction(String actionName, Pair<String, String>... params) {
                Intrinsics.checkNotNullParameter(actionName, "actionName");
                Intrinsics.checkNotNullParameter(params, "params");
                super.doEventAction(actionName, (Pair[]) Arrays.copyOf(params, params.length));
                C599500NWn c599500NWnLIZ = C0NVU.LIZ(this.c);
                if (c599500NWnLIZ != null) {
                    c599500NWnLIZ.onBizEvent(actionName, MapsKt__MapsKt.plus(MapsKt__MapsKt.toMap(params), LIZ()), null);
                }
            }

            @Override // com.bytedance.android.ec.store.product.EventActionImplOpt, com.bytedance.android.ec.core.event.IEventAction
            public final void doAnyEventAction(String actionName, Map<String, ? extends Object> map, Pair<String, ? extends Object>... params) {
                Intrinsics.checkNotNullParameter(actionName, "actionName");
                Intrinsics.checkNotNullParameter(params, "params");
                super.doAnyEventAction(actionName, map, (Pair[]) Arrays.copyOf(params, params.length));
                C599500NWn c599500NWnLIZ = C0NVU.LIZ(this.c);
                if (c599500NWnLIZ != null) {
                    if (map == null) {
                        map = MapsKt__MapsKt.emptyMap();
                    }
                    c599500NWnLIZ.onBizEvent(actionName, MapsKt__MapsKt.plus(MapsKt__MapsKt.plus(map, params), LIZ()), null);
                }
            }

            @Override // com.bytedance.android.ec.store.product.EventActionImplOpt, com.bytedance.android.ec.core.event.IEventAction
            public final void doEventAction(String actionName, Map<String, String> map, Pair<String, String>... params) {
                Intrinsics.checkNotNullParameter(actionName, "actionName");
                Intrinsics.checkNotNullParameter(params, "params");
                super.doEventAction(actionName, map, (Pair[]) Arrays.copyOf(params, params.length));
                C599500NWn c599500NWnLIZ = C0NVU.LIZ(this.c);
                if (c599500NWnLIZ != null) {
                    if (map == null) {
                        map = MapsKt__MapsKt.emptyMap();
                    }
                    c599500NWnLIZ.onBizEvent(actionName, MapsKt__MapsKt.plus(MapsKt__MapsKt.plus(map, params), LIZ()), null);
                }
            }
        };
        super(new InterfaceC374030Eek() { // from class: X.0Nve
        });
        this.d = disposableScope;
        this.e = eventActionImplOpt;
    }
}
