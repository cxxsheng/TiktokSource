package com.bytedance.android.live.revlink.link.biz.component;

import X.C17PT;
import X.C20895016iv;
import X.C20900316jm;
import X.C20903816kL;
import X.C21223317um;
import X.C658270Pl8;
import X.InterfaceC20901816k1;
import X.InterfaceC20981816wv;
import Y.AConsumerS128S0100000_41;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS132S0000000_41;
import Y.AObjectS134S0000000_43;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.revlink.impl.plantform.AnchorLinkUserCenterV2;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.revenue.platform.api.serialize.Json;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public /* synthetic */ class MultiForegroundComponent$attach$2 extends FunctionReferenceImpl implements Function0<Unit> {
    public MultiForegroundComponent$attach$2(Object obj) {
        super(0, obj, MultiForegroundComponent.class, "onPause", "onPause()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        Long lValueOf;
        String idString;
        InterfaceC20981816wv interfaceC20981816wvLLZ;
        Disposable disposableSubscribe;
        MultiForegroundComponent multiForegroundComponent = (MultiForegroundComponent) this.receiver;
        if (!multiForegroundComponent.a.getCommonService().LJIIIIZZ() && !multiForegroundComponent.c.r) {
            LiveMode streamType = multiForegroundComponent.a.getRoom().getStreamType();
            LiveMode liveMode = LiveMode.SCREEN_RECORD;
            boolean z = true;
            if (streamType != liveMode) {
                multiForegroundComponent.b.c.onPause();
                AnchorLinkUserCenterV2 anchorLinkUserCenterV2LJJIIZ = C20900316jm.LJJIIZ(multiForegroundComponent);
                anchorLinkUserCenterV2LJJIIZ.getClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onEnterBackground channelId=");
                C20903816kL c20903816kLLJJIIZI = anchorLinkUserCenterV2LJJIIZ.LJJIIZI();
                String strLJ = null;
                if (c20903816kLLJJIIZI != null) {
                    lValueOf = Long.valueOf(c20903816kLLJJIIZI.LIZJ());
                } else {
                    lValueOf = null;
                }
                sb.append(lValueOf);
                sb.append(' ');
                sb.append(anchorLinkUserCenterV2LJJIIZ.LJIJ);
                C21223317um.LIZJ(4, "ttlive_anchor_link_users_v2", StringBuilderCache.release(sb), null);
                C20895016iv c20895016iv = new C20895016iv();
                C20903816kL c20903816kLLJJIIZI2 = anchorLinkUserCenterV2LJJIIZ.LJJIIZI();
                long jLIZJ = 0;
                if (c20903816kLLJJIIZI2 == null || c20903816kLLJJIIZI2.LIZJ() != 0) {
                    c20895016iv.LJIIIZ(100101);
                    IBaseUser currentUser = ((C17PT) C658270Pl8.LIZ(C17PT.class)).getCurrentUser();
                    if (currentUser == null || (idString = currentUser.getIdString()) == null) {
                        idString = "";
                    }
                    c20895016iv.LJFF(idString);
                    if (c20903816kLLJJIIZI2 != null) {
                        strLJ = c20903816kLLJJIIZI2.LJ();
                    }
                    c20895016iv.LJ(strLJ);
                    c20895016iv.LJIIIIZZ();
                    c20895016iv.LJI();
                    c20895016iv.LJII();
                    anchorLinkUserCenterV2LJJIIZ.LJJIIZ();
                    InterfaceC20901816k1 interfaceC20901816k1 = anchorLinkUserCenterV2LJJIIZ.LIZJ;
                    if (interfaceC20901816k1 != null && (interfaceC20981816wvLLZ = interfaceC20901816k1.LLZ()) != null) {
                        if (c20903816kLLJJIIZI2 != null) {
                            jLIZJ = c20903816kLLJJIIZI2.LIZJ();
                        }
                        String json = GsonProtectorUtils.toJson(Json.getGson(), c20895016iv);
                        Intrinsics.checkNotNullExpressionValue(json, "gson.toJson(obj)");
                        Observable observableLJIILL = interfaceC20981816wvLLZ.LJIILL(jLIZJ, json);
                        if (observableLJIILL != null) {
                            Scheduler schedulerIo = Schedulers.io();
                            Intrinsics.checkNotNullExpressionValue(schedulerIo, "io()");
                            Observable observableSubscribeOn = observableLJIILL.subscribeOn(schedulerIo);
                            if (observableSubscribeOn != null) {
                                Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
                                Intrinsics.checkNotNullExpressionValue(schedulerMainThread, "mainThread()");
                                Observable observableObserveOn = observableSubscribeOn.observeOn(schedulerMainThread);
                                if (observableObserveOn != null && (disposableSubscribe = observableObserveOn.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(303), 999), new AConsumerS128S0100000_41((Object) new AObjectS132S0000000_41(10), 72))) != null) {
                                    anchorLinkUserCenterV2LJJIIZ.LJIIJ.add(disposableSubscribe);
                                }
                            }
                        }
                    }
                }
            }
            MultiRTCBizComponent multiRTCBizComponent = multiForegroundComponent.b;
            if (multiForegroundComponent.a.getRoom().getStreamType() == liveMode) {
                z = false;
            }
            multiRTCBizComponent.c.LJII(z);
        }
    }
}
