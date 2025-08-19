package com.bytedance.android.live.revlink.impl.intercomment;

import X.C1148580fsz;
import X.C1148680ft9;
import X.C1486680ogJ;
import X.C1486800ogV;
import X.C15979067i;
import X.C1606450rnU;
import X.C1627510sLS;
import X.C1637570sbg;
import X.C170Z;
import X.C175M;
import X.C175S;
import X.C175T;
import X.C17G4;
import X.C2078307yM;
import X.C20901916k2;
import X.C20903316kG;
import X.C20903816kL;
import X.C20936016pX;
import X.C20954316sU;
import X.C21198317qk;
import X.C2481609hD;
import X.C658270Pl8;
import X.C945080aal;
import X.C951570alE;
import X.InterfaceC1487320ohL;
import X.InterfaceC15980067j;
import X.InterfaceC1628450sMy;
import X.InterfaceC1636030sZC;
import X.InterfaceC1638720sdX;
import X.InterfaceC1641580si9;
import X.InterfaceC1642330sjM;
import X.InterfaceC1702306eo;
import X.InterfaceC1702406ep;
import X.InterfaceC20867216eR;
import X.InterfaceC20981816wv;
import X.InterfaceC210020170l;
import Y.AActionS602S0100000_43;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS332S0100000_43;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.link.model.IInterComData;
import com.bytedance.android.livesdk.link.model.ILinkIntercomReplyMessage;
import com.bytedance.android.livesdk.link.model.bridge.ILinkIntercomInviteMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkIntercomReplyMessageBridge;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.live.datacontext.ConstantKt;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes39.dex */
public final class InteractCommentDataContext extends C1627510sLS {
    public static final C170Z p;
    public static final /* synthetic */ KProperty<Object>[] q;
    public static final String r;
    public final C951570alE b = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
    public final C17G4 c;
    public Disposable d;
    public final CompositeDisposable e;
    public final boolean f;
    public final MutableLiveData<Integer> g;
    public final MutableLiveData h;
    public final C951570alE i;
    public final MutableLiveData<Boolean> j;
    public final C175M k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f6070m;
    public boolean n;
    public long o;

