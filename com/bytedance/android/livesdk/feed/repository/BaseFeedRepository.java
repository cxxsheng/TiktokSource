package com.bytedance.android.livesdk.feed.repository;

import X.C1606010rmm;
import X.C1636780saP;
import X.C286270B3u;
import X.InterfaceC2181301AIj;
import X.InterfaceC2284461ENd;
import X.InterfaceC2284511ENi;
import X.InterfaceC2284521ENj;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.core.monitor.BaseFeedMonitor;
import com.bytedance.android.livesdk.feed.ApiCallBack;
import com.bytedance.android.livesdk.feed.feed.FeedDataKey;
import com.bytedance.common.utility.NetworkUtils;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.subjects.PublishSubject;

/* loaded from: classes46.dex */
public abstract class BaseFeedRepository implements InterfaceC2284521ENj<FeedItem>, ApiCallBack, ByteXGenericLifecycleObserver {
    public final InterfaceC2284511ENi a;
    public final InterfaceC2181301AIj<FeedDataKey, FeedItem> c;
    public C286270B3u f;
    public final CompositeDisposable b = new CompositeDisposable();
    public final PublishSubject<ApiDataStatus> d = PublishSubject.create();
    public final PublishSubject<ApiDataStatus> e = PublishSubject.create();

    public enum ApiDataStatus {
        START,
        SUCCESS,
        FAIL
    }

    public abstract FeedDataKey LIZLLL();

    @Override // X.InterfaceC2284521ENj
    public InterfaceC2284461ENd<FeedItem> Mk() {
        return null;
    }

    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_CREATE) {
            registerFeedRepository();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            unRegisterFeedRepository();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public void registerFeedRepository() {
        if (LIZLLL() == null) {
            return;
        }
        this.a.LJII(LIZLLL(), this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void unRegisterFeedRepository() {
        if (this.a.LJIIIIZZ(LIZLLL(), this)) {
            clear();
            this.b.clear();
        }
    }

    public final void pW0(LifecycleOwner lifecycleOwner) {
        if (lifecycleOwner == null) {
            return;
        }
        lifecycleOwner.getLifecycle().addObserver(this);
    }

    public final void LIZIZ(ApiCallBack.ApiType apiType) {
        C286270B3u c286270B3u = new C286270B3u();
        this.f = c286270B3u;
        c286270B3u.LJIIZILJ();
        if (apiType == ApiCallBack.ApiType.REFRESH) {
            this.d.onNext(ApiDataStatus.START);
            return;
        }
        if (apiType != ApiCallBack.ApiType.LOAD_MORE) {
            return;
        }
        this.e.onNext(ApiDataStatus.START);
        C286270B3u c286270B3u2 = this.f;
        if (c286270B3u2 == null) {
            return;
        }
        c286270B3u2.LJIIZILJ();
    }

    public final void LIZJ(ApiCallBack.ApiType apiType) {
        if (apiType == ApiCallBack.ApiType.REFRESH) {
            this.d.onNext(ApiDataStatus.SUCCESS);
            C286270B3u c286270B3u = this.f;
            if (c286270B3u != null) {
                c286270B3u.LJIJI(C286270B3u.LIZLLL, BaseFeedMonitor.Scene.SERVICE_SCENE_DRAWER, BaseFeedMonitor.SubScene.SERVICE_SUB_SCENE_NONE);
                return;
            }
            return;
        }
        if (apiType != ApiCallBack.ApiType.LOAD_MORE) {
            return;
        }
        this.e.onNext(ApiDataStatus.SUCCESS);
        C286270B3u c286270B3u2 = this.f;
        if (c286270B3u2 == null) {
            return;
        }
        c286270B3u2.LJIJI(C286270B3u.LJ, BaseFeedMonitor.Scene.SERVICE_SCENE_DRAWER, BaseFeedMonitor.SubScene.SERVICE_SUB_SCENE_NONE);
    }

    public BaseFeedRepository(InterfaceC2284511ENi interfaceC2284511ENi, C1636780saP c1636780saP) {
        this.a = interfaceC2284511ENi;
        this.c = c1636780saP;
    }

    public final void LIZ(ApiCallBack.ApiType apiType, Throwable th) {
        if (apiType == ApiCallBack.ApiType.REFRESH) {
            this.d.onNext(ApiDataStatus.FAIL);
            if (this.f != null && NetworkUtils.isNetworkAvailable(C1606010rmm.LIZ)) {
                C286270B3u c286270B3u = this.f;
                String str = C286270B3u.LIZLLL;
                c286270B3u.getClass();
                c286270B3u.LJIJ(th, str, BaseFeedMonitor.Scene.SERVICE_SCENE_DRAWER, BaseFeedMonitor.SubScene.SERVICE_SUB_SCENE_NONE);
                return;
            }
            return;
        }
        if (apiType != ApiCallBack.ApiType.LOAD_MORE) {
            return;
        }
        this.e.onNext(ApiDataStatus.FAIL);
        if (this.f == null || !NetworkUtils.isNetworkAvailable(C1606010rmm.LIZ)) {
            return;
        }
        C286270B3u c286270B3u2 = this.f;
        String str2 = C286270B3u.LJ;
        c286270B3u2.getClass();
        c286270B3u2.LJIJ(th, str2, BaseFeedMonitor.Scene.SERVICE_SCENE_DRAWER, BaseFeedMonitor.SubScene.SERVICE_SUB_SCENE_NONE);
    }
}
