package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.revlink.impl.mergepk.pkmulti.PkMultiSurvivalBattleContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16vo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20974916vo {
    public final InterfaceC20901816k1 LIZ;
    public final boolean LIZIZ;
    public final InterfaceC1641590siA LIZJ;
    public final MutableLiveData<Long> LIZLLL;
    public final MutableLiveData<Integer> LJ;
    public PkMultiSurvivalBattleContext LJFF;
    public InterfaceC20912116lg LJI;
    public boolean LJII;

    /* JADX WARN: Removed duplicated region for block: B:31:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(X.AbstractC20930516oe r14, boolean r15) {
        /*
            r13 = this;
            X.16lg r8 = r13.LJI
            if (r8 != 0) goto L5
            return
        L5:
            r1 = 0
            if (r14 == 0) goto L80
            X.16lk r4 = r14.LIZ
        La:
            r3 = 1
            r2 = 0
            if (r4 == 0) goto L7e
            X.16lQ r0 = r4.LIZ
            if (r0 == 0) goto L77
            com.bytedance.android.livesdk.link.model.IBattleConfigSetting r0 = r0.getBattleConfigSetting()
            if (r0 == 0) goto L77
            int r5 = r0.getModType()
        L1c:
            com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext$PKModType r0 = com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext.PKModType.Survival
            int r0 = r0.getType()
            if (r5 != r0) goto L7e
            r6 = 1
        L25:
            r5 = 4
            java.lang.String r0 = "ExtraPlayContextManager"
            if (r6 == 0) goto L82
            boolean r6 = r14.LIZIZ()
            if (r6 != 0) goto L82
            com.bytedance.android.live.revlink.impl.mergepk.pkmulti.PkMultiSurvivalBattleContext r3 = r13.LJFF
            if (r3 != 0) goto L5b
            com.bytedance.android.live.revlink.impl.mergepk.pkmulti.PkMultiSurvivalBattleContext r6 = new com.bytedance.android.live.revlink.impl.mergepk.pkmulti.PkMultiSurvivalBattleContext
            X.16k1 r7 = r13.LIZ
            boolean r9 = r13.LIZIZ
            androidx.lifecycle.MutableLiveData<java.lang.Long> r10 = r13.LIZLLL
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r11 = r13.LJ
            X.0siA r12 = r13.LIZJ
            r6.<init>(r7, r8, r9, r10, r11, r12)
            r6.LIZIZ()
            r13.LJFF = r6
            java.lang.StringBuilder r6 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r3 = "init PkMultiSurvivalBattleContext with "
            r6.append(r3)
            r6.append(r4)
            java.lang.String r3 = com.bytedance.memoryx.StringBuilderCache.release(r6)
            X.C21223317um.LIZJ(r5, r0, r3, r1)
        L5b:
            com.bytedance.android.live.revlink.impl.mergepk.pkmulti.PkMultiSurvivalBattleContext r0 = r13.LJFF
            if (r0 == 0) goto L74
            X.16vu r5 = r0.LJIJI
            X.16wO r4 = new X.16wO
            X.16lk r0 = r14.LIZ
            X.16vw r3 = new X.16vw
            X.16lQ r1 = r0.LIZ
            com.bytedance.android.livesdk.link.model.ISurvivalInfo r0 = r0.LJIIIZ
            r3.<init>(r1, r0, r14, r15)
            r4.<init>(r3)
            r5.LIZ(r4)
        L74:
            r13.LJII = r2
            return
        L77:
            com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext$PKModType r0 = com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext.PKModType.Default
            int r5 = r0.getType()
            goto L1c
        L7e:
            r6 = 0
            goto L25
        L80:
            r4 = r1
            goto La
        L82:
            com.bytedance.android.live.revlink.impl.mergepk.pkmulti.PkMultiSurvivalBattleContext r7 = r13.LJFF
            if (r7 == 0) goto Lbe
            java.lang.StringBuilder r6 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r2 = "destroy PkMultiSurvivalBattleContext with "
            r6.append(r2)
            r6.append(r4)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r6)
            X.C21223317um.LIZJ(r5, r0, r2, r1)
            X.16lg r0 = r7.LIZIZ
            androidx.lifecycle.MutableLiveData r2 = r0.Ia0()
            Y.AObjectS180S0100000_43 r0 = r7.LJIJJ
            r2.removeObserver(r0)
            io.reactivex.disposables.Disposable r0 = r7.LJIILL
            if (r0 == 0) goto Lab
            r0.dispose()
        Lab:
            io.reactivex.disposables.Disposable r0 = r7.LJIILLIIL
            if (r0 == 0) goto Lb2
            r0.dispose()
        Lb2:
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r0 = r7.LJ
            r0.setValue(r1)
            io.reactivex.disposables.CompositeDisposable r0 = r7.LJIILJJIL
            r0.clear()
            r13.LJII = r3
        Lbe:
            r13.LJFF = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20974916vo.LIZ(X.16oe, boolean):void");
    }

    public C20974916vo(InterfaceC20901816k1 interfaceC20901816k1, boolean z, InterfaceC1641590siA interfaceC1641590siA, MutableLiveData<Long> survivalTimeLeft, MutableLiveData<Integer> survivalStageIndex) {
        Intrinsics.checkNotNullParameter(survivalTimeLeft, "survivalTimeLeft");
        Intrinsics.checkNotNullParameter(survivalStageIndex, "survivalStageIndex");
        this.LIZ = interfaceC20901816k1;
        this.LIZIZ = z;
        this.LIZJ = interfaceC1641590siA;
        this.LIZLLL = survivalTimeLeft;
        this.LJ = survivalStageIndex;
    }
}
