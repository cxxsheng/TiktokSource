package com.bytedance.android.livesdk.gift.framework.base;

import X.AbstractC21115417dN;
import X.C21114717dG;
import X.C21114817dH;
import X.C21114917dI;
import X.C21115017dJ;
import X.C21115117dK;
import X.C21115317dM;
import X.C21115817dR;
import X.InterfaceC1459600nyd;
import X.InterfaceC1479650oUy;
import X.InterfaceC21114017d9;
import X.InterfaceC21114117dA;
import X.InterfaceC289520BGh;
import Y.AConsumerS130S0100000_43;
import com.bytedance.android.anya.BaseMVIViewModel;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftAction;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftPanelEffect;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import io.reactivex.BackpressureStrategy;
import io.reactivex.Flowable;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.operators.flowable.FlowableOnBackpressureBuffer;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.PublishSubject;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.AFLambdaS341S0000000_43;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.ALambdaS568S0200000_43;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public final class GiftMVITraceListener implements InterfaceC21114117dA {
    public volatile boolean LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;

    public GiftMVITraceListener() {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS341S0000000_43.get$arr$(67));
        this.LIZIZ = lazy;
        Lazy lazy2 = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(6));
        this.LIZJ = lazy2;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS341S0000000_43.get$arr$(68));
        Object value = lazy2.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        Flowable flowable = ((Observable) value).toFlowable(BackpressureStrategy.BUFFER);
        flowable.getClass();
        ObjectHelper.LIZIZ(NitaOptAB.OPEN_ALL, "bufferSize");
        RxUtilKt.LIZIZ(new FlowableOnBackpressureBuffer(flowable, NitaOptAB.OPEN_ALL, false).observeOn(Schedulers.io()).subscribe(new AConsumerS130S0100000_43((Function1) AFLambdaS397S0000000_39.get$arr$(157), 159), new AConsumerS130S0100000_43((Function1) AFLambdaS388S0000000_30.get$arr$(295), 159)), (CompositeDisposable) lazy.getValue());
    }

    @Override // X.InterfaceC21114117dA
    public final void LIZLLL(InterfaceC1459600nyd bindingInstance) {
        Intrinsics.checkNotNullParameter(bindingInstance, "bindingInstance");
        ((CompositeDisposable) this.LIZIZ.getValue()).clear();
    }

    @Override // X.InterfaceC21114117dA
    public final InterfaceC21114017d9 LJIIIZ(C21115817dR dataEffect) {
        C21115117dK c21115117dK;
        InterfaceC289520BGh interfaceC289520BGh;
        Intrinsics.checkNotNullParameter(dataEffect, "dataEffect");
        AbstractC21115417dN abstractC21115417dN = dataEffect.LIZ;
        if ((abstractC21115417dN instanceof C21115117dK) && (c21115117dK = (C21115117dK) abstractC21115417dN) != null && (interfaceC289520BGh = c21115117dK.LIZ) != null && (interfaceC289520BGh instanceof GiftAction)) {
            ALambdaS568S0200000_43 aLambdaS568S0200000_43 = new ALambdaS568S0200000_43(this, interfaceC289520BGh, 20);
            Object value = this.LIZJ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            ((PublishSubject) value).onNext(aLambdaS568S0200000_43);
        }
        return null;
    }

    @Override // X.InterfaceC21114117dA
    public final void LIZJ(InterfaceC1479650oUy viewEffect, MVIState<?> stateInstance) {
        GiftPanelEffect giftPanelEffect;
        Intrinsics.checkNotNullParameter(viewEffect, "viewEffect");
        Intrinsics.checkNotNullParameter(stateInstance, "stateInstance");
        if ((viewEffect instanceof GiftPanelEffect) && (giftPanelEffect = (GiftPanelEffect) viewEffect) != null) {
            ALambdaS568S0200000_43 aLambdaS568S0200000_43 = new ALambdaS568S0200000_43(this, giftPanelEffect, 21);
            Object value = this.LIZJ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            ((PublishSubject) value).onNext(aLambdaS568S0200000_43);
        }
    }

    @Override // X.InterfaceC21114117dA
    public final void LJII(C21114817dH fullDiff, BaseMVIViewModel<?, ?> viewModel) {
        Intrinsics.checkNotNullParameter(fullDiff, "fullDiff");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        ALambdaS568S0200000_43 aLambdaS568S0200000_43 = new ALambdaS568S0200000_43(this, fullDiff, 19);
        Object value = this.LIZJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((PublishSubject) value).onNext(aLambdaS568S0200000_43);
    }

    public final JSONObject LIZ(C21114817dH c21114817dH, JSONObject jSONObject) throws JSONException {
        Iterator<T> it = c21114817dH.LIZ.iterator();
        while (it.hasNext()) {
            C21115017dJ c21115017dJ = (C21115017dJ) it.next();
            String name = c21115017dJ.LIZ.getName();
            Object value = this.LIZLLL.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            jSONObject.put(name, GsonProtectorUtils.toJson((Gson) value, c21115017dJ.LIZIZ));
        }
        Iterator<T> it2 = c21114817dH.LIZIZ.iterator();
        while (it2.hasNext()) {
            C21114717dG c21114717dG = (C21114717dG) it2.next();
            String name2 = c21114717dG.LIZIZ.LIZ.getName();
            C21114817dH c21114817dH2 = c21114717dG.LIZ;
            JSONObject jSONObject2 = new JSONObject();
            LIZ(c21114817dH2, jSONObject2);
            jSONObject.put(name2, jSONObject2);
        }
        for (C21114917dI c21114917dI : c21114817dH.LIZLLL) {
            JSONArray jSONArray = new JSONArray();
            Iterator<T> it3 = c21114917dI.LIZIZ.iterator();
            while (it3.hasNext()) {
                C21114817dH c21114817dH3 = ((C21115317dM) it3.next()).LIZ;
                JSONObject jSONObject3 = new JSONObject();
                LIZ(c21114817dH3, jSONObject3);
                jSONArray.put(jSONObject3);
            }
            jSONObject.put(c21114917dI.LIZ.getName(), jSONArray);
        }
        return jSONObject;
    }
}
