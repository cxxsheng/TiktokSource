package X;

import Y.AConsumerS130S0100000_43;
import Y.AObjectS332S0100000_43;
import androidx.lifecycle.LiveData;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16jP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20898016jP implements InterfaceC20523115Cg {
    public final InterfaceC20901616jz a;
    public final C20898116jQ b;

    @Override // X.InterfaceC20523115Cg
    public final String LLIZ() {
        return "RevenueLinkBaseComponent";
    }

    @Override // X.InterfaceC20523115Cg
    public final String getComponentName() {
        return "LinkTimeRecorder";
    }

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20901616jz getContext() {
        return this.a;
    }

    @Override // X.InterfaceC20873516fS
    public final InterfaceC20901816k1 getLinkInstanceService() {
        return this.a;
    }

    @Override // X.InterfaceC20523115Cg
    public final void detach() {
        InterfaceC20912116lg interfaceC20912116lgU1;
        LiveData<AbstractC20930516oe> liveDataN61;
        C20905716ke pkService;
        C20898116jQ c20898116jQ = this.b;
        if (c20898116jQ.LIZJ == 1) {
            InterfaceC20897816jN interfaceC20897816jN = c20898116jQ.LIZIZ;
            if (interfaceC20897816jN != null && (pkService = interfaceC20897816jN.getPkService()) != null) {
                pkService.LJII(c20898116jQ.LJIIIZ);
            }
        } else {
            InterfaceC20901816k1 interfaceC20901816k1 = c20898116jQ.LIZ;
            if (interfaceC20901816k1 != null && (interfaceC20912116lgU1 = interfaceC20901816k1.U1()) != null && (liveDataN61 = interfaceC20912116lgU1.n61()) != null) {
                liveDataN61.removeObserver(c20898116jQ.LJIIJ);
            }
        }
        Disposable disposable = c20898116jQ.LJ;
        if (disposable != null) {
            disposable.dispose();
        }
        c20898116jQ.LJFF.dispose();
    }

    @Override // X.InterfaceC20523115Cg
    public final void LIZIZ() {
        C20875616fn c20875616fnI2;
        long jValueOf;
        String strEl1;
        InterfaceC20912116lg interfaceC20912116lgU1;
        LiveData<AbstractC20930516oe> liveDataN61;
        C20905716ke pkService;
        C20875616fn c20875616fnI22;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtDl1;
        Observable<Long> observableOnValueChanged;
        Disposable disposableSubscribe;
        C20875616fn c20875616fnI23;
        C20898116jQ c20898116jQ = this.b;
        NextLiveData<Long> nextLiveData = c20898116jQ.LJI;
        InterfaceC20901816k1 interfaceC20901816k1 = c20898116jQ.LIZ;
        if (interfaceC20901816k1 != null) {
            c20875616fnI2 = interfaceC20901816k1.i2();
        } else {
            c20875616fnI2 = null;
        }
        long jLIZIZ = -1;
        if (c20875616fnI2 != null) {
            if (c20875616fnI2.il1()) {
                jLIZIZ = (C946800adX.LIZIZ() - c20875616fnI2.al1()) / 1000;
                if (jLIZIZ < 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("init recordTime=");
                    sb.append(jLIZIZ);
                    sb.append(" linkStartTime=");
                    sb.append(c20875616fnI2.al1());
                    C21223317um.LIZJ(4, "ttlive_anchor_link_timer", StringBuilderCache.release(sb), null);
                    jLIZIZ = 0;
                }
            }
            jValueOf = Long.valueOf(jLIZIZ);
        } else {
            jValueOf = -1L;
        }
        nextLiveData.setValue(jValueOf);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("scene=");
        sb2.append(c20898116jQ.LIZJ);
        sb2.append(" attach time=");
        sb2.append(c20898116jQ.LJI.getValue());
        sb2.append(' ');
        InterfaceC20901816k1 interfaceC20901816k12 = c20898116jQ.LIZ;
        if (interfaceC20901816k12 != null && (c20875616fnI23 = interfaceC20901816k12.i2()) != null) {
            strEl1 = c20875616fnI23.el1();
        } else {
            strEl1 = null;
        }
        sb2.append(strEl1);
        C21223317um.LJ("ttlive_anchor_link_timer", StringBuilderCache.release(sb2), null);
        InterfaceC20901816k1 interfaceC20901816k13 = c20898116jQ.LIZ;
        if (interfaceC20901816k13 != null && (c20875616fnI22 = interfaceC20901816k13.i2()) != null && (interfaceC1162204ZtDl1 = c20875616fnI22.dl1()) != null && (observableOnValueChanged = interfaceC1162204ZtDl1.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(c20898116jQ, 29), 53))) != null) {
            c20898116jQ.LJFF.add(disposableSubscribe);
        }
        if (c20898116jQ.LIZJ == 1) {
            InterfaceC20897816jN interfaceC20897816jN = c20898116jQ.LIZIZ;
            if (interfaceC20897816jN != null && (pkService = interfaceC20897816jN.getPkService()) != null) {
                pkService.LJI(c20898116jQ.LJIIIZ);
            }
            if (Intrinsics.areEqual(c20898116jQ.LJIIIIZZ, C20931016oj.LIZIZ)) {
                c20898116jQ.LIZ("attach_pkFinished");
                return;
            }
            return;
        }
        InterfaceC20901816k1 interfaceC20901816k14 = c20898116jQ.LIZ;
        if (interfaceC20901816k14 != null && (interfaceC20912116lgU1 = interfaceC20901816k14.U1()) != null && (liveDataN61 = interfaceC20912116lgU1.n61()) != null) {
            liveDataN61.observeForever(c20898116jQ.LJIIJ);
        }
        AbstractC20930516oe abstractC20930516oe = c20898116jQ.LJII;
        if (abstractC20930516oe == null || !abstractC20930516oe.LIZIZ()) {
            return;
        }
        c20898116jQ.LIZ("attach_multiPkDisabled");
    }

    public C20898016jP(InterfaceC20901616jz context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.b = new C20898116jQ(context, context.LLLIIIIL(), context.getScene());
    }
}
