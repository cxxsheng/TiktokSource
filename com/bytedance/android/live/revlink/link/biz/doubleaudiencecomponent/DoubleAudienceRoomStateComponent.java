package com.bytedance.android.live.revlink.link.biz.doubleaudiencecomponent;

import X.C17AR;
import X.C20866416eJ;
import X.C20882416gt;
import X.C20882916gy;
import X.C20884716hG;
import X.C20889416i1;
import X.C20890216i9;
import X.C20892016iR;
import X.C20900316jm;
import X.C21041417Fp;
import X.C21041517Fq;
import X.C21223317um;
import X.C658270Pl8;
import X.C671130QEa;
import X.InterfaceC1487320ohL;
import X.InterfaceC20883516h4;
import X.InterfaceC20883616h5;
import X.InterfaceC20885216hL;
import X.InterfaceC20896516jA;
import X.InterfaceC20900516jo;
import X.InterfaceC20901616jz;
import X.InterfaceC20901816k1;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.revlink.impl.monitor.PKLoadSource;
import com.bytedance.android.live.revlink.impl.pk.service.IPkAudienceLoadService;
import com.bytedance.android.livesdk.revenue.service.broadcast.IRevBroadcastService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class DoubleAudienceRoomStateComponent implements InterfaceC20883516h4 {
    public final InterfaceC20900516jo a;
    public final InterfaceC1487320ohL b;
    public final CompositeDisposable c;
    public final String d;

    @Override // X.InterfaceC20523115Cg
    public final String LLIZ() {
        return "RevenueLinkAudienceComponent";
    }

    @Override // X.InterfaceC20523115Cg
    public final String getComponentName() {
        return this.d;
    }

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20900516jo getContext() {
        return this.a;
    }

    @Override // X.InterfaceC20873516fS
    public final InterfaceC20901816k1 getLinkInstanceService() {
        return this.a;
    }

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20901616jz getContext() {
        return this.a;
    }

    @Override // X.InterfaceC20523115Cg
    public final void detach() {
        this.c.clear();
        C20900316jm.LJJLI(this).LIZJ();
        C21041517Fq c21041517FqLIZ = C21041417Fp.LIZ(1, null, false, false, false, false, 0, false, false, null, 2046);
        this.a.y().cm0().setValue(c21041517FqLIZ);
        this.a.LLJJIJIL().Lo(c21041517FqLIZ);
    }

    @Override // X.InterfaceC20523115Cg
    public final void LIZIZ() {
        long jLongValue;
        long jLongValue2;
        IPkAudienceLoadService.LoadType loadType;
        PKLoadSource pKLoadSource;
        Disposable disposableSubscribe;
        C20900316jm.LJJLI(this).LJIIIIZZ = System.currentTimeMillis();
        C20884716hG c20884716hGLJJLI = C20900316jm.LJJLI(this);
        c20884716hGLJJLI.getClass();
        c20884716hGLJJLI.LJIIIZ = System.currentTimeMillis();
        InterfaceC20896516jA interfaceC20896516jAY = this.a.y();
        C20884716hG c20884716hGLJJLI2 = C20900316jm.LJJLI(this);
        Long value = interfaceC20896516jAY.xh1().getValue();
        long jLongValue3 = 0;
        if (value != null) {
            jLongValue = value.longValue();
        } else {
            jLongValue = 0;
        }
        c20884716hGLJJLI2.LIZJ = jLongValue;
        C20884716hG c20884716hGLJJLI3 = C20900316jm.LJJLI(this);
        Long value2 = interfaceC20896516jAY.IQ().getValue();
        if (value2 != null) {
            jLongValue2 = value2.longValue();
        } else {
            jLongValue2 = 0;
        }
        c20884716hGLJJLI3.LIZLLL = jLongValue2;
        C20884716hG c20884716hGLJJLI4 = C20900316jm.LJJLI(this);
        Long value3 = interfaceC20896516jAY.sq0().getValue();
        if (value3 != null) {
            jLongValue3 = value3.longValue();
        }
        c20884716hGLJJLI4.LJ = jLongValue3;
        C20884716hG c20884716hGLJJLI5 = C20900316jm.LJJLI(this);
        C20892016iR c20892016iRLJIIZILJ = C20900316jm.LJIIZILJ(this);
        if (c20892016iRLJIIZILJ != null) {
            loadType = c20892016iRLJIIZILJ.LIZJ;
        } else {
            loadType = null;
        }
        c20884716hGLJJLI5.getClass();
        c20884716hGLJJLI5.LJIIJ = System.currentTimeMillis();
        if (loadType == null) {
            pKLoadSource = PKLoadSource.UnKnown;
        } else {
            int i = C20882416gt.LIZ[loadType.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        pKLoadSource = PKLoadSource.UnKnown;
                    } else {
                        pKLoadSource = PKLoadSource.SeiBackUp;
                    }
                } else {
                    pKLoadSource = PKLoadSource.RoomEnter;
                }
            } else {
                pKLoadSource = PKLoadSource.LinkerEnter;
            }
        }
        c20884716hGLJJLI5.LJIJJ = pKLoadSource;
        c20884716hGLJJLI5.LJ();
        long j = c20884716hGLJJLI5.LJIIIZ;
        long j2 = j - c20884716hGLJJLI5.LJIIIIZZ;
        long j3 = c20884716hGLJJLI5.LJIIJJI - j;
        long j4 = c20884716hGLJJLI5.LJIIJ - j;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("widgetLoad=");
        sb.append(j4);
        sb.append("ms linkLayout=");
        sb.append(j2);
        sb.append("ms, pkLayout=");
        sb.append(j3);
        sb.append("ms ");
        C671130QEa.LIZ.getClass();
        InterfaceC20885216hL interfaceC20885216hL = C671130QEa.LIZLLL;
        Intrinsics.checkNotNullParameter(interfaceC20885216hL, "<this>");
        StringBuilder sb2 = new StringBuilder("PkMeasureOptConfig{");
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("pkProgressBarOpt=");
        sb3.append(interfaceC20885216hL.getPkProgressBarOpt());
        sb3.append(',');
        sb2.append(StringBuilderCache.release(sb3));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("pkTitleOpt=");
        sb4.append(interfaceC20885216hL.getPkTitleOpt());
        sb4.append(',');
        sb2.append(StringBuilderCache.release(sb4));
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("voteBarOpt=");
        sb5.append(interfaceC20885216hL.getVoteBarOpt());
        sb5.append(',');
        sb2.append(StringBuilderCache.release(sb5));
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("pkLynxOpt=");
        sb6.append(interfaceC20885216hL.getPkLynxOpt());
        sb6.append(',');
        sb2.append(StringBuilderCache.release(sb6));
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("enterRoomPkProgressNoAnim=");
        sb7.append(interfaceC20885216hL.getEnterRoomPkProgressNoAnim());
        sb7.append(',');
        sb2.append(StringBuilderCache.release(sb7));
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append("pkTitleHeight=");
        sb8.append(interfaceC20885216hL.getPkTitleHeight());
        sb2.append(StringBuilderCache.release(sb8));
        sb2.append("}");
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        sb.append(string);
        C21223317um.LIZLLL("PkEnterRoomTracer", StringBuilderCache.release(sb));
        DisposableKt.bind(C17AR.LJIIIIZZ(this.a.W1(), new DoubleAudienceRoomStateComponent$attach$1(this)), this.c);
        DisposableKt.bind(C17AR.LIZLLL(this.a.y().mf0(), new DoubleAudienceRoomStateComponent$attach$2(this)), this.c);
        Observable<Integer> observableKw = ((IRevBroadcastService) C658270Pl8.LIZ(IRevBroadcastService.class)).Kw();
        if (observableKw != null && (disposableSubscribe = observableKw.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 335), 632))) != null) {
            DisposableKt.bind(disposableSubscribe, this.c);
        }
    }

    public final void onEvent(Integer num) {
        if (num != null) {
            num.intValue();
            String str = "";
            if (num.intValue() == 30) {
                C20900316jm.LJIJJLI(this).getClass();
                C20866416eJ.LIZ("background");
                InterfaceC20883616h5 interfaceC20883616h5Ji = this.a.ji();
                String strLIZ = C20889416i1.LIZ(this, this.a.LLZLL());
                if (strLIZ != null) {
                    str = strLIZ;
                }
                interfaceC20883616h5Ji.setStatus(str, false);
                return;
            }
            if (num.intValue() != 31) {
                return;
            }
            C20900316jm.LJIJJLI(this).getClass();
            C20866416eJ.LIZ("suspend");
            InterfaceC20883616h5 interfaceC20883616h5Ji2 = this.a.ji();
            String strLIZ2 = C20889416i1.LIZ(this, this.a.LLZLL());
            if (strLIZ2 != null) {
                str = strLIZ2;
            }
            interfaceC20883616h5Ji2.setStatus(str, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(X.C20977616wF r20) {
        /*
            Method dump skipped, instructions count: 241
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.link.biz.doubleaudiencecomponent.DoubleAudienceRoomStateComponent.LIZ(X.16wF):void");
    }

    public DoubleAudienceRoomStateComponent(InterfaceC20900516jo context, InterfaceC1487320ohL roomService, C20882916gy bizDataContext, C20890216i9 pkDataContextHolder) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(roomService, "roomService");
        Intrinsics.checkNotNullParameter(bizDataContext, "bizDataContext");
        Intrinsics.checkNotNullParameter(pkDataContextHolder, "pkDataContextHolder");
        this.a = context;
        this.b = roomService;
        this.c = new CompositeDisposable();
        this.d = "DoubleAudienceOtherComponent";
    }
}
