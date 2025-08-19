package com.bytedance.android.live.liveinteract.digitavatar;

import X.C0C5M;
import X.C0CCE;
import X.C0CIP;
import X.C300510BjS;
import X.C309300Bxd;
import X.C309360Bxj;
import X.C309430Bxq;
import X.C313420CAf;
import X.C314530CEm;
import X.InterfaceC1162204Zt;
import X.InterfaceC1702406ep;
import X.InterfaceC309910Byc;
import Y.AConsumerS94S0100000_6;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkMicPlayMode;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class DigitAvatarCameraPositionController {
    public final DigitAvatarMsgController LIZ;
    public final boolean LIZIZ;
    public final CompositeDisposable LIZJ;
    public int LIZLLL;
    public List<Integer> LJ;
    public Integer LJFF;

    public final void LIZ() {
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ;
        C0CCE value;
        C0C5M c0c5mLJJIII;
        List<Integer> list;
        if (!this.LIZIZ && (interfaceC1702406epLLIIZ = C309360Bxj.LJFF().LLIIZ()) != null && (value = interfaceC1702406epLLIIZ.getValue()) != null && (c0c5mLJJIII = value.LJJIII()) != null && (list = c0c5mLJJIII.LIZIZ) != null && list.contains(4)) {
            this.LIZ.LIZLLL(2.0f, 90);
        }
    }

    public final void LIZIZ() {
        Integer numLJI;
        int i = this.LIZLLL;
        if (i != 8) {
            if (i != 16) {
                this.LIZ.LIZLLL(2.1f, 90);
                return;
            } else {
                this.LIZ.LIZLLL(2.1f, 92);
                return;
            }
        }
        Integer numLJI2 = C309430Bxq.LJI();
        if ((numLJI2 != null && numLJI2.intValue() == 102) || ((numLJI = C309430Bxq.LJI()) != null && numLJI.intValue() == 103)) {
            this.LIZ.LIZLLL(2.1f, 90);
            return;
        }
        if (!LinkMicPlayMode.haveCPositionPlayModeVideo(this.LJ) && !LinkMicPlayMode.haveKtvChallengePlayMode(this.LJ)) {
            InterfaceC309910Byc.n2.getClass();
            InterfaceC309910Byc interfaceC309910BycLIZ = C313420CAf.LIZ();
            if (interfaceC309910BycLIZ == null || !interfaceC309910BycLIZ.isLinkCasting() || !C314530CEm.LJI()) {
                this.LIZ.LIZLLL(1.0f, 0);
                return;
            }
        }
        this.LIZ.LIZLLL(2.0f, 92);
    }

    public final void LIZJ() {
        boolean zKj;
        C0CCE value;
        Integer numLJI;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridgeS;
        C0CCE value2;
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ = C309360Bxj.LJFF().LLIIZ();
        if (interfaceC1702406epLLIIZ != null && (value2 = interfaceC1702406epLLIIZ.getValue()) != null) {
            zKj = value2.kj();
        } else {
            zKj = false;
        }
        int i = this.LIZLLL;
        if (i == 8) {
            Integer numLJI2 = C309430Bxq.LJI();
            if ((numLJI2 != null && numLJI2.intValue() == 102) || ((numLJI = C309430Bxq.LJI()) != null && numLJI.intValue() == 103)) {
                this.LIZ.LIZLLL(2.0f, 90);
                return;
            }
            String strLJJJJZI = C309430Bxq.LJJJJZI();
            ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkUserInfoCenter();
            if (linkUserInfoCenter != null && (iLinkPlayerInfoBridgeS = linkUserInfoCenter.S(strLJJJJZI, "")) != null && iLinkPlayerInfoBridgeS.isEnlarged()) {
                this.LIZ.LIZLLL(1.0f, 0);
                return;
            } else {
                this.LIZ.LIZLLL(2.0f, 92);
                return;
            }
        }
        if (zKj) {
            InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ2 = C309360Bxj.LJFF().LLIIZ();
            if (interfaceC1702406epLLIIZ2 != null && (value = interfaceC1702406epLLIIZ2.getValue()) != null) {
                value.aj();
            }
            LIZ();
            return;
        }
        if (i == 16) {
            this.LIZ.LIZLLL(2.1f, 92);
        } else {
            this.LIZ.LIZLLL(3.0f, 92);
        }
    }

    public DigitAvatarCameraPositionController(DigitAvatarMsgController effectMsgController, boolean z) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtIsCasting;
        Observable<Boolean> observableOnValueChanged;
        Disposable disposableSubscribe;
        C0CCE value;
        BehaviorSubject behaviorSubjectEj;
        Disposable disposableSubscribe2;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtAl1;
        Observable<Boolean> observableOnValueChanged2;
        Disposable disposableSubscribe3;
        C0CCE value2;
        BehaviorSubject behaviorSubjectLJJIIJ;
        Disposable disposableSubscribe4;
        Intrinsics.checkNotNullParameter(effectMsgController, "effectMsgController");
        this.LIZ = effectMsgController;
        this.LIZIZ = z;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.LIZJ = compositeDisposable;
        this.LIZLLL = C309430Bxq.LJ();
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ = C309360Bxj.LJFF().LLIIZ();
        if (interfaceC1702406epLLIIZ != null && (value2 = interfaceC1702406epLLIIZ.getValue()) != null && (behaviorSubjectLJJIIJ = value2.LJJIIJ()) != null && (disposableSubscribe4 = behaviorSubjectLJJIIJ.subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 93), 44), new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(40), 44))) != null) {
            compositeDisposable.add(disposableSubscribe4);
        }
        C300510BjS.d.getClass();
        C300510BjS c300510BjSLIZLLL = C309300Bxd.LIZLLL();
        if (c300510BjSLIZLLL != null && (interfaceC1162204ZtAl1 = c300510BjSLIZLLL.al1()) != null && (observableOnValueChanged2 = interfaceC1162204ZtAl1.onValueChanged()) != null && (disposableSubscribe3 = observableOnValueChanged2.subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 94), 44))) != null) {
            compositeDisposable.add(disposableSubscribe3);
        }
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ2 = C309360Bxj.LJFF().LLIIZ();
        if (interfaceC1702406epLLIIZ2 != null && (value = interfaceC1702406epLLIIZ2.getValue()) != null && (behaviorSubjectEj = value.ej()) != null && (disposableSubscribe2 = behaviorSubjectEj.subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 95), 44), new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(41), 44))) != null) {
            compositeDisposable.add(disposableSubscribe2);
        }
        AConsumerS94S0100000_6 aConsumerS94S0100000_6 = new AConsumerS94S0100000_6(this, 43);
        C0CIP c0cipLIZIZ = C309360Bxj.LIZIZ();
        if (c0cipLIZIZ != null && (interfaceC1162204ZtIsCasting = c0cipLIZIZ.isCasting()) != null && (observableOnValueChanged = interfaceC1162204ZtIsCasting.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(aConsumerS94S0100000_6)) != null) {
            compositeDisposable.add(disposableSubscribe);
        }
    }
}