    public final InterfaceC1702406ep<InterfaceC210020170l> Zk1() {
        return (InterfaceC1702406ep) this.b.LIZ(this, q[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InteractCommentDataContext.class, "service", "getService()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InteractCommentDataContext.class, "onIconClickEvent", "getOnIconClickEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl2);
        q = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
        p = new C170Z();
        r = "InteractCommentDataContext";
    }

    public final void al1() {
        long roomId;
        Disposable disposableSubscribe;
        IRoom room;
        this.l = true;
        if (this.f6070m) {
            return;
        }
        this.f6070m = true;
        InterfaceC20981816wv interfaceC20981816wvLIZ = C20954316sU.LIZ(InterfaceC20981816wv.LIZ);
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        long jLIZJ = 0;
        if (interfaceC1642330sjM != null && (room = interfaceC1642330sjM.getRoom()) != null) {
            roomId = room.getRoomId();
        } else {
            roomId = 0;
        }
        C20903816kL c20903816kLLJIIIZ = C20901916k2.LJIIIZ();
        if (c20903816kLLJIIIZ != null) {
            jLIZJ = c20903816kLLJIIIZ.LIZJ();
        }
        Observable<ExtraResponse<IInterComData, Extra>> observableIntercomInvite = interfaceC20981816wvLIZ.intercomInvite(roomId, jLIZJ);
        if (observableIntercomInvite != null) {
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Observable<R> observableCompose = observableIntercomInvite.compose(new C945080aal());
            if (observableCompose != 0 && (disposableSubscribe = observableCompose.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 107), 265), new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 112), 254))) != null) {
                this.e.add(disposableSubscribe);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void cl1(X.InterfaceC1988307jq r7) {
        /*
            r6 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r0 = r6.g
            java.lang.Object r5 = r0.getValue()
            java.lang.Integer r5 = (java.lang.Integer) r5
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r0 = r6.g
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            r4 = 0
            if (r0 == 0) goto L57
            int r3 = r0.intValue()
        L17:
            java.lang.String r0 = "action"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r2 = 2
            r1 = 1
            r0 = 4
            if (r3 != 0) goto L37
            boolean r0 = r7 instanceof X.C2078307yM
            if (r0 == 0) goto L4f
            X.07yM r7 = (X.C2078307yM) r7
            boolean r0 = r7.LIZ
            if (r0 == 0) goto L35
            r4 = 1
        L2c:
            if (r5 == 0) goto L59
            int r0 = r5.intValue()
            if (r0 != r4) goto L59
            return
        L35:
            r4 = 2
            goto L2c
        L37:
            if (r3 == r1) goto L42
            if (r3 == r2) goto L42
            if (r3 != r0) goto L55
            boolean r0 = r7 instanceof X.C175S
            if (r0 == 0) goto L55
            goto L2c
        L42:
            boolean r0 = r7 instanceof X.C1988207jp
            if (r0 != 0) goto L53
            boolean r0 = r7 instanceof X.C175T
            if (r0 != 0) goto L53
            boolean r0 = r7 instanceof X.C175S
            if (r0 == 0) goto L55
            goto L2c
        L4f:
            boolean r0 = r7 instanceof X.C175T
            if (r0 == 0) goto L55
        L53:
            r4 = 4
            goto L2c
        L55:
            r4 = r3
            goto L2c
        L57:
            r3 = 0
            goto L17
        L59:
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r1 = r6.g
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            r1.setValue(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.impl.intercomment.InteractCommentDataContext.cl1(X.07jq):void");
    }

    public final void bl1(InterfaceC1638720sdX interfaceC1638720sdX) {
        String str;
        Long lValueOf;
        if (interfaceC1638720sdX instanceof ILinkIntercomInviteMessageBridge) {
            this.l = false;
            cl1(new C2078307yM(false));
            return;
        }
        if (!(interfaceC1638720sdX instanceof ILinkIntercomReplyMessageBridge)) {
            return;
        }
        ILinkIntercomReplyMessageBridge iLinkIntercomReplyMessageBridge = (ILinkIntercomReplyMessageBridge) ((FlexModel) interfaceC1638720sdX).castTo(ILinkIntercomReplyMessage.class);
        String toast = iLinkIntercomReplyMessageBridge.getToast();
        if (toast != null && toast.length() != 0) {
            C21198317qk.LIZIZ(iLinkIntercomReplyMessageBridge.getToast(), 0);
        }
        Disposable disposable = this.d;
        if (disposable != null) {
            disposable.dispose();
        }
        if (((int) iLinkIntercomReplyMessageBridge.getReplyStatus()) == 1) {
            cl1(new C175T());
            return;
        }
        if (this.f) {
            C175M c175m = this.k;
            c175m.getClass();
            HashMap map = new HashMap();
            if (c175m.LIZ == 1) {
                str = "pk";
            } else {
                str = "connection";
            }
            map.put("connection_scene", str);
            C20903816kL c20903816kLLJIIIZ = C20901916k2.LJIIIZ();
            Long lValueOf2 = null;
            if (c20903816kLLJIIIZ != null) {
                lValueOf = Long.valueOf(c20903816kLLJIIIZ.LIZJ());
            } else {
                lValueOf = null;
            }
            map.put("channel_id", String.valueOf(lValueOf));
            C20903316kG c20903316kGLJJJJIZL = C20901916k2.LJJJJIZL();
            if (c20903316kGLJJJJIZL != null) {
                lValueOf2 = Long.valueOf(c20903316kGLJJJJIZL.LJIIJJI());
            }
            map.put("pk_id", String.valueOf(lValueOf2));
            c175m.LIZ(map);
            C1148580fsz c1148580fsz = new C1148580fsz();
            new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
            C20936016pX c20936016pX = new C20936016pX();
            c20936016pX.LIZIZ(LogCommon.ROOM);
            ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
            RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
            ScopeManager.LIZ.getClass();
            Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
            if (objLJFF != null) {
                ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_refuse_feedback", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
            }
        }
        cl1(new C175S());
    }

    public InteractCommentDataContext(int i) {
        C17G4 roomContext;
        boolean zBooleanValue;
        InterfaceC1702306eo<Boolean> interfaceC1702306eoIsAnchor;
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1487320ohL interfaceC1487320ohL = (InterfaceC1487320ohL) C1486680ogJ.LIZJ(C15979067i.LIZ(), InterfaceC1487320ohL.class);
        if (interfaceC1487320ohL != null) {
            roomContext = interfaceC1487320ohL.getRoomContext();
        } else {
            roomContext = null;
        }
        this.c = roomContext;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.e = compositeDisposable;
        if (roomContext != null && (interfaceC1702306eoIsAnchor = roomContext.isAnchor()) != null) {
            zBooleanValue = interfaceC1702306eoIsAnchor.getValue().booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.f = zBooleanValue;
        MutableLiveData<Integer> mutableLiveData = new MutableLiveData<>();
        this.g = mutableLiveData;
        this.h = mutableLiveData;
        this.i = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.j = new MutableLiveData<>();
        this.k = new C175M(i);
        RxUtilKt.LIZIZ(Yk1().subscribe(new AActionS602S0100000_43(this, 18)), compositeDisposable);
        InterfaceC1628450sMy interfaceC1628450sMy = (InterfaceC1628450sMy) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1641580si9.class);
        if (interfaceC1628450sMy != null) {
            C2481609hD.LIZIZ.getClass();
            Disposable disposableSubscribe = interfaceC1628450sMy.i91(C2481609hD.LJIILJJIL, false, null).subscribe(new AConsumerS130S0100000_43((Function1) new InteractCommentDataContext$2$1(this), 257));
            if (disposableSubscribe != null) {
                RxUtilKt.LIZIZ(disposableSubscribe, compositeDisposable);
            }
            Disposable disposableSubscribe2 = interfaceC1628450sMy.i91(C2481609hD.LJIILL, false, null).subscribe(new AConsumerS130S0100000_43((Function1) new InteractCommentDataContext$2$2(this), 260));
            if (disposableSubscribe2 != null) {
                RxUtilKt.LIZIZ(disposableSubscribe2, compositeDisposable);
            }
        }
        Boolean boolG0 = ((InterfaceC1636030sZC) C658270Pl8.LIZ(InterfaceC1636030sZC.class)).g0();
        if (boolG0 != null) {
            if (boolG0.booleanValue()) {
                cl1(new C175T());
            } else {
                cl1(new C175S());
            }
        }
        Disposable disposableXl0 = ((InterfaceC1636030sZC) C658270Pl8.LIZ(InterfaceC1636030sZC.class)).xl0(new AObjectS332S0100000_43(this, 109));
        if (disposableXl0 != null) {
            RxUtilKt.LIZIZ(disposableXl0, compositeDisposable);
        }
    }
}
