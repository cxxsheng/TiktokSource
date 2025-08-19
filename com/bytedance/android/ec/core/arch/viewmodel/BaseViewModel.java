package com.bytedance.android.ec.core.arch.viewmodel;

import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.async.DisposableScope;
import com.bytedance.android.ec.core.async.IDisposableScope;
import com.bytedance.android.ec.core.event.EventActionImpl;
import com.bytedance.android.ec.core.event.IEventAction;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public class BaseViewModel extends QViewModel implements IDisposableScope, IEventAction {
    public final DisposableScope disposableContext;
    public final IEventAction eventAction;

    @Override // com.bytedance.android.ec.core.async.IDisposableScope, X.InterfaceC325100Ci1
    public Disposable add(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        this.disposableContext.add(disposable);
        return disposable;
    }

    @Override // com.bytedance.android.ec.core.event.IEventAction
    public void appendEventParams(Map<String, String> paramsMap) {
        Intrinsics.checkNotNullParameter(paramsMap, "paramsMap");
        this.eventAction.appendEventParams(paramsMap);
    }

    @Override // com.bytedance.android.ec.core.event.IEventAction
    public void appendEventParams(Pair<String, String>... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.eventAction.appendEventParams(params);
    }

    @Override // com.bytedance.android.ec.core.event.IEventAction
    public void bindMonitorId(Long l) {
        this.eventAction.bindMonitorId(l);
    }

    @Override // com.bytedance.android.ec.core.async.IDisposableScope
    public void clearDisposable() {
        this.disposableContext.clearDisposable();
    }

    @Override // com.bytedance.android.ec.core.event.IEventAction
    public void clearEventParams() {
        this.eventAction.clearEventParams();
    }

    @Override // com.bytedance.android.ec.core.async.IDisposableScope
    public CompositeDisposable compositeDisposable() {
        return this.disposableContext.compositeDisposable();
    }

    @Override // com.bytedance.android.ec.core.event.IEventAction
    public void doAnyEventAction(String actionName, Map<String, ? extends Object> map, Pair<String, ? extends Object>... params) {
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        Intrinsics.checkNotNullParameter(params, "params");
        this.eventAction.doAnyEventAction(actionName, map, params);
    }

    @Override // com.bytedance.android.ec.core.event.IEventAction
    public void doAnyEventActionWithBtm(String btm, PageFinder pageFinder, String actionName, Map<String, ? extends Object> map, Pair<String, ? extends Object>... params) {
        Intrinsics.checkNotNullParameter(btm, "btm");
        Intrinsics.checkNotNullParameter(pageFinder, "pageFinder");
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        Intrinsics.checkNotNullParameter(params, "params");
        this.eventAction.doAnyEventActionWithBtm(btm, pageFinder, actionName, map, params);
    }

    @Override // com.bytedance.android.ec.core.event.IEventAction
    public void doEventAction(String actionName, String str, PageFinder pageFinder, Map<String, String> paramMap) {
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        Intrinsics.checkNotNullParameter(paramMap, "paramMap");
        this.eventAction.doEventAction(actionName, str, pageFinder, paramMap);
    }

    @Override // com.bytedance.android.ec.core.event.IEventAction
    public void doEventAction(String actionName, String str, PageFinder pageFinder, Pair<String, String>... params) {
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        Intrinsics.checkNotNullParameter(params, "params");
        this.eventAction.doEventAction(actionName, str, pageFinder, params);
    }

    @Override // com.bytedance.android.ec.core.event.IEventAction
    public void doEventAction(String actionName, Map<String, String> map, Pair<String, String>... params) {
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        Intrinsics.checkNotNullParameter(params, "params");
        this.eventAction.doEventAction(actionName, map, params);
    }

    @Override // com.bytedance.android.ec.core.event.IEventAction
    public void doEventAction(String actionName, Pair<String, String>... params) {
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        Intrinsics.checkNotNullParameter(params, "params");
        this.eventAction.doEventAction(actionName, params);
    }

    @Override // com.bytedance.android.ec.core.event.IEventAction
    public Map<String, String> getBaseParams() {
        return this.eventAction.getBaseParams();
    }

    @Override // com.bytedance.android.ec.core.event.IEventAction
    public String getBaseParamsJson() {
        return this.eventAction.getBaseParamsJson();
    }

    @Override // com.bytedance.android.ec.core.event.IEventAction
    public void initEventContext(Map<String, String> paramsMap) {
        Intrinsics.checkNotNullParameter(paramsMap, "paramsMap");
        this.eventAction.initEventContext(paramsMap);
    }

    @Override // com.bytedance.android.ec.core.event.IEventAction
    public void initEventContext(Pair<String, String>... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.eventAction.initEventContext(params);
    }

    @Override // com.bytedance.android.ec.core.async.IDisposableScope
    public void remove(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        this.disposableContext.remove(disposable);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel, androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        clearDisposable();
    }

    public BaseViewModel() {
        this(new DisposableScope(), new EventActionImpl(null, 1, null));
    }

    public BaseViewModel(DisposableScope disposableContext, IEventAction eventAction) {
        Intrinsics.checkNotNullParameter(disposableContext, "disposableContext");
        Intrinsics.checkNotNullParameter(eventAction, "eventAction");
        this.disposableContext = disposableContext;
        this.eventAction = eventAction;
    }
}
