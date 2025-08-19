package com.bytedance.android.live.service;

import O.O;
import X.C1627510sLS;
import X.C294190BYg;
import X.C294220BYj;
import X.C8156030l;
import X.InterfaceC1591810rPs;
import X.InterfaceC957100au9;
import X.InterfaceC957230auM;
import Y.AActionS572S0100000_6;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.service.prerequest.PreRequestManager;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Completable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class ProfileOuterContext extends C1627510sLS implements InterfaceC957230auM, InterfaceC957100au9 {
    public final HashMap<String, C294220BYj> b;
    public final Lazy c;
    public final CompositeDisposable d;
    public final long e;
    public final Lazy f;
    public int g;
    public int h;

    @Override // X.InterfaceC957100au9
    public final int Tt0() {
        return this.h;
    }

    @Override // X.InterfaceC957100au9
    public final int getOpenPanelCount() {
        return this.g;
    }

    @Override // X.InterfaceC957100au9
    public final long vu() {
        return System.currentTimeMillis() - this.e;
    }

    @Override // X.InterfaceC957100au9
    public final PreRequestManager wu() {
        return (PreRequestManager) this.c.getValue();
    }

    @Override // X.InterfaceC957230auM
    public final boolean Od1() {
        C294190BYg c294190BYg = (C294190BYg) this.f.getValue();
        if (!c294190BYg.LIZJ && c294190BYg.LIZIZ) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC957230auM
    public final void QG0() {
        C294190BYg c294190BYg = (C294190BYg) this.f.getValue();
        if (!c294190BYg.LIZJ && c294190BYg.LIZIZ) {
            c294190BYg.LIZJ = true;
        }
    }

    @Override // X.InterfaceC957230auM
    public final void RS() {
        ALogger.i("ProfileOuterContext", "open transition dialog");
        RxBus.LIZJ().LIZ(new C8156030l(true));
    }

    @Override // X.InterfaceC957100au9
    public final void qt0(int i) {
        this.h = i;
    }

    @Override // X.InterfaceC957100au9
    public final void xr0(int i) {
        this.g = i;
    }

    @Override // X.InterfaceC957230auM
    public final void uJ(HSImageView hSImageView) {
        ((C294190BYg) this.f.getValue()).LIZ(hSImageView);
    }

    @Override // X.InterfaceC957230auM
    public final C294220BYj EV(String str) {
        if (TextUtils.isEmpty(str)) {
            Iterator<Map.Entry<String, C294220BYj>> it = this.b.entrySet().iterator();
            if (it.hasNext()) {
                return it.next().getValue();
            }
        }
        C294220BYj c294220BYj = this.b.get(str);
        if (c294220BYj == null) {
            return new C294220BYj("", "");
        }
        return c294220BYj;
    }

    public ProfileOuterContext(InterfaceC1591810rPs roomContext) {
        Disposable disposableSubscribe;
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        this.b = new HashMap<>();
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(roomContext, 168));
        this.c = lazy;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.d = compositeDisposable;
        this.e = System.currentTimeMillis();
        Completable completablePb = roomContext.Pb();
        if (completablePb != null && (disposableSubscribe = completablePb.subscribe(new AActionS572S0100000_6(this, 4))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, compositeDisposable);
        }
        ((PreRequestManager) lazy.getValue()).LIZIZ();
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(roomContext, 167));
    }

    @Override // X.InterfaceC957230auM
    public final void ya1(String uid, C294220BYj data) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(data, "data");
        this.b.clear();
        this.b.put(uid, data);
    }

    @Override // X.InterfaceC957230auM
    public final void oI0(Context context, String schema) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
        ALogger.i("ProfileOuterContext", O.C("prepare request, schema: ", schema));
        try {
            IBaseLiveActionHandler iBaseLiveActionHandler = (IBaseLiveActionHandler) ServiceManager.getService(IBaseLiveActionHandler.class);
            if (iBaseLiveActionHandler != null) {
                iBaseLiveActionHandler.handle(context, schema);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.se.pro161", "pre2tra6dire", "java/lang/Exception", ProfileManager.VERSION);
            SafetyGuard.ensureNotReachHere(e, "ProfileOuterContext prepareTransitionDialogRequest");
        }
    }
}
