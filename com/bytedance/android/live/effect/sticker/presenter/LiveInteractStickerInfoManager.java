package com.bytedance.android.live.effect.sticker.presenter;

import X.C1433020nHl;
import X.C1433050nHo;
import X.C1436560nNT;
import X.InterfaceC1432320nGd;
import X.InterfaceC1432940nHd;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.reflect.TypeToken;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS443S0000000_30;
import kotlin.jvm.internal.ALambdaS967S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class LiveInteractStickerInfoManager {
    public boolean LIZ;
    public boolean LIZIZ;
    public final Map<String, C1433020nHl> LIZJ = new LinkedHashMap();
    public final List<InterfaceC1432940nHd> LIZLLL = new ArrayList();
    public final CompositeDisposable LJ = new CompositeDisposable();

    public final void LIZIZ() {
        String idString = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUser().getIdString();
        C1436560nNT<String> c1436560nNT = InterfaceC1432320nGd.LJJJJL;
        LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type = LiveEffectContextFactoryDelegate$Type.DEFAULT;
        String strLIZ = c1436560nNT.LIZ(liveEffectContextFactoryDelegate$Type);
        Intrinsics.checkNotNull(strLIZ);
        if (strLIZ.length() != 0 && !Intrinsics.areEqual(idString, strLIZ)) {
            InterfaceC1432320nGd.LJJJJJL.LIZJ(liveEffectContextFactoryDelegate$Type, "");
        } else if (!this.LIZ) {
            RxUtilKt.LIZIZ(Single.create(new SingleOnSubscribe() { // from class: X.0nHp
                /* JADX WARN: Multi-variable type inference failed */
                @Override // io.reactivex.SingleOnSubscribe
                public final void subscribe(SingleEmitter<Map<String, C1433020nHl>> emitter) {
                    Intrinsics.checkNotNullParameter(emitter, "emitter");
                    emitter.onSuccess(GsonProtectorUtils.fromJson(GsonHelper.get(), InterfaceC1432320nGd.LJJJJJL.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT), TypeToken.getParameterized(Map.class, String.class, C1433020nHl.class).getType()));
                }
            }).subscribeOn(Schedulers.computation()).observeOn(AndroidSchedulers.mainThread()).subscribe(new C1433050nHo(new ALambdaS967S0100000_30(this, 77))), this.LJ);
        }
        c1436560nNT.LIZJ(liveEffectContextFactoryDelegate$Type, idString);
    }

    public final C1433020nHl LIZ(long j) {
        return (C1433020nHl) ((LinkedHashMap) this.LIZJ).get(String.valueOf(j));
    }

    public final void LIZJ(C1433020nHl message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.LIZIZ = true;
        this.LIZ = true;
        Iterator it = ((ArrayList) this.LIZLLL).iterator();
        while (it.hasNext()) {
            InterfaceC1432940nHd interfaceC1432940nHd = (InterfaceC1432940nHd) it.next();
            ((LinkedHashMap) this.LIZJ).get(message.LJFF());
            interfaceC1432940nHd.LIZ(message);
        }
        this.LIZJ.put(message.LJFF(), message);
        RxUtilKt.LIZIZ(Single.create(new SingleOnSubscribe() { // from class: X.0nHq
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter<String> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                emitter.onSuccess(GsonProtectorUtils.toJson(GsonHelper.get(), this.LIZ.LIZJ));
            }
        }).subscribeOn(Schedulers.computation()).observeOn(AndroidSchedulers.mainThread()).subscribe(new C1433050nHo(AFLambdaS443S0000000_30.get$arr$(16))), this.LJ);
    }
}
